# GG Calculator

A clean, modern, all-in-one calculator for Android, built with **Kotlin** and
**Jetpack Compose (Material 3)**.

> Recreated in this workspace as a fully independent application with the
> package name `com.ggtech.calculator`, so it does not conflict with the
> original `com.yangdai.calc` package.

## Features

- Standard arithmetic: `+ - * / % ^`, parentheses, decimals
- Scientific functions: `sin`, `cos`, `tan`, `log`, `ln`, `sqrt`, constants `π` and `e`
- Unit converter (meters, kilometers, miles, feet, inches)
- Calculation history
- Dynamic color (Material You) on Android 12+
- Light and dark themes

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM (ViewModel + StateFlow) |
| Navigation | Bottom navigation bar |
| Build | Gradle Kotlin DSL + Version Catalog |

## Project Structure

```
app/src/main/java/com/ggtech/calculator/
├── GGApplication.kt
├── MainActivity.kt
├── core/
│   └── ExpressionEvaluator.kt      # recursive-descent parser & evaluator
└── ui/
    ├── GGCalculatorApp.kt          # scaffold + bottom nav
    ├── calculator/
    │   ├── CalculatorScreen.kt
    │   ├── CalculatorButton.kt
    │   └── CalculatorViewModel.kt
    ├── converter/
    │   └── ConverterScreen.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

## Build

```bash
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`.

## Continuous Integration

Every push to `main`/`master` triggers the **Build Debug APK** workflow
(`.github/workflows/build.yml`), which compiles a debug APK and uploads it as
the `gg-calculator-debug-apk` artifact.

## License

Based on the original open-source Multi-Calculator project (Apache License 2.0).
