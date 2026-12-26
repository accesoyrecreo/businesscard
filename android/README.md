# Android APK

Run **Actions → Build Android APK → Run workflow** to build a debug-signed APK. Download the `AccesoYRecreo-APK` artifact from the completed workflow run. To publish an updated download, copy that APK to the repository root as `AccesoYRecreo.apk` and commit it; the card's **Download Android APK** button points to that file.

The repository is private, so downloading the release requires GitHub access. To build locally with Android SDK and Java 17 installed, run:

```sh
gradle -p android assembleDebug
```

The APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`. This debug build is for direct installation, not Google Play distribution.
