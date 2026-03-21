# template-cmp

Minimal template for **Multiplatform App** that:
- targets 🤖Android and 🍎iOS
- utilizes [Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/) for shared UI

## Structure

```shell
- app/
    - androidApp/ # Android native app (Kotlin)
    - iosApp/     # iOS native app (Swift)
    - shared/     # shared UI in Compose Multiplatform, and ViewController binding for iOS
```

## Fresh stack

(as of 21.03.2026)

- Gradle 9.4.1
- Kotlin 2.3.20
- ComposeMultiplatform 1.10.3
- Material3
- AGP 9.1.0

## License

[MIT](LICENSE)
