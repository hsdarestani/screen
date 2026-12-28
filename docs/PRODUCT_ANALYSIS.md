# NūrScreen product analysis

## Reference video

The supplied 22.95-second vertical video introduces a German-first “Einfacher Koran” concept. The product demonstration begins around 12 seconds and shows a large time, German date, brand icon/name, one German verse, a Surah/Ayah reference and a full-screen background that changes between days. NūrScreen keeps that glanceable behavior with an original name, mark, palette, typography and assets.

## Platform decisions

### iOS

NūrScreen uses a WidgetKit `accessoryRectangular` Lock Screen widget plus Home Screen sizes. The widget supplies an offline timeline at predictable points and accepts that WidgetKit may delay refreshes. Live Activities are not the primary surface because Apple limits an activity to eight active hours, with at most four additional hours on the Lock Screen. Apple does not provide a public API for third-party apps to set the system wallpaper, so the app saves a composed wallpaper image to Photos and guides the user through the supported manual selection.

### Android

NūrScreen uses `WallpaperManager.setBitmap(..., FLAG_LOCK)` after an explicit user action and from a local WorkManager refresh. A Jetpack Glance App Widget is declared for `home_screen|keyguard`. Periodic work is battery-aware and may be delayed by Android or a device vendor, so the product never promises an exact update minute.

## Content

The complete 114-surah, 6,236-ayah archive is bundled for offline use. Arabic is Tanzil's Uthmani Quran text, reproduced verbatim with the Tanzil attribution and no-modification requirement. German is the Bubenheim/Elyas translation of the meanings, reproduced verbatim through QuranEnc / AlQuran Cloud and identified as a translation of the meanings. See `packages/quran-data/LICENSES.md`.
