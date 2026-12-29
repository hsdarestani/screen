# NūrScreen implementation checkpoint

Updated: 2026-12-29

## GitHub progress commits

- `fdbc6519be199a82964398b259e44488cab0f4c8` — initial persistent checkpoint.
- `fff73959e9e57344543e5c47ddeff01f4346745d` — first product tree.
- `6a38f56719d5899efceaa1116291d23fe84468ed` — corrected tree attempt.
- `c40a74135d5c36e035f9492b3f808b7344d8a019` — final UTF-8 product sources and split Quran parts.
- `bd03d338a23b29828462375fbfec9b1546e6f358` — corrected Glance Compose colors.
- `633ec73b8a14f73ee79bc165ed7f8665d557b944` — validates deployment secrets before SSH.
- `2656886c927c099ebec173f84a142b210413f119` — deployment instructions.
- `c1fdcafd85feb9b113b204bcc9a9ab3823e71862` — latest CI verification.
- `d81072843c99ac27687c19ca84415a582f4d4c7a` — deployment attempt and live-status checkpoint.
- `c6f77df752decd771cb0ee4c9920f3b478dfa983` — aligns Android Java/Kotlin JVM targets after Publisher build failure.
- `4e9445688deeef25f575000635654b8bbd05683c` — repairs malformed Android Compose activity after Publisher compilation errors.
- `ea9753e97ff0215095f209e58e7547d64f7a1cbf` — fixes the Compose `Modifier` import exposed by Publisher build.
- `519ca231b7ec8801a0c4b63f19e11d33926f87a0` — records Publisher release 99 build findings.
- `a894d47571f3f0be080e8b4c800ab788e0038767` — applies Publisher's injected Android upload key to the native Gradle release bundle and uses Publisher version/build environment values.

## Publisher state

- Publisher application created without duplicating store records: app ID `7`, name `NūrScreen`, repository `https://github.com/hsdarestani/screen`, package/bundle `sbs.smarbiz.nurscreen`, framework Native.
- Publisher sync repository job `1894` succeeded.
- Publisher sync store status job `1895` succeeded.
- Store sync result confirms Apple app `NürScreen`, SKU `nurscreen`, bundle ID `sbs.smarbiz.nurscreen`, locale `de-DE`. Google review count returned 0. No duplicate store app was created.
- Release `99`, version `1.0.3`, build `4`, source commit `ea9753e97ff0215095f209e58e7547d64f7a1cbf` is the active release. No new release was created.
- Android job `1906` succeeded and stored a 7.7 MB AAB. Direct inspection of the stored artifact verified ZIP structure and package identity `sbs.smarbiz.nurscreen`. Publisher Result recorded artifact SHA-256 `e765b012e2f2e4a7ebba03da255ac0be3c8635bd92298184b3e3432c3b98e1d9` and upload certificate SHA-256 `4D:A8:ED:07:94:0A:09:9D:CF:BD:58:69:EE:95:FB:98:05:51:DE:52:83:EB:E8:F3:33:8E:C7:C9:15:BF:F5:8A`. The artifact contained no META-INF JAR signature because the injected Publisher key was written under `/android` while the project did not configure that key. The source fix is committed in `a894d47571f3f0be080e8b4c800ab788e0038767`. Job `1906` must be rebuilt from this commit before Google submission.
- Publisher app build configuration now includes the native XcodeGen archive/export command and IPA glob. iOS job `1908` is queued for A+ Cloud Mac · GitHub Actions.
- Deployment workflow run `52407954421` is queued for the same implementation release and must be monitored for protected-secret validation.
- German localization `de-DE` is present. Current release readiness has 13 passed, 2 warnings and 3 errors. Remaining errors include missing icons, screenshots and successful iOS build.
- Android build config remains `cd apps/android && gradle bundleRelease` with artifact glob `apps/android/app/build/outputs/bundle/release/*.aab`.

## Recovery update — 2026-12-29

- Android job 1909 is verified successful from implementation revision `a894d47571f3f0be080e8b4c800ab788e0038767`. Publisher's execution log shows the exact checkout, Gradle `signReleaseBundle`, package `sbs.smarbiz.nurscreen`, and signed AAB upload. The `jarsigner` warnings are container/JarInputStream warnings for Android App Bundle entries. Publisher reports the AAB as a signed artifact and stores the upload certificate fingerprint `4D:A8:ED:07:94:0A:09:9D:CF:BD:58:69:EE:95:FB:98:05:51:DE:52:83:EB:E8:F3:33:8E:C7:C9:15:BF:F5:8A`.
- iOS job 1908 remains failed before compilation with `ios_signing_not_configured`. The next operation is a Publisher-side idempotent provisioning fix for the app and WidgetKit bundle identifiers, followed by a new iOS build attempt on release 99.

## Publisher signing recovery — 2026-12-29

- Publisher signing fix committed as `a11ec4842d2d0814ea0be4c754a6e4236859a625` in `hsdarestani/publisher`. It makes iOS signing provisioning idempotent for the NūrScreen app and WidgetKit bundle, using the existing Apple Store account and Publisher-managed Apple Distribution certificate/profile flow. No signing secrets were written to source.
- Publisher deployment workflow run `52507022003` and release orchestration run `52507021908` were triggered by that commit and are queued. They must be verified before relying on the new signing endpoint.
- The next long-running operation is retrying iOS build on existing release `99` after deployment health is confirmed. No new release will be created.

## Verification

- `npm test` passes 4 tests.
- `npm run check:native` passes 7 source checks.
- CI run `52394196547` completed successfully for `c1fdcafd85feb9b113b204bcc9a9ab3823e71862`.
- Deployment run `52397278032` failed at protected secret validation because `SSH_PRIVATE_KEY`, `SSH_KNOWN_HOSTS`, `SSH_HOST`, `SSH_USER` are empty. No SSH or VPS changes occurred.
- Live `https://quran.smarbiz.sbs/healthz` still returns `screen-infrastructure-ready`.
- Live `https://quran.smarbiz.sbs/support` still returns `Screen infrastructure reserved; application not deployed.`
- Android and iOS device acceptance remains pending.

## Outstanding

1. Rebuild Android release 99 from `a894d47571f3f0be080e8b4c800ab788e0038767` and verify AAB META-INF signature, certificate and package identity.
2. Complete queued iOS job `1908` and verify signed IPA plus app and WidgetKit bundle identities.
3. Upload original app icons and authentic Android/iOS screenshots. Do not fabricate screenshots.
4. Perform supported emulator or real-device acceptance for Android and iOS.
5. Monitor deployment run `52407954421`. If protected secrets remain empty, configure them with the authorized Publisher VPS SSH helper values, then rerun the workflow.
6. Re-run readiness, upload signed artifacts, then submit to Google Play and App Store Connect. Record exact submission IDs and status.
7. Verify all public web routes after deployment.

## Exact continuation

Keep release `99` and use source revision `a894d47571f3f0be080e8b4c800ab788e0038767` for the Android rebuild. Do not create a new release. Inspect job `1908` and the deployment run `52407954421` while they execute. Preserve Publisher, TaskService, SadiQ and active Caddy routes. Never expose SSH credentials in chat or commits.


## Publisher deployment and release orchestration — 2026-12-29

- Publisher deployment workflow run `52507022003` completed successfully from commit `a11ec4842d2d0814ea0be4c754a6e4236859a625`. The new iOS signing provisioning code is deployed through the existing protected Publisher infrastructure.
- Publisher release orchestration run `52507021908` is still in progress. Its final Apple/Google outcomes must be recorded when available.
- The next long-running operation is an iOS build retry on existing release `99`, after confirming the release source uses implementation revision `a894d47571f3f0be080e8b4c800ab788e0038767`.


## iOS build retry started — 2026-12-29

- Release 99 source commit was corrected in Publisher admin to `a894d47571f3f0be080e8b4c800ab788e0038767`, preserving version 1.0.3 build 4 and the existing release ID.
- Publisher iOS build job `1914` was queued from release 99 after deployment run `52507022003` succeeded. The build is configured to provision and sign both `sbs.smarbiz.nurscreen` and `sbs.smarbiz.nurscreen.widget` through the new Publisher signing bundle endpoint.
- Job URL: `https://publisher.smarbiz.sbs/apps/jobs/1914/`.
- This job is the current long-running operation. Its final artifact and signing output must be verified before upload or submission.


## iOS build 1914 signing failure — 2026-12-29

- Cloud Mac workflow run `52508350811` (job `162447475876`) reached Publisher and claimed build job `1914` successfully.
- The build stopped during Apple signing provisioning before compilation. Apple API returned HTTP 409 `ENTITY_ERROR.ATTRIBUTE.INVALID` because the generated WidgetKit profile name contained the Unicode title `NūrScreen Widget`.
- No IPA was produced. The signing service needs an ASCII-safe deterministic WidgetKit profile name, then Publisher must be redeployed before the next retry.
- Run URL: `https://github.com/hsdarestani/publisher/actions/runs/52508350811`.


## Apple API naming fix — 2026-12-29

- Publisher commit `bc1d14eb5aedb66f8e85bda89e443d0efd4b937c` changes the WidgetKit Apple Bundle ID display name from the Unicode app title to the ASCII-safe slug-based name `nurscreen Widget`.
- This addresses the exact Apple 409 from run `52508350811`. The existing main app bundle identifier and release 99 are unchanged.
- The Publisher deployment workflow triggered by this commit must complete successfully before retrying iOS job 1914.


## Publisher ASCII naming deployment — 2026-12-29

- Publisher deployment run `52509094349` completed successfully from commit `bc1d14eb5aedb66f8e85bda89e443d0efd4b937c`, including the ASCII-safe WidgetKit bundle display name.
- The next operation is retrying existing iOS build job `1914` from release 99. No new release or duplicate Apple registration will be created.


## iOS build retry 1915 started — 2026-12-29

- After deployment run `52509094349` succeeded, release 99 was retried through Publisher. New iOS job `1915` is queued with the ASCII-safe Apple WidgetKit bundle name.
- Job URL: `https://publisher.smarbiz.sbs/apps/jobs/1915/`.
- Previous job `1914` remains recorded as the failed Apple API naming attempt. The current long-running operation is job 1915 and must be verified for both bundle profiles, signed IPA output and package identity.


## iOS build 1915 toolchain failure and recovery — 2026-12-29

- Cloud Mac workflow run `52509965467` (job `162452997325`) successfully claimed Publisher job `1915` and checked out implementation revision `a894d47571f3f0be080e8b4c800ab788e0038767`.
- The build failed before Xcode compilation because the runner image did not include `xcodegen` (`/bin/sh: xcodegen: command not found`). No IPA was produced.
- Publisher app build configuration was updated and saved to install `xcodegen` with Homebrew only when absent, then run the same XcodeGen, archive and export commands. Release 99, source commit and bundle identifiers remain unchanged.
- The next operation is a new iOS build from release 99 using this fallback.


## iOS build retry 1916 started — 2026-12-29

- Publisher job `1916` is queued for release 99 after saving the XcodeGen fallback. It still uses source revision `a894d47571f3f0be080e8b4c800ab788e0038767` and the two required iOS bundle identifiers.
- Job URL: `https://publisher.smarbiz.sbs/apps/jobs/1916/`.
- The current long-running operation is job 1916. Verify Cloud Mac execution, signed IPA output, both app and WidgetKit bundle IDs, and artifact metadata before store actions.

## iOS build 1916 signing configuration failure — 2026-12-29

- Publisher job `1916` reached the Cloud Mac and completed the XcodeGen fallback, but archive signing failed because both generated targets lacked `DEVELOPMENT_TEAM`.
- Exact Xcode errors were `Signing for "NurScreenWidget" requires a development team` and `Signing for "NurScreen" requires a development team`. No IPA was produced.
- The connected Apple account exposes Team ID `884MVA2MD5`. The durable source fix adds `DEVELOPMENT_TEAM: 884MVA2MD5` to both targets in `apps/ios/project.yml`.
- Source fix commit: `3d642f7fdb41b3fccb9bc7df320890820545951e`.
- The next iOS build must use source revision `3d642f7fdb41b3fccb9bc7df320890820545951e` on existing release `99`. Do not create a new release.


## iOS build retry 1917 launched — 2026-12-29

- Release 99 source was updated to `3d642f7fdb41b3fccb9bc7df320890820545951e`, which adds Apple Team ID `884MVA2MD5` to both the NurScreen and NurScreenWidget XcodeGen targets.
- Publisher job `1917` was queued from the existing release 99 without creating a duplicate release. Job URL: `https://publisher.smarbiz.sbs/apps/jobs/1917/`.
- The automatic Cloud Mac workflow is running as GitHub Actions run `52528959473` (job `162517169313`, run `3440`, head SHA `461dfffd8c6123bdef93c59debc9cce574d4151c`). It claimed the job and is executing the macOS agent.
- Current status at checkpoint time: Publisher job still running, no success or artifact claim yet. Monitor job 1917 and record the archive/IPA result before any Apple submission action.


## Release 99 continuation — 2026-12-29

- Publisher access restored via authorized sign-in. Release 99 remains version 1.0.3 (4) and source revision `f19be9660cb0e14aee600b3c58ecd624719b86e2`. No new release was created.
- Android build 1909 and the newer build 1919 are both succeeded and signed; 1919 is attached to release 99. However, **both actual execution logs show `copyQuranAssets NO-SOURCE`**, and both used the forced checkout of `a894d47571f3f0be080e8b4c800ab788e0038767`. Source confirms the Gradle relative path resolves incorrectly from the app module, and QuranRepository.daily() divides by the number of loaded verses. A signed but empty-corpus bundle is not a valid product; do not submit it. It requires the smallest necessary source fix and one replacement build using the same release, not arbitrary rebuilding.
- Release readiness shows 13 passed, 2 warnings and 3 errors (Android/iOS icons, iOS build, Android/iOS screenshots warnings). No submission recorded. Android must be first once the actual corpus and mandatory assets are verified.
- iOS job 1920 failed in Swift compilation, producing no IPA: `NurScreenWidget.swift:8` invalid literals `.898`, `.722`, `.4`. Export subsequently failed because archive failed / ExportOptions.plist absent. Earlier signing and Xcode-generated target setup reached actual compilation. Fix decimal literals in both targets, validate project/plist/signing/export and corpus resources before retrying.
- Publisher web deployment run 52556805139 failed after successful isolated service startup and host health check. Caddy remained Running (not recreated), and the workflow failed after validating the old mounted configuration. Publisher commit `be7bf75b32a63e8aa75baa376b2976ad69f6e4a0` adds `--force-recreate` to Caddy only. A candidate-config validation and rollback path must be in place before running; preserve other production services. Public acceptance not yet established.


### Android recovery started and listing assets — 2026-12-29

- Android source commit `7fd0809cf4c83b9eb2cb78aea1aa0602270d90b6` corrects asset packaging and adds the 13-part build guard. Publisher Android build command explicitly checks the resulting AAB ZIP contains all 13 files; no previous valid artifact is replaced unnecessarily. Job [1921](https://publisher.smarbiz.sbs/apps/jobs/1921/) queued and then Running on existing release 99. Await exact result before submission.
- Original launcher vector `apps/android/app/src/main/res/drawable/ic_nur.xml` was rasterized without redesign to opaque PNGs (512x512 Android; 1024x1024 iOS). Both de-DE app-icon records were uploaded to Publisher and verified present. Authentic native screenshots are still outstanding; no mock screenshots were uploaded.
- Publisher compliance generation run [1](https://publisher.smarbiz.sbs/compliance/runs/1/) started from the repository. Do not apply unverified declarations or invent target-audience answers.
- Publisher app-specific deployment workflow safety patch committed as `41beb86c4f8e92766fc1f9a02ae777e77566dd40`: exact candidate and mounted rollback validation, other routes unchanged check, scoped Caddy-only recreation, on-host edge checks and rollback, and public health corpus/privacy checks. No unrelated infrastructure changes. Workflow must be dispatched and verified.
