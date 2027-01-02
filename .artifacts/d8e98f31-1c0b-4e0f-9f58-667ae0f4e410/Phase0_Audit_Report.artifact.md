# Phase 0: Audit Report - Heritage Guard AI

## 1. Tech Stack, Architecture & Dependencies
- **Architecture**: Jetpack Compose UI with MVVM StateFlow architecture and Room local persistence.
- **SDK Versions**: `minSdk` 24, `compileSdk` 37, `targetSdk` 37.
- **Language & Toolchain**: Kotlin 2.4.21, Android Gradle Plugin 9.5.3, Compose BOM 2026.02.01.
- **Key Dependencies**:
  - `androidx.compose` (Material 3, UI, Animation, Foundation)
  - `androidx.navigation:navigation-compose` (2.10.2)
  - `dev.chrisbanes.haze:haze` (1.2.0 for glass blur effects)
  - `androidx.room:room-runtime` / `room-ktx` (2.6.1)

## 2. Navigation Routes & Reusable Components
- **Routes (`HeritageRoute`)**: 40+ defined routes covering Splash, Onboarding, Auth, Workspace, Scanner/AI Vision, Digital Twin, Environment, Restoration, Reports, and Profile/Support.
- **Components**: `GlassCard`, `GlassTopBar`, `GlassBottomBar`, `GlassButton`, `GlassBottomSheet`, `HeritageBottomNavBar`, `HeritageLineChart`, `shimmerLoading()`, and custom KPI/status tiles.

## 3. Status Assessment
- **What Works**: Navigation host routing, Bottom bar with glass styling & pulse scan button, rich sample dataset (`SampleData.kt`), dashboard KPI displays, camera capture/upload flows, and chart visualisations.
- **Placeholders**: AI inference results and 3D model rendering are simulated frontend representations backed by structured sample data.
- **Gaps / Areas for Upgrade**: Uniform application of the exact emerald/midnight/gold design tokens across all components, explicit "Demonstration data" badges on all forecasts/readings, skeleton loaders, and interactive 3D model hotspots.

## 4. Screen Status Matrix
| Screen Category | Existing Status | Notes |
| :--- | :--- | :--- |
| Splash & Onboarding | Complete | Fully functional |
| Dashboard & Monuments | Complete | Needs design system token alignment |
| Inspection & Prediction | Complete | Needs explicit "Demonstration data" labels |
| 3D Monument Laboratory | Partial | Interactive 3D viewer needs refinement |
| Environment & Restoration | Complete | Dashboards and planners operational |
| Profile, Settings & Support | Complete | Profile, notifications, help screens active |

## 5. File-by-File Plan & Risks
- **Phase 1 (Design System)**: Standardize color tokens (`#0B1426`, `#10A878`, `#C9A24A`, `#121417`, `#F6F1E4`, `#35D6E8`), severity badges, and skeleton loaders in `Color.kt`, `Theme.kt`, and `CommonComponents.kt`.
- **Phase 2 (Navigation)**: Ensure seamless bottom bar tab transitions, back stack retention, and edge-to-edge window insets.
- **Phase 3-7 (Screens & Polish)**: Enhance dashboard, inspection, 3D lab, environment, and settings screens with consistent card layouts and "Demonstration data" labels.
- **Risks**: Ensuring smooth memory management when handling blur and graphics rendering on older devices (mitigated by translucent fallbacks).
