<!-- Generated from readme.yml by LukeNeedham/ci-workflows (docs/readme.md). Edit readme.yml, not this file. -->
<p align="center">
  <img src="app-icon.png" width="128" alt="Redactle icon">
</p>

# Redactle

The Redactle word-guessing game, as an Android app.

## Description

Redactle is a minimal Android app that wraps [redactle.net](https://redactle.net/), the daily game where you guess the words of a
redacted Wikipedia article, in a full-screen `WebView`, so it opens like an app. Cookies and storage are kept between launches, so
your game progress and stats survive.

## Screenshots

<img src="docs/screenshots/01-Home.png" width="240" alt="Home">

## Getting started as a user

1. Install the latest build from the [AppHub](https://www.lukeneedham.com/apphub) app, or download the APK from the [Releases](https://github.com/LukeNeedham/Redactle/releases) page.

Requires Android 6.0 (API 23) or newer.

## Getting started as a developer

Requirements: JDK 17 and the Android SDK (platform 36), for example through Android Studio.

```
git clone https://github.com/LukeNeedham/Redactle.git
cd Redactle
./gradlew assembleDebug    # the APK is in app/build/outputs/apk/debug/
./gradlew test             # unit tests
```

Every pull request is built by CI, which comments on it with a link to install the APK.

Like all my apps, it follows the shared architecture and conventions (single activity, Jetpack Compose, Navigation 3, MVVM with every page split into a `Page` and a `PageContent`, Koin): see [ci-workflows](https://github.com/LukeNeedham/ci-workflows/blob/main/docs/new-app.md).

- The page and the settings: `WebAppConfig.kt`.
- Icon: `res/drawable/ic_launcher_foreground.xml` on the `ic_launcher_background` colour in `res/values/colors.xml`.

## Wishlist

What is wanted next is in the [wishlist](https://github.com/LukeNeedham/Redactle/tree/main/wishlist), one Markdown file per idea.

## License

All rights reserved. See [LICENSE](LICENSE).
