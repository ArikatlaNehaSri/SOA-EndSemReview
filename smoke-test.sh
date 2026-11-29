#!/usr/bin/env bash
set -euo pipefail
BASE="${BASE_URL:-http://localhost:8080}"
command -v curl >/dev/null || { echo "curl is required"; exit 1; }
echo '[1/5] Gateway health (if actuator is exposed)'
curl -fsS "$BASE/actuator/health" || echo 'Gateway actuator may not be routed; continuing with API checks.'
echo '\n[2/5] Login'
LOGIN=$(curl -fsS -X POST "$BASE/api/auth/login" -H 'Content-Type: application/json' -d "{\"username\":\"${EDUPULSE_ADMIN_USERNAME:-admin@edupulse.local}\",\"password\":\"${EDUPULSE_ADMIN_PASSWORD:-ChangeMe123!}\"}")
echo "$LOGIN"
echo '\n[3/5] Student collection'
curl -fsS "$BASE/api/students"
echo '\n[4/5] Attendance collection'
curl -fsS "$BASE/api/attendance"
echo '\n[5/5] Academic records collection'
curl -fsS "$BASE/api/records"
echo '\nSmoke test complete. Create records using backend/README.md examples to verify POST/PUT/DELETE.'
