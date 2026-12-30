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


## 2026-12-29 — Release 99 audit-access repair and store rejection recovery

### Publisher audit access

- Exact failure in audit runs `52594342683` and `52594394317`: audit workflow used password-based `sshpass` with `PASS`, while the authorized production deployment uses the private-key helper `ops/taskservice/publisher-ssh.sh`. Server returned `Permission denied (publickey)`.
- Repaired `hsdarestani/publisher/.github/workflows/nurscreen-release-99-audit.yml` to check out the Publisher repository and source the existing helper with `SSH_PRIVATE_KEY`, `SSH_KEY_PASSPHRASE`, `SSH_HOST_FINGERPRINT`, and `SSH_PORT`. Strict pinned ED25519 host verification remains enabled; password auth and `StrictHostKeyChecking=no` were removed.
- Successful read-only audit runs: `52595752511`, `52596804476`, `52597916651`, `52598459160`. Latest audit runner job: `162757844874`. Official Bundletool 1.18.3 jar checksum verified before inspecting the existing AAB manifest.
- The audit is restricted to the existing Publisher web container and reads only release 99, artifacts and store records. No credentials or private keys are printed.

### Verified existing artifacts and actual store state

- Publisher application `7`, release `99`, version `1.0.3`, build `4`; Android package `sbs.smarbiz.nurscreen`; iOS bundle `sbs.smarbiz.nurscreen`; widget bundle `sbs.smarbiz.nurscreen.widget`.
- Android Build `182` from job `1921`: AAB size `8,829,598` bytes; SHA-256 `14c1592f9ef902e40264d76d588035548bfbcc6bb0aa898f923e9f8c5d96cf1a`; stored checksum matches; all 13 files `quran-part-00.json` through `quran-part-12.json` are present. Bundletool reads package `sbs.smarbiz.nurscreen`, min SDK 26, target SDK 35. The Google Play API upload/validate job `1926` failed with HTTP 403 `Target SDK of artifact is too low: 4.`; no Google Play bundle version code, track release or Publisher Submission was committed.
- iOS Build `183` from job `1923`: `NurScreen.ipa`, size `1,681,116` bytes; SHA-256 `43de30868b1bba9ddb0e4ad8ddd309a4da2ffa037bd2db54805f20688720f0dd`; stored checksum matches. Main and widget bundle IDs, version `1.0.3`, build `4`, provisioning profiles and signature resource files verified. The 13 Quran parts are present in both the app and widget bundles.
- Apple upload job `1927` failed with ITMS-90474: no supported interface orientations were specified in the app bundle. App Store Connect app ID `6853344539`; existing editable version record is `1.0` in `PREPARE_FOR_SUBMISSION`; no build `4`, review submission or Publisher Submission exists yet.
- Google Play internal and production tracks have no release entries; bundles list is empty. No duplicate store submission exists.
- Publisher assets currently include the German Android feature graphic, Android icon, two authentic Android screenshots and iOS icon. App Store Connect has no screenshot sets yet. Publisher de-DE localization text exists, while the existing App Store version localization currently lacks description, keywords, what's-new and screenshots.
- App Store Connect age-rating declaration exists and has attributes. App-level content-rights declaration is currently null. Repository `packages/quran-data/LICENSES.md` documents third-party Tanzil Uthmani Quran text (CC BY 3.0 with Tanzil terms) and the Bubenheim/Elyas German translation via QuranEnc; use the accurate `USES_THIRD_PARTY_CONTENT` declaration rather than inventing a declaration.
- Publisher privacy URL is `https://quran.smarbiz.sbs/privacy` and support URL is `https://quran.smarbiz.sbs/support`; both routes exist in `apps/web/src/server.mjs`. The same server also serves `/privacy-policy` and `/privacy-policy/`. Do not redeploy the website.

### Minimal source corrections and new build jobs

- Source commit `bc8cb8823e5d2c990ffd3be5c10f1f68361004fa`:
  - Android compile/target SDK raised from 35 to 36; AGP `8.10.0`, Kotlin/Compose plugins `2.2.10`, Gradle wrapper `8.11.1` with official distribution SHA-256 `f397b287023acdba1e9f6fc5ea72d22dd63669d59ed4a289a29b1a76eee151c6`.
  - Build command uses the wrapper, installs Android 36 platform if needed, verifies AAB signature, all 13 Quran files, package/version/build and target SDK 36 with Bundletool before Publisher accepts the artifact.
  - iOS XcodeGen spec declares all four orientations for the app and iPad; IPA build command verifies orientations, app/widget IDs and version/build.
- Publisher recovery workflow commit `450a243cdc5f6d0c7c912f6de34a24aac40dc1f3`, run `52599134688`, successfully updated only app 7 / release 99 build configuration and queued:
  - Android job `1930`, Build `186`, source commit above, Linux runner.
  - iOS job `1931`, Build `187`, source commit above, Mac runner.
- Original verified artifacts Build `182` and Build `183` were preserved; no new application or release was created.
- Cloud runner workflows: Linux run `52599220793` (job `162760479282`); Mac run `52599224076` (job `162760489734`). Both were still executing when this checkpoint was written.
- Do not submit Android or Apple until the new artifacts are independently inspected and store metadata/screenshots are ready. Capture genuine iOS Simulator screenshots for App Store Connect; do not generate or fabricate store screenshots. Fill App Store de-DE metadata from the existing Publisher localization. Apply the evidence-backed third-party content-rights declaration. Then verify no active review submission before enqueueing one submission job per platform.
- Owner-confirmed Google Play Data Safety and audience declarations remain completed in Play Console. Publisher's Data Safety CSV field is empty; do not reset or replace the owner-entered declarations.


## 2026-12-29 20:03 UTC — Android 36 build verified; iOS XcodeGen retry

- Android first recovery build job `1930` / Build `186` failed before Gradle launch because the Gradle wrapper URL had been double-escaped in `gradle-wrapper.properties`. Corrected the wrapper URL to the standard single-escaped `https\\://...` format in screen commit `64440921eea041257815301aa8af4c0c3dc828c6`.
- Android retry job `1932` / Build `188` succeeded. Cloud Linux workflow `52600458594`, runner job `162764717999`. Artifact `app-release_thqco7v.aab`, size `8,833,197` bytes, SHA-256 `52c632fd105f505c979811f26746f2823fd710a11c4abd4763c0766be87b4e75`; Publisher stored checksum matches. Bundletool 1.18.3 verified package `sbs.smarbiz.nurscreen`, min SDK 26, target SDK 36. All 13 Quran data files are present. Build command also verified version `1.0.3`, version code `4`, and the AAB signature before artifact transfer.
- Read-only audit `52602102525`, runner job `162770384084`, confirms Build `188` succeeded and Google Play still has no committed bundle, no release on the configured `internal` track or `production` track, and no Submission row. No duplicate Google submission exists.
- iOS first recovery job `1931` / Build `187` failed at XcodeGen parsing because the `info` Plist specification requires a `path`; the error was `Decoding failed at "path": Nothing found`. This was not a Swift compilation or signing failure. XcodeGen documentation confirms `info.path` is required and writes the generated Info.plist.
- Fixed `apps/ios/project.yml` to use `info.path: NurScreen/Info.plist`, generate a real Info.plist with app display name, launch screen, photo usage description and all four supported orientations for iPhone/iPad. Set `GENERATE_INFOPLIST_FILE: NO` so the XcodeGen-generated plist is used.
- iOS retry source commit: `266364d74fe7dff59825ff830a91a6f45921fd77`. Publisher app 7 / release 99 now pins iOS build command to this commit while retaining Android's successful Build 188 source commit. Android is not rebuilt.
- iOS retry job `1933`, Build `189`, is queued on the Mac runner; Cloud Mac workflow `52602035219`, runner job `162770162226`.
- Guarded Google submission workflow `nurscreen-release-99-submit-google.yml` added at Publisher commit `bd23260b8c6ca731ad379806f5a841e061285963`, run `52602650761`. It verifies Build 188's stored checksum and Quran parts, checks for any existing or active submission, then enqueues exactly one `submit_google` job on the configured `internal` track. The workflow was queued at checkpoint time.
- The previous Android Build `182` and iOS Build `183` remain intact. Failed recovery records Build `186` and `187` remain for audit history. No new application or release was created.


## 2026-12-29 20:20 UTC — Google internal release completed; final iOS plist correction

- Google Play submit job `1934` completed successfully against the existing release 99 / configured `internal` track. Publisher Submission row: ID `4`, state `in_review`, external ID `4`, store URL `https://play.google.com/store/apps/details?id=sbs.smarbiz.nurscreen`. Google Play Developer API track read-back shows release name `1.0.3`, version code `4`, status `completed`; the uploaded bundle receipt has version code `4`. No release exists on the production track. This is an internal-testing rollout, not a public production rollout. No duplicate Android submission was created.
- iOS job `1933` / Build `189` reached `ARCHIVE SUCCEEDED` using XcodeGen after adding `info.path`, but the build script rejected the archive: app CFBundleVersion was `1` while the WidgetKit extension CFBundleVersion was `4`. The archive was not exported or uploaded; no IPA was stored.
- Corrected `apps/ios/project.yml` in screen commit `f8d2a2bd7fd68564f4123b5ad956b72d1e58a8b1` by explicitly substituting `CFBundleIdentifier=$(PRODUCT_BUNDLE_IDENTIFIER)`, `CFBundleShortVersionString=$(MARKETING_VERSION)`, `CFBundleVersion=$(CURRENT_PROJECT_VERSION)`, executable/name/package type and Info dictionary version in the generated app Info.plist. This preserves version 1.0.3 / build 4 and should make the app version match the widget.
- Publisher queue workflow commit `939ca5215d2cece132a90650f6dce766db22c655`, run `52605591008`, reused Android Build `188` (no Android rebuild) and queued iOS job `1937` / Build `190` on the Mac runner with source commit `f8d2a2bd7fd68564f4123b5ad956b72d1e58a8b1`. Cloud Mac workflow run `52605690871` was queued.
- Added authentic App Store screenshot/metadata workflow `nurscreen-apple-assets.yml`, Publisher commit `81f162a9287db5ee044950cbe60688d7a5f09d37`, run `52605644405`. It builds the app from the exact corrected source on iOS simulators, captures direct unaltered iPhone/iPad screenshots, and uploads them to Publisher assets and App Store Connect. It also prepares existing version 1.0 as 1.0.3, fills de-DE metadata from the existing Publisher localization, sets the privacy-policy URL from the existing Publisher value, and records the evidence-backed `USES_THIRD_PARTY_CONTENT` declaration based on the checked-in Tanzil and QuranEnc license records. It does not submit the app for review.
- App Store Connect app ID `6853344539` currently has an editable version draft but no uploaded build or screenshots. Its de-DE app-info localization had no privacy-policy URL; the workflow will set it to the already verified `https://quran.smarbiz.sbs/privacy`. The App Store app privacy questionnaire is not exposed by the App Store Connect API; do not invent answers. If Apple requires this and it is not already complete, the owner must complete it in App Store Connect.


## 2026-12-29 20:23 UTC — latest independent audit and current stop point

- Latest read-only audit workflow `52606253372` succeeded; runner job `162784621668`. It re-read Publisher app 7 / release 99, artifact records and live Google Play / App Store Connect state using the corrected SSH key helper and strict host-key verification.
- Google Play internal testing is confirmed independently:
  - Publisher Android Submission row `130`, state `in_review`, external receipt/version code `4`.
  - Google Play Developer API bundle list contains version code `4` and SHA-256 `52c632fd105f505c979811f26746f2823fd710a11c4abd4763c0766be87b4e75`.
  - Track `internal` contains release `1.0.3`, version code `4`, status `completed`; production track has no release. `completed` here means rollout completed to the internal track, not public production.
- Android Build `188` and Build job `1932` remain successful. Stored artifact checksum matches; bundle contains all 13 Quran parts. Its manifest is verified for package `sbs.smarbiz.nurscreen`, version `1.0.3`, version code `4`, target SDK 36.
- Latest iOS Build `190` / job `1937` is running at 65% in the Mac agent as of audit timestamp. It is pinned to source commit `f8d2a2bd7fd68564f4123b5ad956b72d1e58a8b1`. Build `189` / job `1933` failed after archive because app Info.plist CFBundleVersion was `1` while widget extension CFBundleVersion was `4`; the current source now explicitly sets app bundle version substitutions. No IPA exists for Build 190 yet.
- Cloud Mac orchestration run `52605690871`, runner job `162782721837`, is in progress at the `Claim and execute macOS jobs` step. Latest audit observed job `1937` running with no error. Do not start a parallel iOS build.
- Genuine iPhone/iPad App Store screenshot and metadata workflow run `52605644405` is pending with no runner job yet; an earlier attempt `52605050755` remains queued. It waits for the Mac runner, which is currently occupied by job `1937`. Workflow is configured to create screenshots from the actual simulator app and set the de-DE privacy policy URL / content-rights declaration. It does not submit for review.
- App Store Connect still has no uploaded build, no screenshot sets and no review submission. Existing version draft is `1.0` in `PREPARE_FOR_SUBMISSION`; the workflow must prepare its localization and screenshots before submission. App-info de-DE privacy policy URL and content-rights declaration were still null in this audit, so the queued asset/metadata workflow has not yet applied them.
- No duplicate Apple submission exists. Do not enqueue Apple review submission until Build 190 is signed and validated, uploaded build processing is complete, genuine screenshots and metadata are present, and App Store Connect has no active review submission.
- Correction to the previous interim note: the current live Publisher Android Submission primary key is `130` (not the provisional ID `4` cited from the first queue log); the actual store receipt is version code `4`.


## 2026-12-29 20:44 UTC — iOS IPA uploaded and Apple processing VALID

- iOS Build `190` / Publisher build job `1937` succeeded from source commit `f8d2a2bd7fd68564f4123b5ad956b72d1e58a8b1`. Archive and export both succeeded; signed IPA validation confirmed app bundle `sbs.smarbiz.nurscreen`, widget bundle `sbs.smarbiz.nurscreen.widget`, version `1.0.3`, build `4`, all four iPhone/iPad orientations, both embedded provisioning profiles, both code-signature resource files, and all 13 Quran JSON parts in each bundle.
- Stored IPA: `NurScreen_42fcYv3.ipa`, size `1,681,222` bytes, SHA-256 `d36fa47410b1527cce071979843eb4157b6d09bf0f3ed4b233c31c212a97a024`. Publisher Build 190 checksum matches.
- Apple binary upload job `1938` succeeded via `xcrun altool`. Apple Delivery UUID / App Store Connect build ID: `475efe6e-8bd5-464f-a533-c5a66464c41d`. App Store Connect processing state read back as `VALID`. Apple returned warning 90725 only: build uses iOS 26.5 SDK; from April 2027 new uploads/submissions must use iOS 27 SDK. This is not a current upload blocker.
- App Store Connect app ID `6853344539`; the uploaded build is version `4` and is valid. No App Store review submission exists yet. Existing App Store version draft is still `1.0` / `PREPARE_FOR_SUBMISSION`; it must be aligned to `1.0.3` by the metadata preparation workflow before review.
- Latest read-only Publisher audit: workflow `52610093643`, runner job `162797799117`, success. It confirms the Google Play bundle checksum/version and internal track, plus Apple build ID/state above.
- Android remains verified and submitted: Build `188`, SHA-256 `52c632fd105f505c979811f26746f2823fd710a11c4abd4763c0766be87b4e75`, Publisher submission `130`, Google Play internal track `completed`, state `in_review`; production track has no release.
- Apple screenshot/metadata is the remaining technical blocker. Existing Publisher assets include only the iOS app icon; there are no iOS screenshot assets. The first simulator capture workflow `52608212109` reached the screenshot capture step but hung, then was cancelled. A bounded capture retry was prepared; its subsequent push-triggered workflow runs did not create jobs. A separate verified Mac workflow is now running syntax validation for the screenshot workflow before further changes.
- No App Store review submission was attempted. Do not submit until the genuine iPhone/iPad screenshots, German store metadata, canonical privacy-policy URL, content-rights declaration, and build attachment are all verified. App privacy questionnaire values are not currently exposed by the read-only App Store Connect audit; do not invent them.
- No new Publisher application or release was created; app ID remains `7`, release ID remains `99`.


## 2026-12-29 21:02 UTC — screenshot workflow parser defect isolated and corrected

- The App Store screenshot workflow initially produced push runs with no jobs because a German multiline Python triple-quoted description escaped the YAML `run: |` block at line 251. This was diagnosed by a Ruby/Psych syntax check on the dedicated Mac runner.
- Replaced the multiline literal with a Python list joined by newline characters. The workflow is now recognized under its intended name and has a real job.
- Screenshot workflow run `52613105626`, runner job `162808158265`, has successfully installed pinned XcodeGen, generated the project, built the simulator app and selected iPhone/iPad simulator devices. It is currently executing the bounded screenshot capture step, with per-command timeouts and explicit progress logging.
- The previous stalled simulator run `52608212109` was cancelled; it did not create or upload any screenshots.
- Publisher Apple submission guard workflow is present at `.github/workflows/nurscreen-release-99-submit-apple.yml`; its first guard run `52613905919` correctly stopped before enqueue because the German App Store metadata and authentic screenshots had not yet been created. It did not submit or create a duplicate review.
- Publisher store compliance now has evidence-based NūrScreen declarations: no non-exempt encryption (offline SwiftUI/WidgetKit/UIKit/Foundation/Photos app, no networking or crypto dependency) and third-party content used (licensed Tanzil Quran text and Bubenheim/Elyas German translation).


## 2026-12-29 21:16 UTC — simulator capture moved to Apple Silicon retry

- Intel simulator screenshot run `52613105626` / job `162808158265` was cancelled after the simulator boot/capture step made no progress for over ten minutes. It did not reach screenshot transfer or metadata writes; no App Store screenshot asset was created.
- The next retry uses the supported GitHub-hosted Apple Silicon label `macos-26`, prefers the smaller iPhone 15 Pro Max and iPad A16 / 11-inch simulator devices, and enforces 300-second simulator boot timeouts. Device display types are selected from the actual simulator model, including iPhone 6.9-inch versus 6.7-inch and iPad 11-inch versus 13-inch.
- Latest screenshot workflow run `52615556573` is queued for the Apple Silicon runner. The only other active workflow at that moment is the unrelated A+ Studio release run `52614109232`; no unrelated workflow was changed.
- No iOS rebuild or IPA replacement occurred. Existing verified IPA Build 190 and Apple processing state VALID remain intact.


### Correction to simulator-capture diagnosis (2026-12-29 21:21 UTC)

- The cancelled Intel screenshot run `52613105626` was slow, not stalled at the iPhone stage: logs show iPhone 17 Pro Max booted, the app installed/launched, and an authentic iPhone screenshot was captured. The workflow was cancelled after it began booting iPad Air 13-inch (M4); that screenshot was not completed and neither image was transferred to Publisher.
- The next retry uses iPhone 15 Pro Max and iPad A16/11-inch devices, but first-boot on the earlier iPhone took about 6–7 minutes. Therefore the boot timeout was raised from 300 to 600 seconds and job timeout to 60 minutes to allow both authentic captures to complete.
- New retry run `52616499188` replaces `52616236156`; only the new run should continue.

## 2026-12-30 — final store submission recovery

### Verified artifacts and Apple metadata

- Preserve the existing signed iOS Build 190; do not rebuild. App Store Connect build ID 475efe6e-8bd5-464f-a533-c5a66464c41d, processing VALID, version 1.0.3 / build 4, IPA SHA-256 d36fa47410b1527cce071979843eb4157b6d09bf0f3ed4b233c31c212a97a024.
- App Store Connect app 6853344539, version 1.0.3, version record 1544f681-67d6-4781-92ae-17145712cf32, last verified state PREPARE_FOR_SUBMISSION, with Build 190 attached.
- Preserve the existing screenshots; no regeneration occurred. iPhone set APP_IPHONE_67 contains screenshot ID 17c00019-87db-8d1b-803b-655c55dd2ccb, delivery COMPLETE, no errors. iPad set APP_IPAD_PRO_3GEN_11 contains screenshot ID 5e400019-87db-8d1b-800f-0f283a199dca, delivery COMPLETE, no errors. Publisher asset IDs remain iPhone 28, iPad 29.
- de-DE metadata and privacy policy URL https://quran.smarbiz.sbs/privacy-policy are saved. App content-rights declaration is USES_THIRD_PARTY_CONTENT.
- Owner approved reuse of the same A+ Solution GmbH App Review contact used by its other apps. Publisher apps/publisher/review_contacts.py now maps that approved contact to nurscreen; App Store review-detail record 104c5829-ddc6-4df5-b4df-0810faa4de72 confirms first name, last name, phone and email are present. No demo login is required.
- Apple age-rating declaration 059b7d97-8378-452a-b068-b7e0bc67387e is now complete. App-derived answers declare no UGC, social, chat, advertising, shared location, unrestricted browser, medical, sexual or gambling features; infrequent references/themes for war/conflict, fear/punishment, alcohol and weapons, and infrequent realistic violence; no graphic/sadistic violence. Apple normalizes submitted INFREQUENT values to INFREQUENT_OR_MILD in its read response. The app corpus and native UI were inspected before these answers were set.
- A failed earlier submit job 1942 created empty Apple review draft a323425a-2462-4047-bf4c-66da16a67338 in READY_FOR_REVIEW with no items; it is reusable and must not be duplicated.
- Latest guarded Apple submission workflow run 52698162335 passed preflight and enqueued Publisher job 1944 for existing Build 190 / release 99. At this checkpoint the job was queued; this is not yet proof of official App Review submission. Verify the actual review-submission item and Apple state after job 1944 completes.

### Google Play production promotion

- Preserve the existing Android Build 188, version code 4, SHA-256 52c632fd105f505c979811f26746f2823fd710a11c4abd4763c0766be87b4e75, source commit 64440921eea041257815301aa8af4c0c3dc828c6; no AAB rebuild or re-upload occurred.
- Publisher Android Submission 130 remains intact on internal testing. Google Play read-back confirms internal track release 1.0.3, version code 4, status completed.
- Guarded production promotion workflow run 52697865701 succeeded. It reused Build 188, verified all 13 Quran parts and the exact internal version code, then committed the same version code 4 to the Google Play production track as a draft.
- Google Play edit commit receipt: 11998980825944330693. Validation and commit succeeded with manual_review_required=false; the changes were sent for review. A subsequent read-only audit 52697941598 confirmed production track contains version 1.0.3, version code 4, status draft. This is not a public rollout; wait for Google's review and then the normal rollout decision.
- Google track list contains alpha, beta, internal, and production; alpha and beta currently have no testers configured. The connected Publisher account record does not expose whether the Play developer account is personal/organization or its creation date. No production-access/closed-testing rejection was returned by the production API commit; if Google later presents a production-access gate in Console, record its exact wording before changing tracks or inviting testers.

### Remaining verification at checkpoint time

- Confirm Publisher job 1944 results in a real Apple review submission item and record the actual submission ID/state. Do not equate the successful GitHub preflight or queued Publisher job with submission.
- Recheck public homepage and /privacy-policy over HTTPS.
- Update this checkpoint again with the final Apple receipt/state and the final public-site checks. Do not wait for external review decisions after both store submissions have been accepted.

## 2026-12-30 — final Apple gate audit and owner-only blockers

- Latest read-only Publisher audit run 52698486848 succeeded. Public checks in the same run verified homepage HTTP 200 and privacy-policy HTTP 200 with expected NūrScreen/Datenschutz content.
- Apple submission attempt: Publisher job 1944 failed after reaching Apple's final review-submission validation. No App Store review item was added; the existing reusable review draft a323425a-2462-4047-bf4c-66da16a67338 remains READY_FOR_REVIEW with zero items. Do not create a duplicate draft.
- The failed job's exact Apple blockers were:
  1. STATE_ERROR.SCREENSHOT_REQUIRED.IPAD_13_PROFILE — Apple requires a 13-inch iPad screenshot. The current 11-inch screenshot (asset 29, 1640×2360, APP_IPAD_PRO_3GEN_11) remains COMPLETE but does not satisfy this profile. Do not alter or regenerate existing iPhone/iPad 11-inch screenshots. A separate genuine 13-inch simulator screenshot is needed.
  2. Missing appStoreVersion copyright attribute. Owner must provide the exact copyright text; do not infer legal ownership.
  3. STATE_ERROR.APP_DATA_USAGES_REQUIRED — App Privacy data-handling answers have not been published in App Store Connect. Apple's App Store Connect Help requires an Account Holder/Admin/App Manager to complete and publish App Privacy responses in the App Privacy UI. Source inspection shows the iOS app is offline-only, with no network/analytics/third-party SDK or account/chat features; the likely accurate declaration is "No, we do not collect data from this app", but the owner must verify and publish it.
  4. STATE_ERROR.APP_PRICING_REQUIRED — no App Store price schedule exists. Owner must choose Free or a paid price tier; do not choose a commercial price without approval.
- The missing primary category was resolved separately: workflow 52699401712 succeeded and App Store Connect read-back confirmed primary category REFERENCE for app info 059b7d97-8378-452a-b068-b7e0bc67387e. This is appropriate for the offline Quran verse/reference app.
- Apple metadata now verified: version 1.0.3 record 1544f681-67d6-4781-92ae-17145712cf32, attached Build 190 VALID; both existing screenshot deliveries COMPLETE; German metadata, privacy policy, third-party content rights, export compliance, age rating and approved review contact are present.
- Android production promotion remains accepted: Google Play commit 11998980825944330693, Build 188/versionCode 4, production track draft, manual_review_required=false. Internal track and Submission 130 remain unchanged. Production is not yet publicly rolled out.
- No new IPA/AAB build or upload occurred. No screenshot was regenerated. The remaining Apple requirements are owner-only decisions/actions listed above. Once supplied, reuse the existing READY_FOR_REVIEW draft and existing Build 190; do not rebuild or duplicate the review submission.

## 2026-12-30 — resume existing 13-inch screenshot, independent store gates

- Owner authorized Free pricing, copyright © 2026 A+ Solution GmbH subject to verified ownership, existing genuine iPad screenshot and final submission. No new builds/releases/app records.
- Capture run 52703554693 logged iPad Air 13-inch (M4), 2048×2732, SHA-256 41cf8ef33c1def0d1ec0e9f0675889d3ada5c05fce263265ece091da349735e9; capture and transfer succeeded. Both this run and placement run 52703800282 failed subsequently in pricing reads (Apple HTTP 404, no resource of type null with id 6853344539). Copyright read-back assertion preceded pricing in both workflows; placement had not been reached.
- Publisher commit 98f254bf1c219fde33841f3ce140b13029f80020 removes pricing/copyright operations from the placement workflow and pins the recovered screenshot digest, existing app/version/localization, and IPAD_13_PROFILE. No simulator rerun. Actual placement receipt pending.
- Apple documentation confirms v1 appPriceSchedules/{id}/manualPrices and automaticPrices; shared client prefixes /v1, so a literal /v3/... path would be invalid. Investigate using the documented price schedule include response, no blind price schedule replacement.
- App Privacy requires authenticated App Store Connect UI; no browser-control tool is exposed in this chat. Publication remains unverified. Keep existing review draft a323425a-2462-4047-bf4c-66da16a67338 and signed Build 190. Google production edit receipt 11998980825944330693 remains the last documented proof; do not duplicate.

### 13-inch placement completed

- Isolated placement run 52708174981 reached placement state ACTIVE and failed only because the local assertion did not recognize ACTIVE. Verification-only commit 3f99153609242dcb1f4a924d2f9a08f0120dc86e refused new upload/placement and run 52708420490 succeeded.
- Actual Apple screenshot asset e2800019-87db-8d1b-803d-1367a005e5f1, state PREPARE_FOR_SUBMISSION; placement e5400019-87db-8d1b-8f3b-9c599f6d0ed5, ACTIVE, group IPAD_13_PROFILE; spec 19e742ba-9d8e-578f-a476-27b6bc58f6e0; Publisher asset 30. Exact 2048×2732 screenshot digest verified. No repeat upload in verification run.
- Independent free-pricing workflow commit 553c4a683f7ce94ed543938568ed833beec064de, run 52708563740. Uses official price-schedule and app price-point endpoints and refuses to overwrite an unverified existing nonzero schedule. Pricing result pending.

## 2026-12-30 — FREE pricing confirmed

- Failed pricing run 52708563740 returned HTTP 400 because both relationship include limits exceeded 50. Publisher commit 324cb197cdc50ab41f0edc0d80adecee5d2decbe caps them at 50, follows Apple pagination and verifies official price points. Run 52711536251 succeeded at 08:26 UTC. Apple schedule 6853344539 created, DEU base free, all returned prices verified zero: 1 manual + 174 automatic. No new builds or screenshots.
- Read-only audit commit 47cd4a722113fa0f41dc43250ab569a427dfde4b adds Google official production release lifecycle endpoint and Apple copyright/ACTIVE iPad placement readback. Run 52711636311 initiated. Correct earlier wording: production draft commit 11998980825944330693 alone is not proof of Google review submission. Lifecycle result is authoritative.
- App Privacy publication still requires authenticated ASC UI; this chat has no browser control/takeover capability. Official help: https://developer.apple.com/help/app-store-connect/manage-app-information/manage-app-privacy/ . Native signed release source contains offline resources, no network/ads/analytics, and local wallpaper export; select No, we do not collect data from this app, then Save and Publish, subject to owner confirming no other collection. Existing draft and Build 190 preserved.

### Live audit and exact remaining Apple gate

- Successful audit 52711636311, job 163135072568, confirmed signed Apple build 475efe6e-8bd5-464f-a533-c5a66464c41d VALID and attached, copyright © 2026 A+ Solution GmbH, ACTIVE IPAD_13_PROFILE placement e5400019-87db-8d1b-8f3b-9c599f6d0ed5, existing review draft a323425a-2462-4047-bf4c-66da16a67338 READY_FOR_REVIEW with zero items; version 1.0.3 PREPARE_FOR_SUBMISSION. Public site and policy checks passed. Google official lifecycle endpoint HTTP 200 confirmed production 1.0.3 / versionCode 4 RELEASE_LIFECYCLE_STATE_DRAFT, not in review. Earlier production draft receipt is not a review receipt.
- Direct guarded Apple submit workflow commit 3e7cced86308bad41d7044b458c212d9a6e8c38d; run 52711921524 failed with Apple 409 STATE_ERROR.ENTITY_STATE_INVALID, associated error STATE_ERROR.APP_DATA_USAGES_REQUIRED ("You must have published answers to your app's data usages."). No other eligibility errors returned. No duplicate draft or image created; no build or release created. App Privacy remains the only Apple eligibility blocker reported. Open https://appstoreconnect.apple.com/ with authorized account, select NūrScreen → App Privacy → No, we do not collect data from this app → Save → Publish. Browser control is unavailable in this chat; after publication rerun existing guarded submit workflow and verify actual item and WAITING_FOR_REVIEW/IN_REVIEW receipt. The direct workflow does not modify Publisher submission records; if successful reconcile Publisher readback separately.
- Google existing-production-draft submission workflow commit 44b7682197d0807d907353e518cddd280702787d, run 52711992635. Guarded to match sole existing production draft 1.0.3 / versionCode 4; no AAB upload or replacement of other releases. Checks official lifecycle before and after commit; final outcome pending.

### Final verified blockers — 08:29 UTC

- Google promotion run 52711992635 job 163136264284 read the official production lifecycle as RELEASE_LIFECYCLE_STATE_DRAFT for version 1.0.3 / versionCode 4. Attempted only to change the existing production draft to completed using the stored Build 188. Google rejected edit validation HTTP 400 INVALID_ARGUMENT: "Only releases with status draft may be created on draft app." The edit was not committed and cleanup ran; no duplicate release, build or submission. First production submission must be completed from authenticated Google Play Console (https://play.google.com/console/); select existing draft and send for review. Do not retry the same API mutation on the draft app.
- Apple 52711921524 returned only STATE_ERROR.APP_DATA_USAGES_REQUIRED; complete and publish App Privacy in authenticated App Store Connect, then rerun existing guarded submit workflow against the exact existing draft. Neither store has confirmed formal review submission. Do not describe release 99 as submitted to either production store yet. All other verified Apple metadata including FREE pricing across 175 returned prices, copyright, ACTIVE iPad placement and signed VALID Build 190 is preserved. No new builds, app/release records or screenshots.
