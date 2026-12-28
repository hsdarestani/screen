# Official platform API notes

The implementation follows the public APIs documented by Apple and Google. Links below were checked during product analysis on 2026-12-29.

## Apple

- [WidgetKit](https://developer.apple.com/documentation/widgetkit/) provides Lock Screen widgets and Home Screen widgets.
- [Timeline](https://developer.apple.com/documentation/widgetkit/timeline) lets a provider supply predictable entries. Apple may delay an entry and applies a refresh budget.
- [Keeping a widget up to date](https://developer.apple.com/documentation/widgetkit/keeping-a-widget-up-to-date) describes timeline reloads and the system budget.
- [Displaying live data with Live Activities](https://developer.apple.com/documentation/activitykit/displaying-live-data-with-live-activities) documents Lock Screen presentation and the eight-hour active limit plus up to four additional hours after ending.

NūrScreen uses a WidgetKit timeline for the persistent daily state. It does not use a Live Activity as a permanent verse surface and it does not claim that a third-party app can set the system wallpaper directly.

## Android

- [WallpaperManager](https://developer.android.com/reference/android/app/WallpaperManager) documents `setBitmap`, `setStream` and the `FLAG_LOCK` target.
- [App widgets overview](https://developer.android.com/develop/ui/views/appwidgets/overview) documents widget limitations and glanceable surfaces.
- [Create an app widget with Glance](https://developer.android.com/develop/ui/compose/glance/create-app-widget) documents `widgetCategory` values including `home_screen` and `keyguard`.
- [Task scheduling with WorkManager](https://developer.android.com/develop/background-work/background-tasks/persistent) recommends WorkManager for persistent, battery-aware work that can survive app restarts and reboots.

NūrScreen uses an explicit Android wallpaper action plus WorkManager refreshes. The system and device vendor remain in control of background timing.
