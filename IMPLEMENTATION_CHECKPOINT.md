# NūrScreen implementation checkpoint

Updated: 2026-12-29

## Completed in this checkpoint

- Product handoff checkpoint committed to GitHub before implementation.
- Reference video analysis and official platform decision recorded in `docs/PRODUCT_ANALYSIS.md`.
- Complete 6,236-ayah offline corpus fetched and merged from Tanzil Uthmani and Bubenheim/Elyas via AlQuran Cloud, with source terms in `packages/quran-data/LICENSES.md`.
- German-first public web product, support pages, privacy page, licensing page and read-only verse API created in `apps/web`.
- Android native project created with wallpaper rendering, `WallpaperManager.FLAG_LOCK`, WorkManager, boot rescheduling and Jetpack Glance keyguard/home widget.
- iOS SwiftUI app and WidgetKit extension created with `accessoryRectangular` Lock Screen widget, Home Screen sizes, offline timeline and supported wallpaper export.
- Isolated Docker deployment, conservative resource limits, manual protected deployment workflow and Caddy fragment created.
- Automated data, API and native source checks created.

## Verification

Run `npm test && npm run check:native`. Expected result is 5 passing Node tests and native source checks passing. Docker is not installed in this execution environment, so the image build remains a CI/deployment check.

## Outstanding

1. Run Android Gradle build and real-device acceptance on a host with Android SDK/Gradle.
2. Generate/build the iOS Xcode project on macOS and perform real-device acceptance on iOS 17+.
3. Configure the protected GitHub environment secrets for the existing Publisher VPS and run `.github/workflows/deploy.yml` after owner approval.
4. Verify public `https://quran.smarbiz.sbs/healthz` and support pages after deployment.
5. Prepare signed store artifacts and screenshots. Do not submit to stores until owner approval.

## Exact continuation

Start at the repository root, run `npm test && npm run check:native`, then continue with the first outstanding item. Do not repeat infrastructure provisioning. Preserve Publisher, TaskService, SadiQ and active Caddy routes.
