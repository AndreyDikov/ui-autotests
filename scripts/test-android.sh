#!/usr/bin/env bash
set -euo pipefail
adb install -g wikipedia.apk
appium --address 127.0.0.1 --port 4723 --log-level warn &
server=$!
trap 'kill "$server" 2>/dev/null || true' EXIT
curl --fail --retry 20 --retry-delay 1 --retry-connrefused http://127.0.0.1:4723/status
./gradlew test -Psuite=mobile "-Dui.mobile.udid=$(adb get-serialno)" -Dui.mobile.diagnostics=true
