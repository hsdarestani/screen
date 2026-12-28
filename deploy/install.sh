#!/usr/bin/env bash
set -euo pipefail
cd /opt/screen
docker compose -f deploy/docker-compose.yml up -d --build --no-deps nurscreen
for i in $(seq 1 30); do curl --fail --silent http://127.0.0.1:18080/healthz >/dev/null && exit 0; sleep 2; done
docker compose -f deploy/docker-compose.yml logs --tail=80 nurscreen >&2 || true; exit 1
