# Still for Android 8+

Still is a modified version of [Focus](https://github.com/MasterPushers/focus-launcher), copyright (C) 2026 Chaitany Patel and contributors. Distributed under GPL-3.0-or-later. See LICENSE and UPSTREAM.md. The upstream downloads and support links refer to Focus.

Changes on 12 December 2026 include a separate application ID and task affinities, new name, icon, About credit, home note enabled by default with a priority prompt, and a longer Gradle download timeout. Kotlin packages retain their original namespace.

## Build
Open this directory in Android Studio with JDK 21 and SDK Platform 36. Sync and run the app module. Alternatively use ./gradlew :app:testDebugUnitTest :app:assembleDebug (gradlew.bat on Windows). The test APK is app/build/outputs/apk/debug/app-debug.apk. Use your own signing key for publication and provide the corresponding source with distributions.

## First use
Open Still Settings. Choose Still in Android Settings → Apps → Default apps → Home app. Choose your previous launcher there to switch back.
Swipe left for apps. Hold an app to add it to your five favorites or set a timer. Tap the note to edit it. Hold empty home space for settings.
Usage access lets Still read app activity for reports and limits. Enable the optional Accessibility service only if you want enforcement inside apps or its system gestures. Calendar and notification access are optional for calendar and media features.

For a cloud build, push the extracted project (including .github) to your GitHub repository. Under Actions choose Build Still → Run workflow. Download Still-test from the completed run. Each fresh runner creates a different debug key, so later builds may require uninstalling the previous build and losing its local data.
