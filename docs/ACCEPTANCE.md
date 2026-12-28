# NūrScreen acceptance matrix

| Area | Evidence | Status |
|---|---|---|
| Reference analysis | `docs/PRODUCT_ANALYSIS.md` | Passed |
| Offline corpus | `test-quran-data.mjs` verifies 114 surahs and 6,236 unique verses | Passed |
| Web product | `test-web.mjs` verifies health, API and German pages | Passed |
| Android wallpaper | `WallpaperManager` with `FLAG_LOCK` in app and worker | Source complete, device test pending |
| Android widget | Glance widget and `home_screen|keyguard` provider | Source complete, device test pending |
| iOS Lock Screen | WidgetKit `accessoryRectangular` timeline | Source complete, Xcode device test pending |
| iOS wallpaper | Image export to Photos and manual instructions | Source complete, Xcode device test pending |
| Deployment isolation | Docker service on localhost:18080 with resource limits | Ready, production run pending |
| Store submission | No store submission made | Owner approval required |

## Device tests

Android requires a physical Android 12+ device or supported emulator with a keyguard. Verify explicit wallpaper setting, widget placement, periodic refresh and reboot rescheduling. iOS requires Xcode on macOS and iOS 17+. Verify Lock Screen placement, Airplane Mode offline behavior, timeline reload and wallpaper export.
