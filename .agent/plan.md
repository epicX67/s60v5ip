# Project Plan

Build an Android Icon Pack app named "Series 60 5th Edition Icon Pack" designed with modern Material Expressive (Material 3 Expressive UI). The app functions as a standard Android Icon Pack compatible with custom launchers (Nova, Lawnchair, Niagara, Smart, Action, etc.). It should feature standard navigation tabs: Icons Gallery, Apply to Launchers, Icon Request, and About screen. It should include XML mapping resource structures (appfilter.xml, theme_resources.xml, drawable.xml, iconpack.xml) with placeholders for app package names and Nokia S60 5th Edition icon assets.

## Project Brief

# Project Brief: Series 60 5th Edition Icon Pack

## Executive Summary
The **Series 60 5th Edition Icon Pack** brings nostalgic Nokia S60 5th Edition icon aesthetics to modern Android devices using modern Material 3 Expressive UI styling. The app functions as a standard launcher-compatible icon pack with an intuitive multi-tab interface for browsing, applying, and requesting icons.

## Features
- **Expressive Navigation & Dashboard**: Navigation bar supporting key sections (Home/Dashboard, Icons Preview, Apply to Launchers, Icon Request, and About) styled with Material 3 Expressive bottom navigation and tabs.
- **Icon Preview & Search Gallery**: Categorized grid preview allowing users to search and view all available Nokia S60 5th Edition icon assets.
- **One-Tap Launcher Application**: Integration enabling users to directly apply the icon pack to supported third-party launchers (Nova, Lawnchair, Niagara, Smart, Action, etc.).
- **Icon Request Tool**: In-app utility that inspects installed applications to let users select un-themed apps and send structured icon requests.
- **Standard Launcher XML Resource Mappings**: Full set of standard launcher XML mapping files (`appfilter.xml`, `theme_resources.xml`, `drawable.xml`, `iconpack.xml`) mapping Android package names and components to icon drawables.

## High-Level Technical Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3 Expressive UI
- **Navigation & Adaptive Strategy**: Jetpack Navigation 3 (state-driven navigation) and Compose Material Adaptive library (`androidx.compose.material3.adaptive`) for responsive layout handling
- **Concurrency & Architecture**: Kotlin Coroutines, `StateFlow`, and Android Architecture Components (`ViewModel`)
- **Launcher Integration**: XML Resource Mapping (`appfilter.xml`, `theme_resources.xml`, `drawable.xml`, `iconpack.xml`) and Launcher Intent Handling

## Implementation Steps

### Task_1_SetupNav: Set up Material 3 Expressive theme, Jetpack Navigation, and main screen placeholders (Home, Icons, Apply, Request, About) with Bottom Navigation.
- **Status:** COMPLETED
- **Updates:** Coder agent completed SetupNav. M3 theme, Jetpack Nav 3, 5 screens (Home, Icons, Apply, Request, About), and bottom nav implemented. Build is successful.
- **Acceptance Criteria:**
  - Material 3 theme applied
  - Bottom navigation routes between 5 placeholders
  - Build is successful

### Task_2_LauncherXMLs: Create standard launcher XML files (appfilter.xml, theme_resources.xml, drawable.xml) and configure AndroidManifest.xml to declare the app as an icon pack.
- **Status:** COMPLETED
- **Updates:** Coder agent completed Task_2_LauncherXMLs. Created appfilter, drawable, theme_resources xmls. Added dummy icons. Configured AndroidManifest intent filters. Build is successful.
- **Acceptance Criteria:**
  - appfilter.xml, theme_resources.xml, and drawable.xml created
  - AndroidManifest intent filters added for standard launchers
  - Dummy icon assets created

### Task_3_BasicScreens: Implement Home dashboard, About screen, and Apply screen with intents to apply the icon pack to popular standard launchers (Nova, Lawnchair, etc.).
- **Status:** COMPLETED
- **Updates:** Coder agent completed Task_3_BasicScreens. Home dashboard, About screen, and Apply screen with launcher intents implemented using M3 expressive guidelines. Build is successful.
- **Acceptance Criteria:**
  - Home screen UI implemented
  - About screen UI implemented
  - Apply screen lists launchers and triggers application intents

### Task_4_IconsAndRequests: Implement the Icons Preview screen with a grid and search, and the Icon Request screen to list un-themed installed apps.
- **Status:** COMPLETED
- **Updates:** Coder agent added the missing Send Request FAB to the RequestScreen. Checked edge-to-edge padding and empty states. Fix completed.
- **Acceptance Criteria:**
  - Icons screen displays grid of icons and supports search
  - Request screen fetches and displays installed user apps
  - Request button triggers email/intent with app data

### Task_5_RunAndVerify: Run and Verify application stability, launcher discovery, confirm alignment with user requirements, and report critical UI issues.
- **Status:** COMPLETED
- **Updates:** Critic agent verified the fix. FAB is visible, functional, and layout is correct. App is stable across all screens. All tests passed.
- **Acceptance Criteria:**
  - make sure all existing tests pass
  - build pass
  - app does not crash
  - Icon pack is recognized by standard launchers
- **Duration:** N/A

