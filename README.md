# template-cmp

[![Kotlin](https://img.shields.io/badge/Kotlin-v2.3.21-blueviolet?logo=kotlin)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-v1.10.3-4285F4?logo=jetpackcompose)](https://kotlinlang.org/compose-multiplatform/)

[![Platform](http://img.shields.io/badge/platform-Android-brightgreen.svg?logo=android&style=flat)](https://developer.android.com)
[![API](https://img.shields.io/badge/API-23%2B-blue.svg?style=flat)](https://apilevels.com)

[![Platform](http://img.shields.io/badge/platform-iOS-brightgreen.svg?logo=apple&style=flat)](https://developer.apple.com/ios/)
[![iOS](https://img.shields.io/badge/iOS-15.6%2B-blue.svg?style=flat)](https://developer.apple.com/ios/)

Minimal template for **Multiplatform App** that:
- targets 🤖Android and 🍎iOS
- utilizes [Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/) for shared UI


## Structure

```shell
- app/
    - androidApp/ # native Android app (Kotlin)
    - iosApp/     # native iOS app (Swift)
    - shared/     # shared UI in Compose Multiplatform (Kotlin, with ViewController bindings for iOS)
```


## Fresh stack

(as of 2026-May-25)

- Gradle 9.5.1
- Kotlin 2.3.21
- ComposeMultiplatform 1.10.3
- Material3
- AGP 9.2.1


## Running

### 🤖Android (from Android Studio)

**Android Studio**
- Pick `app.androidApp` run configuration
- Run

### 🍎iOS (from Android Studio or Xcode)

- Put your `TEAM_ID` into `app/iosApp/Configuration/Config.xcconfig`

**Android Studio**
- Pick `iosApp` run configuration
- Run

**Xcode**
- Open `app/iosApp/iosApp.xcodeproj` with Xcode
- Run


## License

[MIT](LICENSE)
