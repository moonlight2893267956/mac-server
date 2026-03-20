#!/usr/bin/env bash

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"

cd "$ROOT_DIR"

echo "[1/2] Building image and starting container..."
docker compose up --build -d

echo "[2/2] Deployment completed."
echo "Health check: http://localhost:${HOST_PORT:-18080}/actuator/health"
echo "API endpoint:  http://localhost:${HOST_PORT:-18080}/api/v1/gold/quote"
