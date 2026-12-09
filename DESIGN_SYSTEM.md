# Baro Design System

This repository (`~/Developer/Personal/BaroDesignSystem`, `https://github.com/carVaba/BaroDesignSystem`) is the single source of truth for UI on personal and new projects across **Web**, **iOS**, and **Android**.
It uses plain language for humans and exact values for AI assistants.

## Quick Start

| File | Purpose | Audience |
| --- | --- | --- |
| `preview.html` | Visual showcase with Light, Dark, and System theme toggle. Open directly in a browser. | Human |
| `DESIGN_SYSTEM.md` | Visual rules, token tables, component recipes, and platform adaptations. | Human + AI |
| `tokens.json` | Machine-readable colors, type scale, spacing, radii, shadows, and chart palette. | AI + Scripts |
| `platforms/web.css` | Drop-in CSS variables and base component classes for Web. | Web |
| `platforms/ios-swiftui.swift` | Drop-in SwiftUI tokens and starter views (`DSCard`, `DSBadge`, `DSProgressBar`). | iOS |
| `platforms/android-compose.kt` | Drop-in Jetpack Compose theme, Material 3 bridge, and starter composables. | Android |

### Start a New Project in 2 Minutes
- **Web**: Copy `platforms/web.css` into your static assets and link it in HTML.
- **iOS (SwiftUI)**: Copy `platforms/ios-swiftui.swift` into your UI module.
- **Android (Compose)**: Copy `platforms/android-compose.kt`, rename its package, and wrap your root UI in `DSTheme`.

---

## Core Visual Principles

1. **Soft canvas, crisp surface cards**: Put elevated `bg.surface` cards (`1px` border + subtle shadow) on top of a `bg.canvas` background.
2. **One primary accent, strict semantic colors**: Use blue (`accent`) for primary actions and links. Reserve green (`positive`), orange (`warning`), and red (`negative`) for meaning.
3. **System-native fonts + tabular numbers**: Use each platform's native font. Always apply tabular numerals to money, counts, percentages, dates, and table values.
4. **Touch-friendly first**: Keep tap targets at least `44px` (Web touch), `44pt` (iOS), or `48dp` (Android). Keep mobile web inputs at least `16px` so iOS Safari does not auto-zoom.
5. **Light, Dark, and System parity**: Support all three theme modes from day one. Never hardcode light-only hex values inside components.

---

## Color Tokens

| Token | Light | Dark | Use it for |
| --- | --- | --- | --- |
| `bg.canvas` | `#F2F2F7` | `#000000` | Main page or screen background behind cards |
| `bg.surface` | `#FFFFFF` | `#1C1C1E` | Cards, modals, sheets, table wrappers, surface buttons |
| `bg.subtle` | `#F2F2F7` | `#2C2C2E` | Grouped filter bars, modal inputs, row hover, progress tracks |
| `bg.tintInfo` | `#EEF4FF` | `#14253C` | Highlighted summary or reconciled callout cards |
| `border.default` | `#E5E5EA` | `#38383A` | 1px/1pt/1dp card borders, dividers, input outlines |
| `border.tintInfo` | `#C3DBFF` | `#27507F` | Border on `bg.tintInfo` cards |
| `text.primary` | `#1D1D1F` | `#F5F5F7` | Headings, values, primary body text |
| `text.muted` | `#6E6E73` | `#98989D` | Labels, hints, captions, secondary metadata, disabled text |
| `text.onSolid` | `#FFFFFF` | `#FFFFFF` | Text and icons on solid `accent`, `positive`, or `negative` fills |
| `accent` | `#007AFF` | `#0A84FF` | Primary CTA buttons, links, focus rings, info banner stripes |
| `positive` | `#34C759` | `#32D74B` | Page-level confirm/save, positive deltas, `<80%` budget bars, 0% tags |
| `warning` | `#FF9F0A` | `#FF9F0A` | Caution states, `80%–99%` budget bars |
| `negative` | `#FF3B30` | `#FF453A` | Errors, destructive actions, negative deltas, `>=100%` bars, required `*` |
| `overlay.scrim` | `rgba(0,0,0,0.40)` | `rgba(0,0,0,0.60)` | Modal and bottom sheet backdrop |

### Soft Tint Rule (Badges, Pills, Icon Containers)
Fill with **14% opacity** of the semantic color over transparent, paired with full-strength semantic text:
- Web: `color-mix(in srgb, var(--ds-accent) 14%, transparent)`
- SwiftUI: `DS.Color.accent.opacity(0.14)`
- Compose: `DSTheme.colors.accent.copy(alpha = 0.14f)`

### Data Visualization Palette (Ordered)
`#0071E3`, `#34C759`, `#FF9F0A`, `#FF453A`, `#AF52DE`, `#5AC8FA`, `#FFD60A`, `#FF375F`, `#64D2FF`, `#30D158`, `#BF5AF2`, `#8E8E93`
Use `#8E8E93` (dashed) for baseline or prior-period comparison series.

---

## Typography Scale

Use native fonts (`SF Pro` on Apple, `Roboto` on Android, system stack on Web). Sizes below map to `px` (Web), `pt` (iOS), and `sp` (Android).

| Role | Size | Weight | Tabular | Use it for |
| --- | --- | --- | --- | --- |
| `heroMetric` | `30` | `600` | Yes | Main spotlight KPI or leftover balance |
| `pageTitle` | `28` (`24` mobile) | `700` | No | Top screen title (`-0.02em` tracking) |
| `kpiMetric` | `22` | `600` | Yes | Standard KPI card numbers |
| `sectionTitle` | `16` | `600` | No | Modal titles, section headings (`15` in compact card headers) |
| `body` | `15` (`16` mobile inputs) | `400` | No | Standard text and form inputs |
| `control` | `14` | `500` | Optional | Buttons, table cells, toolbar controls |
| `label` | `13` | `500` | Optional | Form labels, card deltas, secondary rows |
| `caption` | `12` | `400` | Optional | Helper hints, timestamps |
| `tableHeader` | `12` | `500` | No | Uppercase table column headers (`+0.03em` tracking) |
| `badge` | `11` | `600` | Optional | Inline badges and micro status tags |

---

## Spacing, Corner Radius, and Elevation

### Spacing Scale (`px` / `pt` / `dp`)
| Token | Value | Use it for |
| --- | --- | --- |
| `space.1` | `4` | Tight inline gap |
| `space.2` | `8` | Compact control gap, toolbar inner padding |
| `space.3` | `12` | Gap between related form elements or rows |
| `space.4` | `16` | Standard grid gap, mobile horizontal screen margin |
| `cardPadding` | `18` | Inner card padding |
| `space.5` | `20` | Web page side padding, modal padding |
| `space.6` | `24` | Margin below major sections |
| `space.8` | `32` | Large section separation |
| `space.12` | `48` | Bottom page breathing room |

### Corner Radius (`px` / `pt` / `dp`)
| Token | Value | Use it for |
| --- | --- | --- |
| `radius.xs` | `6` | Inline tags, micro icon buttons |
| `radius.sm` | `8` | Inputs, selects, standard modal buttons, list rows |
| `radius.control` | `10` | Floating toasts, compact toolbar fields |
| `radius.md` | `12` | Grouped filter/toolbar bars |
| `radius.lg` | `16` | Primary cards, charts, tables, modals, sheets |
| `radius.pill` | `999` | Pill buttons, status pills, progress tracks |

### Elevation
- **Web cards**: `1px` `border.default` + `0 4px 14px rgba(0,0,0,0.05)` (Light) / `rgba(0,0,0,0.35)` (Dark).
- **Mobile cards**: `1pt` / `1dp` `border.default` hairline stroke (optional `1dp` elevation on Android) so dark mode stays crisp.
- **Floating (Toast / Sticky Bar)**: `0 4px 16px rgba(0,0,0,0.15)`.
- **Modal**: `0 20px 60px rgba(0,0,0,0.20)`.

---

## Core Component Recipes

1. **Cards**:
   - *Standard / KPI*: `bg.surface`, `1px` `border.default`, `16` radius, `18` padding.
   - *Status Card*: Standard card + `4` leading border (`positive`, `warning`, `negative`, or `accent`).
   - *Info Callout*: `bg.tintInfo`, `border.tintInfo`, `3` top `accent` border.
   - *Empty State*: `1.5` dashed `border.default`, `36x36` icon badge (`10` radius, `14%` accent tint), title + subtitle + primary pill CTA.
2. **Buttons** (4 variants, `0.97` active press scale, `150ms` ease):
   - *Primary*: Solid `accent` fill, white semibold text. Main dialog or screen action.
   - *Positive / Confirm*: Solid `positive` fill, white semibold text. Page-level batch save.
   - *Secondary / Pill*: `bg.surface` fill, `border.default` outline. Use pill shape (`999`) with `accent` text for `+ Add` toolbar actions.
   - *Danger Ghost*: Transparent fill, `45%` `negative` border, `negative` text, `10%` `negative` hover. Use for Remove/Delete.
3. **Inputs & Forms**:
   - Place `13` muted label above the field (`6` bottom gap).
   - Mark required fields with a `negative` `*` and optional fields with a muted `(optional)` tag.
   - Show validation messages in `13` `negative` text directly below the field or above modal actions.
4. **Badges & Progress Bars**:
   - Badges use the 14% soft tint rule (`radius.xs` for inline tags, `radius.pill` for status pills).
   - Progress tracks use `10` height, `radius.pill`, `bg.subtle` track, and threshold fills (`<80%` positive, `80–99%` warning, `>=100%` negative).
5. **Tables & Lists**:
   - Web: Wrap inside a `16`-radius card with a grouped `bg.subtle` filter bar and horizontal `.ds-table-scroll` on narrow viewports.
   - Mobile Apps: Render items as grouped list rows inside a `16`-radius card (left: title + muted subtitle; right: tabular amount + badge).
6. **Modals & Sheets**:
   - Web: Centered `380–420px` modal over `overlay.scrim`, capped at `calc(100dvh - 32px)`, safe-area padded. Cancel + Primary right-aligned; optional Danger Ghost left-aligned.
   - Mobile Apps: Use native bottom sheets for forms/edits and native alerts only for short confirmations.
7. **Navigation & Toolbars**:
   - Web: Single top header (title left, pill actions right) + optional `bg.subtle` context/filter bar.
   - Mobile Apps: Native Large Title navigation bar + bottom tab bar for 2–5 top-level sections.
8. **Feedback (Toast & Banner)**:
   - Floating bottom toast (`3s` auto-dismiss; `negative` border and text for errors).
   - Read-only or lock notice banner: `bg.surface`, `1px` border, `4` left `accent` bar.

---

## Web vs Mobile App Adaptation Matrix

| Pattern | Web | iOS (SwiftUI) | Android (Compose) |
| --- | --- | --- | --- |
| Theme mode | `data-theme` + `prefers-color-scheme` | `preferredColorScheme` / System | `isSystemInDarkTheme()` + `DSTheme` |
| Page container | Centered `1100px` max, `20px` side padding | `ScrollView` / `List`, `16–20pt` inset | `LazyColumn`, `16dp` horizontal padding |
| Min touch target | `44px` (`36px` fine-pointer toolbars) | `44pt` | `48dp` (`44dp` min) |
| Tabular numbers | `font-variant-numeric: tabular-nums` | `.monospacedDigit()` | `fontFeatureSettings = "tnum"` |
| Wide data table | Card + horizontal `.ds-table-scroll` | Grouped card rows + tap to sheet | Grouped card rows + tap to sheet |
| Form dialog | Centered `.ds-modal` | `.sheet(...)` | `ModalBottomSheet` |
| Safe areas | `env(safe-area-inset-*)` | Automatic SwiftUI Safe Area | `systemBarsPadding()` / `imePadding()` |
| Reduced motion | `@media (prefers-reduced-motion)` | `@Environment(\.accessibilityReduceMotion)` | Respect `AnimatorDurationScale` |

---

## How to Update This Design System

When you add or change a color, spacing value, or reusable component:
1. Update `tokens.json` and `DESIGN_SYSTEM.md` first.
2. Update `platforms/web.css`, `platforms/ios-swiftui.swift`, and `platforms/android-compose.kt` to match.
3. Open `preview.html` in a browser and verify both Light and Dark modes.
