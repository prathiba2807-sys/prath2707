package com.example.heritageguardai.navigation

import com.example.heritageguardai.ui.components.BottomTab

enum class HeritageRoute(
    val route: String,
    val title: String,
    val showBottomBar: Boolean = false,
    val selectedTab: BottomTab = BottomTab.HOME
) {
    // Access & Onboarding (Figma 01–07)
    SPLASH("splash", "Splash screen", showBottomBar = false),
    ONBOARDING_SCAN("onboarding_scan", "AI-powered scanning", showBottomBar = false),
    ONBOARDING_DAMAGE("onboarding_damage", "Damage intelligence", showBottomBar = false),
    ONBOARDING_PRESERVE("onboarding_preserve", "Digital preservation", showBottomBar = false),
    LOGIN("login", "Sign in", showBottomBar = false),
    REGISTER("register", "Create an account", showBottomBar = false),
    FORGOT_PASSWORD("forgot_password", "Reset password", showBottomBar = false),

    // Workspace & Monuments (Figma 08–13 + Monument Info)
    HOME("home", "Home dashboard", showBottomBar = true, BottomTab.HOME),
    GALLERY("gallery", "Sculpture library", showBottomBar = true, BottomTab.LIBRARY),
    LIBRARY_FILTERS("library_filters", "Library filters", showBottomBar = true, BottomTab.LIBRARY),
    EMPTY_LIBRARY("empty_library", "Empty library", showBottomBar = true, BottomTab.LIBRARY),
    REGISTER_MONUMENT("register_monument", "Register sculpture", showBottomBar = true, BottomTab.LIBRARY),
    MONUMENT_DETAILS("monument_details", "Sculpture details", showBottomBar = true, BottomTab.LIBRARY),
    MONUMENT_INFO("monument_info", "Monument information", showBottomBar = true, BottomTab.LIBRARY),

    // AI Scan & Damage Detection (Figma 14–19 + Crack & Erosion Results)
    CAMERA_SCAN("camera_scan", "AI Heritage Vision", showBottomBar = true, BottomTab.SCAN),
    CAPTURE_GUIDE("capture_guide", "Capture guide", showBottomBar = true, BottomTab.SCAN),
    REVIEW_CAPTURES("review_captures", "Review captures", showBottomBar = true, BottomTab.SCAN),
    IMAGE_UPLOAD("image_upload", "Upload sculpture photo", showBottomBar = true, BottomTab.SCAN),
    AI_PROCESSING("ai_processing", "AI processing", showBottomBar = true, BottomTab.SCAN),
    DAMAGE_ANALYSIS("damage_analysis", "Damage analysis", showBottomBar = true, BottomTab.SCAN),
    CRACK_RESULTS("crack_results", "Crack detection results", showBottomBar = true, BottomTab.SCAN),
    EROSION_RESULTS("erosion_results", "Erosion detection results", showBottomBar = true, BottomTab.SCAN),
    INSPECTION_SAVED("inspection_saved", "Inspection saved", showBottomBar = true, BottomTab.SCAN),

    // Digital Twin & 3D Viewers (Figma 20–24 + 3D Monument + Damage Locations)
    MODEL_GENERATION("model_generation", "Generate 3D model", showBottomBar = true, BottomTab.FORECAST),
    VIEWER_3D_SCULPTURE("viewer_3d_sculpture", "3D sculpture viewer", showBottomBar = true, BottomTab.FORECAST),
    VIEWER_3D_MONUMENT("viewer_3d_monument", "3D monument viewer", showBottomBar = true, BottomTab.FORECAST),
    DAMAGE_LOCATIONS("damage_locations", "Damage location map", showBottomBar = true, BottomTab.FORECAST),
    DIGITAL_TWIN("digital_twin", "Digital twin dashboard", showBottomBar = true, BottomTab.FORECAST),
    INSPECTION_TIMELINE("inspection_timeline", "Inspection timeline", showBottomBar = true, BottomTab.FORECAST),
    HISTORICAL_COMPARISON("historical_comparison", "Historical comparison", showBottomBar = true, BottomTab.FORECAST),

    // Forecasts & Environment (Figma 25–27 + 4 dedicated monitors + Predictive Analytics)
    FUTURE_PREDICTION("future_prediction", "Future damage prediction", showBottomBar = true, BottomTab.FORECAST),
    FUTURE_3D("future_3d", "Future 3D visualisation", showBottomBar = true, BottomTab.FORECAST),
    ENVIRONMENT_DASHBOARD("environment_dashboard", "Environmental monitoring", showBottomBar = true, BottomTab.FORECAST),
    TEMPERATURE_MONITOR("temperature_monitor", "Temperature monitoring", showBottomBar = true, BottomTab.FORECAST),
    HUMIDITY_MONITOR("humidity_monitor", "Humidity monitoring", showBottomBar = true, BottomTab.FORECAST),
    RAINFALL_MONITOR("rainfall_monitor", "Rainfall monitoring", showBottomBar = true, BottomTab.FORECAST),
    POLLUTION_MONITOR("pollution_monitor", "Pollution monitoring", showBottomBar = true, BottomTab.FORECAST),
    PREDICTIVE_ANALYTICS("predictive_analytics", "Predictive analytics", showBottomBar = true, BottomTab.FORECAST),

    // Restoration, Maintenance & Reports (Figma 28–31 + Maintenance Planning)
    RESTORATION_STUDIO("restoration_studio", "AI restoration studio", showBottomBar = true, BottomTab.FORECAST),
    HISTORICAL_REFERENCES("historical_references", "Historical references", showBottomBar = true, BottomTab.FORECAST),
    RESTORATION_PROPOSAL("restoration_proposal", "Restoration proposal", showBottomBar = true, BottomTab.FORECAST),
    MAINTENANCE_PLANNING("maintenance_planning", "Maintenance planning", showBottomBar = true, BottomTab.FORECAST),
    REPORTS_DOWNLOADS("reports_downloads", "Reports & downloads", showBottomBar = true, BottomTab.PROFILE),

    // Profile & Support (Figma 32–36)
    PROFILE("profile", "Your profile", showBottomBar = true, BottomTab.PROFILE),
    SETTINGS("settings", "Account settings", showBottomBar = true, BottomTab.PROFILE),
    NOTIFICATIONS("notifications", "Notifications", showBottomBar = true, BottomTab.PROFILE),
    HELP_SUPPORT("help_support", "Help & support", showBottomBar = true, BottomTab.PROFILE),
    ABOUT("about", "About HeritageGuard AI", showBottomBar = true, BottomTab.PROFILE)
}
