#!/usr/bin/env bash
set -Eeuo pipefail

APK="${APK_PATH:-}"
PACKAGE="com.infinity.teleport.debug"
CYCLES="${LIFECYCLE_CYCLES:-3}"

if [[ -z "$APK" || ! -s "$APK" ]]; then
  echo "::error::APK_PATH is missing or points to an empty file."
  find "${GITHUB_WORKSPACE:-.}" -maxdepth 8 -type f -print
  exit 1
fi

if ! [[ "$CYCLES" =~ ^[0-9]+$ ]] || (( CYCLES < 1 )); then
  echo "::error::LIFECYCLE_CYCLES must be a positive integer."
  exit 1
fi

mkdir -p device-out
echo "Installing $APK"
adb install "$APK"
adb logcat -c
adb shell monkey -p "$PACKAGE" 1
sleep 4
adb shell am force-stop "$PACKAGE"

for ((i = 1; i <= CYCLES; i++)); do
  echo "Lifecycle cycle $i/$CYCLES"
  adb shell monkey -p "$PACKAGE" 1
  sleep 2
  adb shell input keyevent KEYCODE_HOME
  sleep 1
  adb shell monkey -p "$PACKAGE" 1
  sleep 2
done

adb logcat -d -v time > device-out/logcat.txt || echo "::warning::Could not read logcat."
if grep -E 'FATAL EXCEPTION|Fatal signal|ANR in ' device-out/logcat.txt; then
  echo "::error::Crash or ANR signature found in emulator logcat."
  exit 1
fi

# Screenshot is evidence only; a capture failure must not fail the lifecycle gate.
if adb shell screencap -p /sdcard/final-screen.png && adb pull /sdcard/final-screen.png device-out/final-screen.png; then
  echo "Saved final screenshot."
else
  echo "::warning::Could not capture final screenshot."
fi
exit 0
