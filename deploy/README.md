# Frank 全栈 Docker 部署（测试环境 · InstaBox）

与本地结构等价：nginx 单入口，前端静态文件 + 按路径直连 13 个微服务（不走 gateway）， 配置仍从 Nacos（dev 命名空间）读取，数据在
MySQL / Redis。

## 文件清单（放进 Frank-Backend 仓库根目录）

- `deploy/Dockerfile` — 通用服务镜像（JDK 8 JRE，所有服务共用一个基础层，省磁盘）
- `deploy/docker-compose.yml` — 全栈编排（已按 8G 内存压过：每服务上限 416M、堆 288M）
- `deploy/nginx.conf` — 与本地 nginx.conf 等价，主机名换成容器名
- `deploy/collect-jars.sh` — 把 mvn 产物归集到 deploy/jars/
- `deploy/update.sh` — 服务器侧拉新镜像重启
- `deploy/.env.example` — 复制为 `deploy/.env` 改密码
- `.github/workflows/deploy.yml` — 合并到 master 后自动打包 + 推镜像到 GHCR

## 数据与配置（重要）

- **MySQL**：`deploy/db-init/frank.sql` 已就位（Navicat 导出，单库 frank、311 张表； 导出不带建库语句，compose 已设
  MYSQL_DATABASE=frank，容器首次启动自动导入）。
- **Nacos 是空的也没关系**：本地 Nacos 只用注册中心、配置中心零配置； 各服务配置都在仓库的 application-dev.yaml 里，但全是
  your_host/your_username 占位符。 部署时由 docker-compose 的环境变量统一注入真实值（Nacos 地址、数据源、Redis 地址），
  **仓库文件一个字都不用改，也不用 GitHub Secrets**；密码只存在服务器本地的 deploy/.env。
- 服务器 Nacos 启动后建命名空间 **ID=dev**（bootstrap.yaml 按 dev 注册/读配置）。
- Redis 按他的配置为无密码（仅 compose 内网可达）。

## 启动（分阶段：默认只起 system/infra/fms/hrm + mysql/redis/nacos/nginx；其余 9 个服务在 full profile 里，验证完核心再

`docker compose --profile full up -d` 全量拉起）

```bash
cd deploy
cp .env.example .env   # 改密码
docker compose up -d   # 首次会按 jars 构建 13 个服务镜像；CI 模式下直接 pull GHCR 镜像
docker compose ps      # 全部 healthy/running 后，访问 http://<服务器>:80
```

## 前端

Frank-Frontend 本地 `pnpm build` 后把 dist 内容放进 `deploy/frontend-dist/`，nginx 直接托管。 注意核对前端 .env
的接口基地址：测试环境走同源相对路径（与本地 9001 的分工不同， 本地是 81 端口页面 + 9001 接口，服务器合并为 80 一个入口）。

## 自动部署流程

合并 PR 到 master → Actions 打包并推 13 个镜像到 GHCR → 服务器执行 `deploy/update.sh`（InstaBox 由 Muse 经 API 触发；普通
VPS 挂 cron 轮询即可）。

## 已知差异 / 待确认

- fms 已合并进 master（frank-module-fms，48092），已纳入全套部署清单，共 13 个服务。
- Nacos 本地是 3 节点集群，测试环境单节点（数据在 nacos-data 卷里，别删卷）。
- InstaBox 免费版每连跑约 8 小时会强制暂停一次，保活唤醒后 `restart: unless-stopped` 会自动恢复全栈。

## 密码纪律（重要）

- `.env.example` 永远只放假值， **不要把真实密码填进去提交**：一旦 push，密码就进了远程仓库和 git 历史， GitGuardian
  的邮件只是事后报警，不等于没泄露；推上去过的真实密码必须按已泄露处理、立即更换。
- 真实密码只存在于服务器本地的 `deploy/.env`（由 .env.example 复制改值），永不进 git。
- 后端仓库 .gitignore 目前没有 .env 条目，提交套件时请加一行：`deploy/.env`
- CI 真正需要的密钥（如前端接口加密密钥）放 GitHub Secrets，不要进代码。

## nginx 配置只维护一份

入口 nginx 的路由配置（deploy/nginx.conf 与前端仓库的 nginx.web.conf 内容相同）最终只保留前端仓库那份： 它和前端 dist 一起打进
frank-web 镜像、一起更新。后端 deploy/ 里这份是首次手动部署用的， 自动化链路跑通后 compose 的 nginx 服务改为直接用
frank-web 镜像，deploy/nginx.conf 即可删除。 宿主机入口端口 9091（容器内仍是 80），InstaBox 发布 9091 得到公网链接。
