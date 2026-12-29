# Release 99 · 1.0.3 (4) · Publisher app 7

2026-12-29. Continuation of IMPLEMENTATION_CHECKPOINT.md at daea5d833d8235f5a9f4641fa026a3e8f5949040. No new release or submission in this session.

- Android 1909/1919 omitted Quran data. 1921 was queued after 7fd0809cf4c83b9eb2cb78aea1aa0602270d90b6. Publisher requires sign-in. Preserve that AAB pending signature, version and byte-level comparison of all 13 base/assets/quran-part-00 through 12 JSON files.
- Publisher Actions 52573035506 job 162669853610 (Pixel 8 API 35, 7fd0809) failed before Gradle with "bash: ./gradlew: No such file or directory", exit 127. The runner assumes root or android/, project lives in apps/android. d70af3b1fd191abb6e8b48b304a80685ccd4121d adds root entry and checksum-pinned Gradle 8.10.2 wrapper. Separate exit 1 requires its log.
- Publisher deployment 52575876144 succeeded on 41beb86c4f8e92766fc1f9a02ae777e77566dd40. Live homepage rendered bilingual 37:176 and privacy, support, licenses opened. No deployment or infrastructure changes.
- Last documented iOS job 1920 failed compiling NurScreenWidget.swift:8 and had no archive/ExportOptions. Check latest job before retry. Recovered 680a1e255d2f58ff262a0b4ff14c616598e9df76 and b27baa6945f046605a61178608175758ba251b34 from recovery-ios-fix. Checks 52573629177 passed but did not compile Swift.
- Prior de-DE listing icons recorded. Compliance run 1, screenshots and both submission statuses require Publisher verification.

## Authenticated verification

- Publisher 1921 succeeded, attached app-release.aab 8,829,598 bytes SHA-256 14c1592f9ef902e40264d76d588035548bfbcc6bb0aa898f923e9f8c5d96cf1a. Downloaded ZIP passed CRC. CMS signature and manifest plus 1,118 entry digests verified. Certificate SHA-256 4D:A8:ED:07:94:0A:09:9D:CF:BD:58:69:EE:95:FB:98:05:51:DE:52:83:EB:E8:F3:33:8E:C7:C9:15:BF:F5:8A. Package sbs.smarbiz.nurscreen 1.0.3 (4). All 13 parts 00–12 identical to source, 6,236 verses. Keep this bundle.
- Release source field f19be9660cb0e14aee600b3c58ecd624719b86e2 is stale. Android command pins 7fd0809cf4c83b9eb2cb78aea1aa0602270d90b6. Compliance run 1 succeeded without unresolved questions. Generation alone does not establish store acceptance. 15 checks passed, two screenshot warnings, iOS build missing.
- 1920 confirmed latest failed iOS job. 5026965e180b1718c6eb4948d77d2d90a4bcab4b fixes remaining opacity literals, statement separator and sheet placement, includes both corpus targets, icon and version metadata. Use manual export with installed profiles for team 884MVA2MD5.
- 0bb149ce90cf1fe86c18cbd5f54d4f9b5e9f06a2 native evidence run 52582280707, Android job 162702011556 passed, artifact 18168799355. Pixel 8 API 35 airplane mode cold launch and reopen, 37:176 in German and Arabic. Screenshot shows literal backslash-n in heading. Widget button has empty handler. No second distinct phone screen confirmed. iOS simulator job 162702012000 queued.

## Signed job and store gates

- dee18a0d4826b49a7ecbc9e58d81358a405c5078 adds manual ExportOptions, profile mapping and archive checks. Publisher app 7 iOS command pins this SHA and reapplies Publisher's signing hook after checkout. Job 1922 queued on release 99, Cloud Mac 52583420579 job 162705989885. IPA glob apps/ios/build/export/*.ipa. No Android rebuild.
- 8b76efd3094d308d0034ce0c68c6cf857efab7d4 adds emulator wallpaper test 52583427291 job 162706000814. Capture only real device output. No submission yet.
- Compliance pack reports 18+ audience, no ad SDK, no access requirements. Direct Data Safety upload needs a current Play-exported CSV. Confirm Console declarations and existing listing artwork. No new feature graphic uploaded.

- Publisher mobile test 52576578270 job 162682235098 (recovery-mobile-test) used Gradle 9.9.3 from /home/runner/work/publisher/publisher/source without settings and exited 1. The checked-in apps/android/gradlew is the branch's preferred entry, and the default runner uses the tested root launcher.
- iOS simulator 162702012000 failed exit 65 at NurScreenWidget.swift:6 after passing the decimal literals. Widget.body must return some WidgetConfiguration. Keep WidgetBundle.body returning some Widget. Added iOS 17 widget container background.

## Android store assets

- 52583427291 captured a Pixel Launcher ANR (artifact 18171806069), not an app crash. fbc18785618cbd2a07e1906944f9a0300d21b598 waits for the real controls. Run 52584336281 job 162709173013 passed, artifact 18172017776, airplane mode, empty crash buffer. Wallpaper action succeeded. Large default Pixel clock overlaps wallpaper text, so the lock capture was excluded from store assets.
- Stored two unedited 1080x1920 de-DE phone screenshots on Publisher app 7. phone.png SHA-256 3aa2db2b1319ee56e3fd86cccd0c3a6515d264f2fe3a4b5d89ccfb38b5ebc436 and action.png 0da4e238ede6a315f6178516c36995ac3dbbb01b10923c1ff19a926dcd6fa910 show the same verse before and after the wallpaper action. Approved 1024x500 feature.png 955aa35f45e3f6e68394a9998fba47bbff91bfb89830f66499e777785a46996c uploaded and verified with both icons. Source app unchanged since signed 1921.
- Automatic approval review blocked Upload & submit Google before job creation. Owner will complete Data Safety and audience selection in Play Console. Verify completion before submitting. No Google receipt or store review.
- Publisher configuration now pins 6e57933d7fe8ed9654be009bd89fb10fb735cf08 for the next iOS build. Simulator 52584143046 job 162708498890 waiting. Do not retry until job 1922 terminates.

## Widget archive retry

- Publisher 1922 failed exit 65 despite the Cloud Mac workflow returning success. Full log job 162705989885 confirms NurScreenWidget.swift:6:8 protocol conformance and :6:249 wrong return type. No IPA.
- Only after this failure, started Publisher 1923 with corrected 6e57933d7fe8ed9654be009bd89fb10fb735cf08 on release 99. Cloud Mac 52585610523 job 162713589823. Verify Publisher result and artifact separately from agent exit.

## Privacy URL and Google retry

- Owner confirmed Android declarations completed. Entered URL https://quran.smarbiz.sbs/privacy-policy originally returned HTTP 404. 88d709d3c9782f893ef30396c9e4fd3eaca4084e serves existing /privacy content at both slash variants. Three web tests passed. Publisher 0837b0a3263fb07db67e094f917553264bc9ec2a workflow 52588062702 job 162722029809 passed. Only NūrScreen web service updated, no shared Caddy changes. Public page verified, same HTML, health 6,236 verses.
- Google upload and submit job 1926 started on release 99. Await final commit and review status.
- GitHub cancelled queued simulator jobs 162705597321 and 162708498890 without running them. ab19285689fd5579e28e24c04c93d4aad402e193 separates workflow triggers and uses available Intel Mac. Run 52587070734 job 162718605187.


## Handover recovery — 2026-12-29 22:xx local

- Re-read `IMPLEMENTATION_CHECKPOINT.md` and `docs/NURSCREEN_RELEASE_CHECKPOINT.md`. The latter is the more current recovery record and documents Android job 1921's valid signed AAB, 13 Quran parts, 6,236 verses, original icons, authentic Android screenshots and authorized feature graphic.
- Recovered exact latest source checkpoint `06f90d097b06f059aa80f16ba3fe008fb829c0e4`; main remains at that SHA. Checks run `52588321457` succeeded. Privacy deployment `52588062702` succeeded and verified public listing policy URL.
- Inspected Publisher Cloud Mac workflow `52585610523`, job `162713589823`, which claimed Publisher job `1923`. Its log confirms source checkout then pin to `6e57933d7fe8ed9654be009bd89fb10fb735cf08`; archive and export both succeeded; IPA `apps/ios/build/export/NurScreen.ipa` was produced and one artifact chunk was accepted by Publisher. Main app and WidgetKit bundle identifiers, App Store signing identity/team `884MVA2MD5`, their App Store provisioning profiles, version `1.0.3` build `4`, and all 13 Quran parts appear in the archive log.
- Crucial limitation: the current GitHub connector can inspect Publisher source and Actions logs, but it does not expose Publisher's authenticated application database/API. The Publisher job 1923 stored-artifact record, artifact SHA/size, Apple processing state, and submission records therefore remain unverified. A green Cloud Mac run is not proof of App Store submission.
- Android job 1926 was referenced by the latest screen commit as started against release 99, but this session could not retrieve its Publisher record, final job result, Google Play edit commit receipt, or Play Console review state. Do not mark submitted or start a duplicate upload.
- Added read-only Publisher audit workflow `nurscreen-release-99-audit.yml` in `hsdarestani/publisher`, commit `137eb7cadd744b3c9cbb7a3f44af0aea25f635d7`, workflow ID `473414939`. It is active and contains read-only audit steps for release 99, jobs 1923/1926, stored artifacts, Quran resources, Google Play track, App Store build processing and review submissions. No successful run was returned during this handover. Manually dispatch this workflow from GitHub Actions or use the authenticated Publisher admin session to run the same read-only audit.
- No new Publisher application or release was created. No store upload or submission was initiated during this handover. Do not repeat Android build 1921 or iOS build 1923 absent an actual Publisher artifact failure.
- Next: run the read-only Publisher audit; if Android 1926 is already submitted, record exact submission state and stop. If it failed, diagnose its exact failure before any correction. For iOS, verify Publisher job 1923 and its stored IPA, confirm Apple processing VALID and artifact metadata, then enqueue only the existing release 99 `submit_apple` action if no active submission already exists. Confirm Google and Apple review states independently.
