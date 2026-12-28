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
- `[pending]` — this checkpoint update records Publisher release 99 build findings.

## Publisher state

- Publisher application created without duplicating store records: app ID `7`, name `NūrScreen`, repository `https://github.com/hsdarestani/screen`, package/bundle `sbs.smarbiz.nurscreen`, framework Native.
- Publisher sync repository job `1894` succeeded.
- Publisher sync store status job `1895` succeeded.
- Store sync result confirms Apple app `NürScreen`, SKU `nurscreen`, bundle ID `sbs.smarbiz.nurscreen`, locale `de-DE`. Google review count returned 0. No duplicate store app was created.
- Release `99`, version `1.0.3`, build `4`, source commit `ea9753e97ff0215095f209e58e7547d64f7a1cbf` is the active release. No new release was created.
- Android job `1906` succeeded. Gradle ran `:app:signReleaseBundle`, and Publisher stored an AAB artifact at `/media/builds/2026/12/app-release_RmPayvN.aab` (7.7 MB). The job log then ran `jarsigner -verify` and printed `no manifest` / `jar is unsigned`. This is an AAB-container verification mismatch, so the stored artifact must be verified through Publisher's artifact/package checks before any rebuild.
- iOS job `1907` failed before compilation because release build configuration lacked `build_config.ios_command` and `ios_artifact`. The native project is XcodeGen-based at `apps/ios/project.yml`, with app bundle `sbs.smarbiz.nurscreen` and WidgetKit bundle `sbs.smarbiz.nurscreen.widget`. Publisher app build configuration is being extended with an archive/export command and IPA artifact glob.
- German localization `de-DE` is present. Current release readiness has 13 passed, 2 warnings and 3 errors. Remaining errors include missing icons, screenshots and successful iOS build.
- Android build config is `cd apps/android && gradle bundleRelease` with artifact glob `apps/android/app/build/outputs/bundle/release/*.aab`.

## Verification

- `npm test` passes 4 tests.
- `npm run check:native` passes 7 source checks.
- CI run `52394196547` completed successfully for `c1fdcafd85feb9b113b204bcc9a9ab3823e71862`.
- Deployment run `52397278032` failed at protected secret validation because `SSH_PRIVATE_KEY`, `SSH_KNOWN_HOSTS`, `SSH_HOST`, `SSH_USER` are empty. No SSH or VPS changes occurred.
- Live `https://quran.smarbiz.sbs/healthz` still returns `screen-infrastructure-ready`.
- Live `https://quran.smarbiz.sbs/support` still returns `Screen infrastructure reserved; application not deployed.`
- Android and iOS device acceptance remains pending.

## Outstanding

1. Save the native iOS archive/export configuration in Publisher app 7, build release 99, and verify a signed IPA plus both bundle identities.
2. Verify the stored Android AAB with Publisher's artifact/package/signature checks. Rebuild only if invalid.
3. Upload original app icons and authentic Android/iOS screenshots. Do not fabricate screenshots.
4. Perform supported emulator or real-device acceptance for Android and iOS.
5. Configure the four protected GitHub environment secrets with the authorized Publisher VPS SSH helper values, then rerun deployment workflow `52397278032` or a new run for the same implementation revision.
6. Re-run readiness, upload signed artifacts, then submit to Google Play and App Store Connect. Record exact submission IDs and status.
7. Verify all public web routes after deployment.

## Exact continuation

Keep release `99` and source revision `ea9753e97ff0215095f209e58e7547d64f7a1cbf`. Save `build_config.ios_command` and `build_config.ios_artifact` in Publisher app `7`, run the existing iOS build action, and inspect job `1907` replacement result. Inspect the stored Android artifact from job `1906` in Publisher before rebuilding. Separately configure the protected deployment secrets and rerun `.github/workflows/deploy.yml`. Preserve Publisher, TaskService, SadiQ and active Caddy routes. Never expose SSH credentials in chat or commits.
