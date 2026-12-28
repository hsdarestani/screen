# NūrScreen

NūrScreen is a German-first native-capable Quran verse lock-screen application for iOS and Android. It uses original branding and supported operating-system surfaces.

- iOS: WidgetKit Lock Screen widget and supported wallpaper image export.
- Android: `WallpaperManager.FLAG_LOCK`, Jetpack Glance keyguard/home widget and WorkManager refresh.
- Web: German product, support, privacy and license pages plus a read-only verse API.

Run `npm test && npm run check:native` for local checks. See `IMPLEMENTATION_CHECKPOINT.md` for exact continuation instructions, `docs/PRODUCT_ANALYSIS.md` for platform decisions and `packages/quran-data/LICENSES.md` for content sources.

The existing Publisher VPS preparation is preserved. Deployment binds to `127.0.0.1:18080` with conservative limits. Do not replace active Caddy configuration or redeploy Publisher.

See `docs/DEPLOYMENT.md` for the protected environment secret names and exact deployment verification steps.
