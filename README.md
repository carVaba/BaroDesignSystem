# Baro Design System

Cross-platform UI design system for **Web**, **iOS (SwiftUI)**, and **Android (Jetpack Compose)**.
Built to stay clear for humans and machine-readable for AI assistants.

## Contents

- [preview.html](preview.html): Interactive visual showcase with System, Light, and Dark modes. Open directly in a browser.
- [DESIGN_SYSTEM.md](DESIGN_SYSTEM.md): Visual principles, token tables, component recipes, and Web versus Mobile adaptations.
- [tokens.json](tokens.json): Canonical colors, typography, spacing, corner radii, elevation, sizing, and chart palette.
- [platforms/web.css](platforms/web.css): Drop-in CSS variables and base utility classes.
- [platforms/ios-swiftui.swift](platforms/ios-swiftui.swift): Drop-in SwiftUI `DS` tokens and starter views.
- [platforms/android-compose.kt](platforms/android-compose.kt): Drop-in Jetpack Compose `DSTheme` and starter composables.

## Quick Start

```sh
open preview.html
```

Copy the matching file from `platforms/` into a new Web, iOS, or Android project and follow [DESIGN_SYSTEM.md](DESIGN_SYSTEM.md).
