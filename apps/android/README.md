# NūrScreen Android

This is a native Kotlin/Compose Android application. Open `apps/android` in Android Studio or use a Gradle host with Android SDK 35. The `preBuild` task copies the split offline Quran archive from `packages/quran-data/parts` into the app assets.

The app exposes a real **Als Sperrbildschirm setzen** action using `WallpaperManager.FLAG_LOCK`, a `home_screen|keyguard` Jetpack Glance widget, and a WorkManager refresh scheduled at Android's supported periodic-work floor. Exact refresh time is system-controlled.
