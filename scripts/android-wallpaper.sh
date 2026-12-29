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
adb shell am start -W -n "$pkg/.MainActivity" | grep 'Status: ok'
sleep 5
adb shell uiautomator dump /sdcard/window.xml
adb pull /sdcard/window.xml evidence/window.xml
coords=$(python3 - <<'PY'
import re, xml.etree.ElementTree as ET
node=ET.parse("evidence/window.xml").find(".//*[@text='Als Sperrbildschirm setzen']")
a,b,c,d=map(int,re.findall(r'\d+',node.get("bounds")))
print((a+c)//2,(b+d)//2)
PY
)
adb shell input tap $coords
sleep 1
adb exec-out screencap -p > evidence/action.png
sleep 3
adb shell dumpsys wallpaper >evidence/wallpaper.txt
adb shell locksettings set-disabled false
adb shell input keyevent KEYCODE_SLEEP
sleep 3
adb shell input keyevent KEYCODE_WAKEUP
sleep 2
adb exec-out screencap -p >evidence/lock.png
adb shell wm size 1080x1920
adb shell wm density 360
adb shell wm dismiss-keyguard
adb shell am force-stop "$pkg"
adb shell am start -W -n "$pkg/.MainActivity" | grep 'Status: ok'
sleep 4
adb exec-out screencap -p >evidence/phone.png
