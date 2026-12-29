#!/usr/bin/env bash
# Called in the Publisher disposable checkout after its XcodeGen signing hook.
set -euo pipefail
cd apps/ios
mkdir -p build/export
python3 - <<'PY'
import os, json, plistlib
from pathlib import Path
options = plistlib.loads(Path("ExportOptions.plist").read_bytes())
profiles = json.loads(os.environ["IOS_BUNDLE_PROFILES_JSON"])
ids = ["sbs.smarbiz.nurscreen", "sbs.smarbiz.nurscreen.widget"]
assert os.environ["IOS_TEAM_ID"] == options["teamID"]
assert all(profiles.get(key) for key in ids)
options["provisioningProfiles"] = {key: profiles[key] for key in ids}
options["signingCertificate"] = "Apple Distribution"
Path("build/ExportOptions.plist").write_bytes(plistlib.dumps(options))
PY
command -v xcodegen || brew install xcodegen
xcodegen generate
xcodebuild -project NurScreen.xcodeproj -scheme NurScreen -configuration Release \
  -destination 'generic/platform=iOS' -archivePath build/NurScreen.xcarchive \
  MARKETING_VERSION="$APP_VERSION_NAME" CURRENT_PROJECT_VERSION="$APP_BUILD_NUMBER" archive
app=build/NurScreen.xcarchive/Products/Applications/NurScreen.app
for bundle in "$app" "$app/PlugIns/NurScreenWidget.appex"; do
  codesign --verify --strict "$bundle"
  test -s "$bundle/embedded.mobileprovision"
  test "$(plutil -extract CFBundleVersion raw "$bundle/Info.plist")" = "$APP_BUILD_NUMBER"
  test "$(plutil -extract CFBundleShortVersionString raw "$bundle/Info.plist")" = "$APP_VERSION_NAME"
  for part in ../../packages/quran-data/parts/quran-part-*.json; do
    cmp "$part" "$bundle/${part##*/}"
  done
done
xcodebuild -exportArchive -archivePath build/NurScreen.xcarchive \
  -exportOptionsPlist build/ExportOptions.plist -exportPath build/export
test -s build/export/NurScreen.ipa
