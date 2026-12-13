# Still Launcher

A minimalist Android home screen with text shortcuts, app timers and a daily note.

## [⬇ Download Still.apk for Android](https://raw.githubusercontent.com/alkeribru22/still-launcher/main/downloads/Still.apk)

**Android 8.0+ · 9.3 MiB · Version 1.2 · Debug build for testing**

[Explore Still and its features](docs/README.md) · [Interactive landing page source](docs/index.html)

**New in 1.2** — Hold empty space on Home and tap **Customize**. Choose three bottom shortcuts, swap sides, hide swipe hints or the status bar, swipe favorites off Home and check for updates. Android backup is disabled in the app manifest.

### Install on your phone

Already using the 1.1 APK from this repository? Open the new APK and select **Update** to keep your settings.

1. Open this page in your Android browser and tap **Download Still.apk for Android** above.
2. Tap the download notification or open **Files → Downloads → Still.apk**.
3. If Android asks for permission, tap **Settings**, enable **Allow from this source** for the browser or file manager you used, then go back.
4. Tap **Install**. If you enabled that permission, turn it off again after installation.
5. Open **Settings → Apps → Default apps → Home app**, select **Still**, then press Home. To switch back, select your previous launcher in the same menu.

If the download doesn’t start, [open the APK on GitHub](downloads/Still.apk) and tap **Download raw file**.

<details>
<summary>Verify the APK (SHA-256)</summary>

`3d84d3a29e9ca7531b43f0af8157ffeec3d62b134290105feea1c2c66b745ef1`

</details>

## About the project

Still is a modified version of [Focus](https://github.com/MasterPushers/focus-launcher), copyright (C) 2026 Chaitany Patel and contributors. Distributed under GPL-3.0-or-later. See LICENSE and UPSTREAM.md. The upstream downloads and support links refer to Focus.

Changes on 12 December 2026 include a separate application ID and task affinities, new name, icon, About credit, home note enabled by default with a priority prompt, and a longer Gradle download timeout. Kotlin packages retain their original namespace.

## Build
Open this directory in Android Studio with JDK 21 and SDK Platform 36. Sync and run the app module. Alternatively use ./gradlew :app:testDebugUnitTest :app:assembleDebug (gradlew.bat on Windows). The test APK is app/build/outputs/apk/debug/app-debug.apk. Use your own signing key for publication and provide the corresponding source with distributions.

## First use
Open Still Settings. Choose Still in Android Settings → Apps → Default apps → Home app. Choose your previous launcher there to switch back.
Swipe left for apps. Hold an app to add it to your five favorites or set a timer. Tap the note to edit it. Hold empty home space for settings.
Usage access lets Still read app activity for reports and limits. Enable the optional Accessibility service only if you want enforcement inside apps or its system gestures. Calendar and notification access are optional for calendar and media features.

For a cloud build, push the extracted project (including .github) to your GitHub repository. Under Actions choose Build Still → Run workflow. Download Still-test from the completed run. Each fresh runner creates a different debug key, so later builds may require uninstalling the previous build and losing its local data.
