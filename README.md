# S60 5th Edition Icon Pack

A nostalgic Android icon pack built with Jetpack Compose, created to revive the iconic look and feel of **Nokia's Symbian S60 5th Edition** era on modern Android launchers.

## About the Project

For many of us, Symbian S60 5th Edition brings back pure nostalgia—from the classic glossy gradients and tactile skeuomorphic shapes to the unmistakable Nokia home screen feel. This project is an effort to bring that retro charm back to everyday modern smartphones.

### Icon Craftsmanship

- **Native S60 Inspiration**: Core system and utility icons stay faithful to the original S60 5th Edition native icon style.
- **Custom & Vibe-Coded Icons**: Because modern apps did not exist in the Symbian era, many icons (Google suite, Microsoft apps, messaging, media, shopping, and banking/UPI apps) are not original native S60 icons—they are custom-created manually and vibe-coded as Android vector drawables to blend naturally with the S60 aesthetic.

## Features

- **100+ Vector Icons**: Crisp, scalable XML vector drawables (`ic_s60_*`) mapped in `appfilter.xml` and `drawable.xml`.
- **Dynamic Icon Browser**: Automatically discovers and lists every icon in the pack with search and `"Yet to come"` indicators for popular requested apps.
- **Changelog & Dashboard**: Quick overview of total icons, status, and release notes on the Home tab.
- **Launcher Support**: Works with popular launchers including Lawnchair, Nova Launcher, Action Launcher, Smart Launcher, Niagara, Apex, and ADW-compatible launchers.
- **In-App Icon Request**: Select installed apps on your device and send their app name, package name, and activity name directly via email (`epicx67.support@gmail.com`).
- **FOSS-Friendly**: Built with open-source AndroidX / Jetpack Compose libraries only, with no proprietary tracking or Google Play Services dependencies.

## Building from Source

```bash
./gradlew assembleDebug
```

For a release build:

```bash
./gradlew assembleRelease
```

During the build, a Gradle task automatically:
1. Scans `app/src/main/res/drawable/ic_s60_*.xml` to populate the **Icons** tab dynamically.
2. Keeps `app/src/main/res/xml/drawable.xml` and `app/src/main/assets/appfilter.xml` in sync.

## Credits & Acknowledgments

- **Nokia Corporation & Symbian**: Original Symbian S60 5th Edition design language and native system icon heritage.
- **Android Open Source Project (AOSP) & Jetpack Compose Team**: UI toolkit, Material 3, and AndroidX libraries.
- **Launcher Teams & Communities**: Lawnchair, Nova Launcher, Action Launcher, Smart Launcher, Niagara Launcher, Apex Launcher, and ADW Launcher for supporting open icon pack standards (`appfilter.xml` / `drawable.xml`).
- **Developer**: [epicX67](https://github.com/epicX67/s60v5ip)
- **Support / Icon Requests**: `epicx67.support@gmail.com`
