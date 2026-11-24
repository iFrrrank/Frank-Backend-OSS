#!/usr/bin/env bash
# 把各模块 mvn package 产出的 jar 归集到 deploy/jars/<服务名>.jar
# 用法：在仓库根目录执行  mvn clean package -DskipTests  之后运行本脚本
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p deploy/jars
declare -A MAP=(
  [system]=frank-module-system
  [infra]=frank-module-infra
  [bpm]=frank-module-bpm
  [pay]=frank-module-pay
  [member]=frank-module-member
  [erp]=frank-module-erp
  [crm]=frank-module-crm
  [hrm]=frank-module-hrm
  [fms]=frank-module-fms
  [product]=frank-module-mall/frank-module-product
  [promotion]=frank-module-mall/frank-module-promotion
  [trade]=frank-module-mall/frank-module-trade
  [statistics]=frank-module-mall/frank-module-statistics
)
for name in "${!MAP[@]}"; do
  dir="${MAP[$name]}"
  jar=$(ls "$dir"/target/*.jar 2>/dev/null | grep -v -E 'sources|javadoc|original' | head -1 || true)
  if [[ -z "${jar:-}" ]]; then
    echo "缺 jar: $name ($dir/target) —— 先跑 mvn package" >&2
    exit 1
  fi
  cp "$jar" "deploy/jars/$name.jar"
  echo "$name <- $jar"
done
echo "全部 jar 已归集到 deploy/jars/"
