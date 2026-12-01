#!/usr/bin/env bash
set -euo pipefail
ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "${ROOT_DIR}"
# 关闭 bundle-models Profile，使底座包保持零模型纯净，同时编译所有模型薄 JAR
mvn clean package -P!bundle-models -DskipTests
mkdir -p "${ROOT_DIR}/dist/plugins"
rm -f "${ROOT_DIR}/dist/plugins/"*.jar
cp "${ROOT_DIR}/groma-runtime/target/groma-runtime.jar" "${ROOT_DIR}/dist/groma-runtime.jar"
for jar in "${ROOT_DIR}"/groma-models/*/target/*.jar; do
[ -e "$jar" ] || continue
fname="$(basename "$jar")"
case "$fname" in
*-sources.jar|*-javadoc.jar|original-*.jar) continue ;;
esac
cp "$jar" "${ROOT_DIR}/dist/plugins/${fname}"
done
echo "[OK] 纯净宿主: dist/groma-runtime.jar"
echo "[OK] 模型插件目录: dist/plugins/"
ls -lh "${ROOT_DIR}/dist/plugins/"
