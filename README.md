# Frank Backend OSS

一套持续维护的企业级微服务后端，覆盖系统管理、基础设施、流程、支付、会员、ERP、CRM、商城、财务与人力资源等业务域。

> 本项目由个人独立开发与维护，长期迭代中。欢迎提 Issue 交流架构与部署问题。

## 技术栈

| 层             | 选型                                                 |
| -------------- | ---------------------------------------------------- |
| 语言 / 运行时  | Java 8                                               |
| 框架           | Spring Boot 2.7、Spring Cloud                        |
| 服务注册与配置 | Nacos（注册中心 + 配置中心）                         |
| 数据库 / 缓存  | MySQL、Redis                                         |
| 入口转发       | Nginx 按路径分发到各微服务                           |
| 部署           | Docker / Docker Compose，GitHub Actions 自动构建部署 |

## 服务清单（13 个微服务）

| 服务       | 职责                                   |
| ---------- | -------------------------------------- |
| system     | 系统管理：用户、角色、权限、菜单、字典 |
| infra      | 基础设施：文件、配置、定时任务、日志   |
| bpm        | 工作流引擎：流程定义、审批流转         |
| pay        | 支付：渠道接入、订单支付、退款         |
| member     | 会员：会员账号、等级、积分             |
| erp        | ERP：采购、销售、库存                  |
| crm        | CRM：客户、商机、跟进                  |
| product    | 商城-商品：商品、分类、规格            |
| promotion  | 商城-营销：优惠券、活动                |
| trade      | 商城-交易：订单、售后                  |
| statistics | 商城-统计：数据报表                    |
| fms        | 财务管理                               |
| hrm        | 人力资源管理                           |

另有 gateway 网关模块，可按需启用；默认部署走 Nginx 路径分发。

## 架构说明

- 每个业务域一个独立微服务，独立端口、独立日志，可单独扩缩容与发布。
- 服务间通过注册中心发现，配置统一托管在 Nacos 配置中心，仓库内只保留占位符，不含真实环境配置。
- 前端所有接口走相对路径，单入口部署，换域名/端口无需改前端配置。
- PR 合并到 `master` 后，GitHub Actions 自动构建各服务镜像并部署。

## 快速开始

前置条件：JDK 8、Maven、MySQL、Redis、Nacos。

```bash
git clone https://github.com/iFrrrank/Frank-Backend.git
cd Frank-Backend
mvn clean package -DskipTests
```

1. 启动 Nacos，创建命名空间并导入各服务配置（数据库、Redis 连接等按你的环境修改）。
2. 初始化 MySQL 数据库，执行各模块的建表脚本。
3. 按需启动服务（不必 13 个全开，system + infra 为基础服务）：

```bash
java -jar frank-module-system/frank-module-system-server/target/*.jar
java -jar frank-module-infra/frank-module-infra-server/target/*.jar
```

4. Nginx 按路径把请求分发到对应服务端口即可对外提供服务。

Docker 部署：仓库 `deploy/` 下提供 Dockerfile 与 docker-compose 编排，一条命令拉起整套服务。

## 目录结构

```
Frank-Backend/
├── frank-gateway/            # 网关（可选）
├── frank-module-system/      # 系统管理
├── frank-module-infra/       # 基础设施
├── frank-module-bpm/         # 工作流
├── frank-module-pay/         # 支付
├── frank-module-member/      # 会员
├── frank-module-erp/        # ERP
├── frank-module-crm/         # CRM
├── frank-module-mall/        # 商城（product/promotion/trade/statistics）
├── frank-module-fms/         # 财务
├── frank-module-hrm/         # 人力资源
└── deploy/                   # Docker 部署套件
```

## 维护状态

- 持续开发中，功能与模块按业务需要迭代。
- 问题反馈：请通过 GitHub Issues 提交，并附上服务名、日志与复现步骤。

## License

本项目采用 [MIT License](LICENSE) 开源。
