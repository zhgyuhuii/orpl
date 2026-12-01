#!/usr/bin/env bash
set -euo pipefail
ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
PLUGINS_DIR="${GROMA_PLUGINS_DIR:-${ROOT_DIR}/dist/plugins}"
mkdir -p "${PLUGINS_DIR}"
if [ -f "${ROOT_DIR}/dist/groma-runtime.jar" ]; then
HOST_JAR="${ROOT_DIR}/dist/groma-runtime.jar"
elif [ -f "${ROOT_DIR}/groma-runtime/target/groma-runtime.jar" ]; then
HOST_JAR="${ROOT_DIR}/groma-runtime/target/groma-runtime.jar"
else
echo "未检测到可执行宿主 JAR，请先执行 mvn clean package 或 ./scripts/package-plugins.sh" >&2
exit 1
fi
exec java -jar "${HOST_JAR}" --groma.runtime.plugins-dir="${PLUGINS_DIR}" "$@"
