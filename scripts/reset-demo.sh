#!/usr/bin/env bash

set -euo pipefail

cd "$(dirname "$0")/.."

docker compose exec -T db \
    psql -v ON_ERROR_STOP=1 \
    --single-transaction \
    -U leaky_owner \
    -d leaky \
    < src/main/resources/db/seed/R__demo_seed.sql

echo "Demo database reset successfully."