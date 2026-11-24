#!/usr/bin/env bash
# 服务器侧更新脚本：拉最新镜像并滚动重启（GitHub Actions 推完镜像后在服务器执行）
# InstaBox 上由 Muse 通过 API 触发；普通 VPS 可挂 cron 每 5 分钟跑一次实现自动部署
set -euo pipefail
cd "$(dirname "$0")"
docker compose pull
docker compose up -d --remove-orphans
docker image prune -f >/dev/null 2>&1 || true
docker compose ps
