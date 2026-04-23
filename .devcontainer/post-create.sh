#!/usr/bin/env bash

set -euo pipefail

cd "$(dirname "$0")/.."

# Resolve JAVA_HOME at runtime because post-create shells do not always inherit
# image-level environment variables consistently.
if [ -z "${JAVA_HOME:-}" ] || [ ! -x "${JAVA_HOME}/bin/java" ]; then
  JAVA_BIN="$(readlink -f "$(command -v java)")"
  JAVA_HOME="$(dirname "$(dirname "${JAVA_BIN}")")"
  export JAVA_HOME
fi

mkdir -p /home/vscode/.m2
if [ ! -w /home/vscode/.m2 ]; then
  sudo chown -R vscode:vscode /home/vscode/.m2
fi

echo "Verifying toolchain..."
java -version
mvn -version
node -v
npm -v
codex --help >/dev/null

echo
echo "Running Maven wrapper smoke test..."
./mvnw -q -DskipTests dependency:go-offline

echo
echo "Dev container is ready."
