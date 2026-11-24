#!/usr/bin/env bash
# 服务器侧自动部署（拉模式）：InstaBox 没有入站通道，GitHub Actions 推不进来，
# 所以由服务器每 3 分钟主动问 GHCR 有没有新镜像，有就拉下来滚动重启。
# 安装：crontab -e 加一行（路径按实际部署目录改）：
#   */3 * * * * /data/frank/Frank-Backend/deploy/poll-deploy.sh >> /data/frank/deploy-poll.log 2>&1
set -euo pipefail
cd "$(dirname "$0")"
exec 9>/tmp/frank-poll.lock
flock -n 9 || exit 0   # 上一轮还没跑完就跳过
docker compose pull --quiet
docker compose up -d --remove-orphans
docker image prune -f >/dev/null 2>&1 || true
