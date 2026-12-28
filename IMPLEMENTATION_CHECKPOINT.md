# NūrScreen implementation checkpoint

Updated: 2026-12-29

## GitHub progress commits

- `fdbc6519be199a82964398b259e44488cab0f4c8` — initial persistent checkpoint.
- `fff73959e9e57344543e5c47ddeff01f4346745d` — first product tree.
- `6a38f56719d5899efceaa1116291d23fe84468ed` — corrected tree attempt.
- `c40a74135d5c36e035f9492b3f808b7344d8a019` — final UTF-8 product sources and split Quran parts.
- `bd03d338a23b29828462375fbfec9b1546e6f358` — corrected Glance Compose colors.
- `633ec73b8a14f73ee79bc165ed7f8665d557b944` — validates deployment secrets before SSH.
- `2656886c927c099ebec173f84a142b210413f119` — deployment instructions. This is the current verified main revision.

## Completed

- Reference video analysis and official platform decision recorded in `docs/PRODUCT_ANALYSIS.md` and `docs/OFFICIAL_API_NOTES.md`.
- Complete 6,236-ayah offline corpus fetched and split into reproducible parts. Arabic is Tanzil Uthmani. German is Bubenheim/Elyas via AlQuran Cloud. Source terms are in `packages/quran-data/LICENSES.md`.
- German-first public web product, support pages, privacy page, licensing page and read-only verse API created in `apps/web`.
- Android native project created with wallpaper rendering, `WallpaperManager.FLAG_LOCK`, WorkManager, boot rescheduling and Jetpack Glance keyguard/home widget.
- iOS SwiftUI app and WidgetKit extension created with `accessoryRectangular` Lock Screen widget, Home Screen sizes, offline timeline and supported wallpaper export.
- Isolated Docker deployment, conservative resource limits, manual protected deployment workflow and Caddy fragment created.
- Automated data, API and native source checks created.

## Verification

`npm test` passes 4 tests. `npm run check:native` passes 7 source checks. GitHub Actions runs `52392165564`, `52392525111`, `52393013239`, `52393804887` and `52394029056` completed successfully for the current implementation and its Docker build. The public domain still returns the prepared infrastructure response `screen-infrastructure-ready`, so application deployment has not been run. Protected deploy run `52393385816` stopped at upload because `SSH_PRIVATE_KEY`, `SSH_KNOWN_HOSTS`, `SSH_HOST` and `SSH_USER` were empty in the `nurscreen-production` environment. No SSH connection or VPS change occurred. Commit `633ec73b8a14f73ee79bc165ed7f8665d557b944` adds a preflight that reports missing secrets before any SSH setup. Docker, Android Gradle and Xcode are unavailable in this Linux execution environment, so Android/iOS device checks remain pending. The Glance widget color provider was corrected to use Compose `Color` in commit `bd03d338a23b29828462375fbfec9b1546e6f358`.

## Outstanding

1. Run Android Gradle build and real-device acceptance on a host with Android SDK/Gradle.
2. Generate/build the iOS Xcode project on macOS and perform real-device acceptance on iOS 17+.
3. Configure the protected GitHub environment secrets for the existing Publisher VPS and run `.github/workflows/deploy.yml` after owner approval.
4. Verify public `https://quran.smarbiz.sbs/healthz` and support pages after deployment.
5. Prepare signed store artifacts and screenshots. Do not submit to stores until owner approval.

## Exact continuation

Start at the repository root, run `npm test && npm run check:native`, then continue with the first outstanding item. Do not repeat infrastructure provisioning. Preserve Publisher, TaskService, SadiQ and active Caddy routes.
