#!/usr/bin/env bash
set -euo pipefail
apk=apps/android/app/build/outputs/apk/debug/app-debug.apk
pkg=sbs.smarbiz.nurscreen
mkdir -p evidence
for part in packages/quran-data/parts/quran-part-*.json; do
  unzip -p "$apk" "assets/${part##*/}" | cmp "$part" -
done
adb install "$apk"
adb shell svc wifi disable
adb shell svc data disable
adb shell cmd connectivity airplane-mode enable
adb shell settings get global airplane_mode_on | grep -q 1
adb logcat -c
trap 'adb logcat -b crash -d > evidence/crash.log' EXIT
for view in launch reopen; do
  adb shell am start -W -n "$pkg/.MainActivity" | grep 'Status: ok'
  sleep 5
  adb shell pidof "$pkg"
  adb exec-out screencap -p > "evidence/$view.png"
  adb shell uiautomator dump /sdcard/window.xml
  adb pull /sdcard/window.xml "evidence/$view.xml"
  grep -q 'HEUTIGER VERS' "evidence/$view.xml"
  grep -Eq 'text="[0-9]+:[0-9]+"' "evidence/$view.xml"
  adb shell input keyevent BACK
  adb shell am force-stop "$pkg"
done
