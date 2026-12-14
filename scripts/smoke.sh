#!/usr/bin/env bash
set -euo pipefail
base="${BASE_URL:-http://localhost:8080}"
request(){ curl -sS -w '\nHTTP %{http_code}\n' "$@"; }
request "$base/actuator/health"
request "$base/api/products"
request "$base/api/products/KB-100/value"
for amount in 3 7 1 0 -1; do
 request -X POST -H 'Content-Type: application/json' -d "{\"amount\":$amount}" "$base/api/products/KB-100/reserve"
done
request -X POST -H 'Content-Type: application/json' -d '{}' "$base/api/products/KB-100/reserve"
request "$base/api/products/UNKNOWN"
