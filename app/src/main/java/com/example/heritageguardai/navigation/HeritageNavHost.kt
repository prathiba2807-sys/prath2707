package com.example.heritageguardai.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.heritageguardai.R
import com.example.heritageguardai.model.ConditionStatus
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.model.SampleData
import com.example.heritageguardai.ui.components.BottomTab
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageBottomNavBar
import com.example.heritageguardai.ui.screens.auth.ForgotPasswordScreen
import com.example.heritageguardai.ui.screens.auth.LoginScreen
import com.example.heritageguardai.ui.screens.auth.OnboardingSlideScreen
import com.example.heritageguardai.ui.screens.auth.RegisterScreen
import com.example.heritageguardai.ui.screens.auth.SplashScreen
import com.example.heritageguardai.ui.screens.environment.EnvironmentalDashboardScreen
import com.example.heritageguardai.ui.screens.environment.EnvironmentalDetailScreen
import com.example.heritageguardai.ui.screens.environment.FutureDamagePredictionScreen
import com.example.heritageguardai.ui.screens.environment.PredictiveAnalyticsDashboardScreen
import com.example.heritageguardai.ui.screens.profile.AboutScreen
import com.example.heritageguardai.ui.screens.profile.HelpSupportScreen
import com.example.heritageguardai.ui.screens.profile.NotificationsScreen
import com.example.heritageguardai.ui.screens.profile.ProfileScreen
import com.example.heritageguardai.ui.screens.profile.SettingsScreen
import com.example.heritageguardai.ui.screens.restoration.HistoricalReferencesScreen
import com.example.heritageguardai.ui.screens.restoration.MaintenancePlanningScreen
import com.example.heritageguardai.ui.screens.restoration.ReportsAndDownloadsScreen
import com.example.heritageguardai.ui.screens.restoration.RestorationProposalScreen
import com.example.heritageguardai.ui.screens.restoration.RestorationStudioScreen
import com.example.heritageguardai.ui.screens.scan.AiProcessingScreen
import com.example.heritageguardai.ui.screens.scan.CameraScanScreen
import com.example.heritageguardai.ui.screens.scan.CaptureGuideScreen
import com.example.heritageguardai.ui.screens.scan.CrackDetectionResultsScreen
import com.example.heritageguardai.ui.screens.scan.DamageAnalysisScreen
import com.example.heritageguardai.ui.screens.scan.ErosionDetectionResultsScreen
import com.example.heritageguardai.ui.screens.scan.ImageUploadScreen
import com.example.heritageguardai.ui.screens.scan.InspectionSavedScreen
import com.example.heritageguardai.ui.screens.scan.ReviewCapturesScreen
import com.example.heritageguardai.ui.screens.twin.DamageLocationVisualizationScreen
import com.example.heritageguardai.ui.screens.twin.DigitalTwinDashboardScreen
import com.example.heritageguardai.ui.screens.twin.Future3DVisualisationScreen
import com.example.heritageguardai.ui.screens.twin.HistoricalComparisonScreen
import com.example.heritageguardai.ui.screens.twin.InspectionTimelineScreen
import com.example.heritageguardai.ui.screens.twin.Interactive3DViewerScreen
import com.example.heritageguardai.ui.screens.twin.ModelGenerationScreen
import com.example.heritageguardai.ui.screens.workspace.EmptyLibraryScreen
import com.example.heritageguardai.ui.screens.workspace.HomeDashboardScreen
import com.example.heritageguardai.ui.screens.workspace.LibraryFiltersScreen
import com.example.heritageguardai.ui.screens.workspace.MonumentDetailsScreen
import com.example.heritageguardai.ui.screens.workspace.MonumentInformationScreen
import com.example.heritageguardai.ui.screens.workspace.RegisterSculptureScreen
import com.example.heritageguardai.ui.screens.workspace.SculptureLibraryScreen
import com.example.heritageguardai.ui.theme.HgAlertDot
import com.example.heritageguardai.ui.theme.HgBorder
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgInfoBg
import com.example.heritageguardai.ui.theme.HgInfoText
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgWarningBg
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeritageGuardApp(
    darkTheme: Boolean,
    onToggleDarkTheme: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRouteString = backStackEntry?.destination?.route ?: HeritageRoute.SPLASH.route
    val currentRoute = HeritageRoute.entries.find { it.route == currentRouteString } ?: HeritageRoute.SPLASH

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Shared in-memory UI preview state
    val monuments = remember { mutableStateListOf(*SampleData.monuments.toTypedArray()) }
    var selectedMonument by remember { mutableStateOf(SampleData.monuments.first()) }
    var filterMaterial by remember { mutableStateOf("All materials") }
    var filterCondition by remember { mutableStateOf<ConditionStatus?>(null) }

    val notifications = remember { mutableStateListOf(*SampleData.notifications.toTypedArray()) }
    val maintenanceTasks = remember { mutableStateListOf(*SampleData.maintenanceTasks.toTypedArray()) }
    var referenceCount by remember { mutableIntStateOf(0) }
    var selectedRestorationRegion by remember { mutableStateOf("Upper torso") }

    var userName by remember { mutableStateOf("Ananya Rao") }
    var userEmail by remember { mutableStateOf("ananya.rao@example.com") }

    var showDirectorySheet by remember { mutableStateOf(false) }

    fun navigate(target: HeritageRoute) {
        navController.navigate(target.route) { launchSingleTop = true }
    }

    fun showToast(message: String) {
        scope.launch {
            snackbarHostState.showSnackbar(message)
        }
    }

    val unreadAlerts = notifications.count { it.isUnread }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        bottomBar = {
            if (currentRoute.showBottomBar) {
                HeritageBottomNavBar(
                    selectedTab = currentRoute.selectedTab,
                    onTabSelected = { tab ->
                        val target =  when (tab) {
                            BottomTab.HOME -> HeritageRoute.HOME
                            BottomTab.LIBRARY -> HeritageRoute.GALLERY
                            BottomTab.SCAN -> HeritageRoute.CAMERA_SCAN
                            BottomTab.FORECAST -> HeritageRoute.DIGITAL_TWIN
                            BottomTab.PROFILE -> HeritageRoute.PROFILE
                        }
                        navController.navigate(target.route) {
                            popUpTo(HeritageRoute.HOME.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = HeritageRoute.SPLASH.route,
                enterTransition = { fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 14 } },
                exitTransition = { fadeOut(tween(180)) },
                popEnterTransition = { fadeIn(tween(200)) },
                popExitTransition = { fadeOut(tween(180)) + slideOutHorizontally(tween(200)) { it / 14 } }
            ) {
                // === ACCESS & ONBOARDING ===
                composable(HeritageRoute.SPLASH.route) {
                    SplashScreen(
                        onFinished = {
                            navController.navigate(HeritageRoute.ONBOARDING_SCAN.route) {
                                popUpTo(HeritageRoute.SPLASH.route) { inclusive = true }
                            }
                        }
                    )
                }
                composable(HeritageRoute.ONBOARDING_SCAN.route) {
                    OnboardingSlideScreen(
                        stepIndex = 0,
                        topTitle = "AI-powered scanning",
                        eyebrow = "GUIDED INTRODUCTION",
                        headline = "Scan what history left behind.",
                        description = "Capture a monument from multiple angles with guided, AI-assisted drift prevention.",
                        buttonLabel = "Continue",
                        icon = Icons.Rounded.CenterFocusStrong,
                        imageRes = R.drawable.img_sculpture_relief,
                        onBack = null,
                        onSkip = { navigate(HeritageRoute.LOGIN) },
                        onContinue = { navigate(HeritageRoute.ONBOARDING_DAMAGE) }
                    )
                }
                composable(HeritageRoute.ONBOARDING_DAMAGE.route) {
                    OnboardingSlideScreen(
                        stepIndex = 1,
                        topTitle = "Damage intelligence",
                        eyebrow = "GUIDED INTRODUCTION",
                        headline = "See change before it spreads.",
                        description = "Identify cracks and weathering today, then estimate the effect of future environmental exposure.",
                        buttonLabel = "Continue",
                        icon = Icons.Rounded.AutoFixHigh,
                        imageRes = R.drawable.img_sculpture_relief,
                        showCrackOverlay = true,
                        onBack = { navController.popBackStack() },
                        onSkip = { navigate(HeritageRoute.LOGIN) },
                        onContinue = { navigate(HeritageRoute.ONBOARDING_PRESERVE) }
                    )
                }
                composable(HeritageRoute.ONBOARDING_PRESERVE.route) {
                    OnboardingSlideScreen(
                        stepIndex = 2,
                        topTitle = "Digital preservation",
                        eyebrow = "GUIDED INTRODUCTION",
                        headline = "Preserve in three dimensions.",
                        description = "Explore a digital twin and review proposed reconstructions without altering the original.",
                        buttonLabel = "Get started",
                        icon = Icons.Rounded.ViewInAr,
                        imageRes = R.drawable.img_sculpture_isolated,
                        isolatedImage = true,
                        onBack = { navController.popBackStack() },
                        onSkip = { navigate(HeritageRoute.LOGIN) },
                        onContinue = { navigate(HeritageRoute.LOGIN) }
                    )
                }
                composable(HeritageRoute.LOGIN.route) {
                    LoginScreen(
                        onBack = { navController.popBackStack() },
                        onSignInSuccess = {
                            navController.navigate(HeritageRoute.HOME.route) {
                                popUpTo(HeritageRoute.SPLASH.route) { inclusive = true }
                            }
                        },
                        onCreateAccount = { navigate(HeritageRoute.REGISTER) },
                        onForgotPassword = { navigate(HeritageRoute.FORGOT_PASSWORD) }
                    )
                }
                composable(HeritageRoute.REGISTER.route) {
                    RegisterScreen(
                        onBack = { navController.popBackStack() },
                        onRegistered = {
                            showToast("Account preview created locally")
                            navController.navigate(HeritageRoute.HOME.route) {
                                popUpTo(HeritageRoute.SPLASH.route) { inclusive = true }
                            }
                        },
                        onSignInClick = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.FORGOT_PASSWORD.route) {
                    ForgotPasswordScreen(onBack = { navController.popBackStack() })
                }

                // === WORKSPACE & MONUMENTS ===
                composable(HeritageRoute.HOME.route) {
                    HomeDashboardScreen(
                        monuments = monuments,
                        inspections = SampleData.inspections,
                        unreadAlerts = unreadAlerts,
                        onOpenNotifications = { navigate(HeritageRoute.NOTIFICATIONS) },
                        onOpenProfile = { navigate(HeritageRoute.PROFILE) },
                        onOpenMonument = {
                            selectedMonument = it
                            navigate(HeritageRoute.MONUMENT_DETAILS)
                        },
                        onOpenGallery = { navigate(HeritageRoute.GALLERY) },
                        onOpenRegister = { navigate(HeritageRoute.REGISTER_MONUMENT) },
                        onOpenScan = { navigate(HeritageRoute.CAMERA_SCAN) },
                        onOpenTwin = { navigate(HeritageRoute.DIGITAL_TWIN) },
                        onOpenReports = { navigate(HeritageRoute.REPORTS_DOWNLOADS) },
                        onOpenEnvironment = { navigate(HeritageRoute.ENVIRONMENT_DASHBOARD) },
                        onOpenPredictive = { navigate(HeritageRoute.PREDICTIVE_ANALYTICS) },
                        onOpenMaintenance = { navigate(HeritageRoute.MAINTENANCE_PLANNING) },
                        onOpenTimeline = { navigate(HeritageRoute.INSPECTION_TIMELINE) }
                    )
                }
                composable(HeritageRoute.GALLERY.route) {
                    SculptureLibraryScreen(
                        monuments = monuments,
                        selectedMaterial = filterMaterial,
                        selectedCondition = filterCondition,
                        onBack = { navController.popBackStack() },
                        onOpenFilters = { navigate(HeritageRoute.LIBRARY_FILTERS) },
                        onOpenEmptyState = { navigate(HeritageRoute.EMPTY_LIBRARY) },
                        onOpenRegister = { navigate(HeritageRoute.REGISTER_MONUMENT) },
                        onOpenMonument = {
                            selectedMonument = it
                            navigate(HeritageRoute.MONUMENT_DETAILS)
                        }
                    )
                }
                composable(HeritageRoute.LIBRARY_FILTERS.route) {
                    LibraryFiltersScreen(
                        currentMaterial = filterMaterial,
                        currentCondition = filterCondition,
                        onApply = { mat, cond ->
                            filterMaterial = mat
                            filterCondition = cond
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.EMPTY_LIBRARY.route) {
                    EmptyLibraryScreen(
                        onBack = { navController.popBackStack() },
                        onRegister = { navigate(HeritageRoute.REGISTER_MONUMENT) },
                        onShowLibrary = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.REGISTER_MONUMENT.route) {
                    RegisterSculptureScreen(
                        onBack = { navController.popBackStack() },
                        onSave = { name, location, material, period, description ->
                            val newItem = Monument(
                                id = "m_${monuments.size + 1}",
                                name = name,
                                location = location,
                                state = location.substringAfterLast(",").trim(),
                                material = material,
                                period = period,
                                age = period,
                                condition = ConditionStatus.STABLE,
                                description = description,
                                architecturalStyle = "$material relief sculpture",
                                dimensions = "Sample dimensions pending scan",
                                conservationStatus = "Registered in local preview",
                                coordinates = "Sample coordinates",
                                lastInspection = "Today",
                                crackWidthMm = 0.0f,
                                erosionPercent = 0.0f,
                                humidityPercent = 58,
                                temperatureC = 28.0f,
                                rainfallMm = 45f,
                                aqiValue = 62,
                                heroImageRes = R.drawable.img_sculpture_relief,
                                isolatedImageRes = R.drawable.img_sculpture_isolated
                            )
                            monuments.add(0, newItem)
                            selectedMonument = newItem
                            showToast("Added \"$name\" to preview library")
                            navController.popBackStack()
                        }
                    )
                }
                composable(HeritageRoute.MONUMENT_DETAILS.route) {
                    MonumentDetailsScreen(
                        monument = selectedMonument,
                        latestInspection = SampleData.inspections.first(),
                        onBack = { navController.popBackStack() },
                        onStartScan = { navigate(HeritageRoute.CAMERA_SCAN) },
                        onOpen3DModel = { navigate(HeritageRoute.VIEWER_3D_SCULPTURE) },
                        onOpenDigitalTwin = { navigate(HeritageRoute.DIGITAL_TWIN) },
                        onOpenForecast = { navigate(HeritageRoute.FUTURE_PREDICTION) },
                        onOpenTimeline = { navigate(HeritageRoute.INSPECTION_TIMELINE) },
                        onOpenInfo = { navigate(HeritageRoute.MONUMENT_INFO) },
                        onOpenReports = { navigate(HeritageRoute.REPORTS_DOWNLOADS) }
                    )
                }
                composable(HeritageRoute.MONUMENT_INFO.route) {
                    MonumentInformationScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onOpen3DMonument = { navigate(HeritageRoute.VIEWER_3D_MONUMENT) },
                        onOpenEnvironment = { navigate(HeritageRoute.ENVIRONMENT_DASHBOARD) }
                    )
                }

                // === AI SCAN & DAMAGE DETECTION ===
                composable(HeritageRoute.CAMERA_SCAN.route) {
                    CameraScanScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onOpenGuide = { navigate(HeritageRoute.CAPTURE_GUIDE) },
                        onOpenUpload = { navigate(HeritageRoute.IMAGE_UPLOAD) },
                        onOpenReview = { navigate(HeritageRoute.REVIEW_CAPTURES) },
                        onStartAnalysis = { navigate(HeritageRoute.AI_PROCESSING) }
                    )
                }
                composable(HeritageRoute.CAPTURE_GUIDE.route) {
                    CaptureGuideScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onOpenScanner = { navigate(HeritageRoute.CAMERA_SCAN) }
                    )
                }
                composable(HeritageRoute.IMAGE_UPLOAD.route) {
                    ImageUploadScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onStartAnalysis = { navigate(HeritageRoute.AI_PROCESSING) }
                    )
                }
                composable(HeritageRoute.REVIEW_CAPTURES.route) {
                    ReviewCapturesScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onAddPhotos = { navigate(HeritageRoute.IMAGE_UPLOAD) },
                        onStartAnalysis = { navigate(HeritageRoute.AI_PROCESSING) }
                    )
                }
                composable(HeritageRoute.AI_PROCESSING.route) {
                    AiProcessingScreen(
                        monument = selectedMonument,
                        steps = SampleData.aiPipelineSteps,
                        onBack = { navController.popBackStack() },
                        onViewAnalysis = { navigate(HeritageRoute.DAMAGE_ANALYSIS) }
                    )
                }
                composable(HeritageRoute.DAMAGE_ANALYSIS.route) {
                    DamageAnalysisScreen(
                        monument = selectedMonument,
                        features = SampleData.detectedFeatures,
                        onBack = { navController.popBackStack() },
                        onOpenCrackResults = { navigate(HeritageRoute.CRACK_RESULTS) },
                        onOpenErosionResults = { navigate(HeritageRoute.EROSION_RESULTS) },
                        onOpenDamageMap = { navigate(HeritageRoute.DAMAGE_LOCATIONS) },
                        onSaveResults = { navigate(HeritageRoute.INSPECTION_SAVED) }
                    )
                }
                composable(HeritageRoute.CRACK_RESULTS.route) {
                    CrackDetectionResultsScreen(
                        monument = selectedMonument,
                        breakdown = SampleData.crackBreakdown,
                        onBack = { navController.popBackStack() },
                        onOpenDamageMap = { navigate(HeritageRoute.DAMAGE_LOCATIONS) },
                        onOpenForecast = { navigate(HeritageRoute.FUTURE_PREDICTION) }
                    )
                }
                composable(HeritageRoute.EROSION_RESULTS.route) {
                    ErosionDetectionResultsScreen(
                        monument = selectedMonument,
                        zones = SampleData.erosionZones,
                        onBack = { navController.popBackStack() },
                        onOpenEnvironment = { navigate(HeritageRoute.ENVIRONMENT_DASHBOARD) },
                        onOpenRestoration = { navigate(HeritageRoute.RESTORATION_STUDIO) }
                    )
                }
                composable(HeritageRoute.INSPECTION_SAVED.route) {
                    InspectionSavedScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onGenerate3D = { navigate(HeritageRoute.MODEL_GENERATION) },
                        onViewReport = { navigate(HeritageRoute.REPORTS_DOWNLOADS) },
                        onGoToTwin = { navigate(HeritageRoute.DIGITAL_TWIN) }
                    )
                }

                // === DIGITAL TWIN & 3D VIEWERS ===
                composable(HeritageRoute.MODEL_GENERATION.route) {
                    ModelGenerationScreen(
                        monument = selectedMonument,
                        steps = SampleData.photogrammetrySteps,
                        onBack = { navController.popBackStack() },
                        onOpenViewer = { navigate(HeritageRoute.VIEWER_3D_SCULPTURE) }
                    )
                }
                composable(HeritageRoute.VIEWER_3D_SCULPTURE.route) {
                    Interactive3DViewerScreen(
                        monument = selectedMonument,
                        title = "3D sculpture viewer",
                        eyebrow = "DIGITAL TWIN",
                        useArchitectureImage = false,
                        onBack = { navController.popBackStack() },
                        onOpenOtherViewer = { navigate(HeritageRoute.VIEWER_3D_MONUMENT) },
                        otherViewerLabel = "3D Monument",
                        onOpenDamageMap = { navigate(HeritageRoute.DAMAGE_LOCATIONS) },
                        onOpenFuture3D = { navigate(HeritageRoute.FUTURE_3D) },
                        onOpenGenerate = { navigate(HeritageRoute.MODEL_GENERATION) }
                    )
                }
                composable(HeritageRoute.VIEWER_3D_MONUMENT.route) {
                    Interactive3DViewerScreen(
                        monument = selectedMonument,
                        title = "3D monument viewer",
                        eyebrow = "ARCHITECTURAL TWIN",
                        useArchitectureImage = true,
                        onBack = { navController.popBackStack() },
                        onOpenOtherViewer = { navigate(HeritageRoute.VIEWER_3D_SCULPTURE) },
                        otherViewerLabel = "3D Sculpture",
                        onOpenDamageMap = { navigate(HeritageRoute.DAMAGE_LOCATIONS) },
                        onOpenFuture3D = { navigate(HeritageRoute.FUTURE_3D) },
                        onOpenGenerate = { navigate(HeritageRoute.MODEL_GENERATION) }
                    )
                }
                composable(HeritageRoute.DAMAGE_LOCATIONS.route) {
                    DamageLocationVisualizationScreen(
                        monument = selectedMonument,
                        features = SampleData.detectedFeatures,
                        onBack = { navController.popBackStack() },
                        onOpenCrackResults = { navigate(HeritageRoute.CRACK_RESULTS) },
                        onOpenErosionResults = { navigate(HeritageRoute.EROSION_RESULTS) }
                    )
                }
                composable(HeritageRoute.DIGITAL_TWIN.route) {
                    DigitalTwinDashboardScreen(
                        monument = selectedMonument,
                        onBack = { navController.popBackStack() },
                        onOpen3DViewer = { navigate(HeritageRoute.VIEWER_3D_SCULPTURE) },
                        onOpen3DMonument = { navigate(HeritageRoute.VIEWER_3D_MONUMENT) },
                        onOpenTimeline = { navigate(HeritageRoute.INSPECTION_TIMELINE) },
                        onOpenComparison = { navigate(HeritageRoute.HISTORICAL_COMPARISON) },
                        onOpenForecast = { navigate(HeritageRoute.FUTURE_PREDICTION) },
                        onOpenEnvironment = { navigate(HeritageRoute.ENVIRONMENT_DASHBOARD) },
                        onOpenRestoration = { navigate(HeritageRoute.RESTORATION_STUDIO) },
                        onOpenReports = { navigate(HeritageRoute.REPORTS_DOWNLOADS) },
                        onOpenDamageMap = { navigate(HeritageRoute.DAMAGE_LOCATIONS) },
                        onUpdateInspection = { navigate(HeritageRoute.CAMERA_SCAN) }
                    )
                }
                composable(HeritageRoute.INSPECTION_TIMELINE.route) {
                    InspectionTimelineScreen(
                        monument = selectedMonument,
                        series = SampleData.crackTimelineSeries,
                        inspections = SampleData.inspections,
                        onBack = { navController.popBackStack() },
                        onCompare = { navigate(HeritageRoute.HISTORICAL_COMPARISON) }
                    )
                }
                composable(HeritageRoute.HISTORICAL_COMPARISON.route) {
                    HistoricalComparisonScreen(
                        monument = selectedMonument,
                        series = SampleData.crackTimelineSeries,
                        onBack = { navController.popBackStack() },
                        onOpenForecast = { navigate(HeritageRoute.FUTURE_PREDICTION) }
                    )
                }

                // === ENVIRONMENT & PREDICTIVE ANALYTICS ===
                composable(HeritageRoute.ENVIRONMENT_DASHBOARD.route) {
                    EnvironmentalDashboardScreen(
                        monument = selectedMonument,
                        humiditySeries = SampleData.humiditySeries,
                        onBack = { navController.popBackStack() },
                        onOpenTemp = { navigate(HeritageRoute.TEMPERATURE_MONITOR) },
                        onOpenHumidity = { navigate(HeritageRoute.HUMIDITY_MONITOR) },
                        onOpenRainfall = { navigate(HeritageRoute.RAINFALL_MONITOR) },
                        onOpenPollution = { navigate(HeritageRoute.POLLUTION_MONITOR) },
                        onOpenPredictive = { navigate(HeritageRoute.PREDICTIVE_ANALYTICS) }
                    )
                }
                composable(HeritageRoute.TEMPERATURE_MONITOR.route) {
                    EnvironmentalDetailScreen(
                        eyebrow = "THERMAL EXPOSURE",
                        title = "Temperature monitoring",
                        subtitle = "${selectedMonument.location} · Surface thermal cycle",
                        currentValue = "${selectedMonument.temperatureC}°C",
                        unitLabel = "Peak diurnal range: 14.8°C (sample)",
                        status = ConditionStatus.WATCH,
                        icon = Icons.Rounded.Thermostat,
                        accentColor = HgGold,
                        trackColor = HgWarningBg,
                        series = SampleData.temperatureSeries,
                        useBarChart = false,
                        chartUnit = "°",
                        metrics = listOf("Peak May" to "39.2°C", "Low Jan" to "19.5°C"),
                        advisory = "Rapid afternoon cooling can amplify micro-stress along existing sandstone bedding planes.",
                        onBack = { navController.popBackStack() },
                        onOpenPredictive = { navigate(HeritageRoute.PREDICTIVE_ANALYTICS) }
                    )
                }
                composable(HeritageRoute.HUMIDITY_MONITOR.route) {
                    EnvironmentalDetailScreen(
                        eyebrow = "MOISTURE & CONDENSATION",
                        title = "Humidity monitoring",
                        subtitle = "${selectedMonument.location} · Relative humidity index",
                        currentValue = "${selectedMonument.humidityPercent}%",
                        unitLabel = "Threshold alert above 75% RH",
                        status = ConditionStatus.WATCH,
                        icon = Icons.Rounded.WaterDrop,
                        accentColor = HgInfoText,
                        trackColor = HgInfoBg,
                        series = SampleData.humiditySeries,
                        useBarChart = false,
                        chartUnit = "%",
                        metrics = listOf("Peak Jul" to "81% RH", "Low May" to "38% RH"),
                        advisory = "Sustained humidity above 70% encourages soluble salt migration and micro-lichen growth in recessed alcoves.",
                        onBack = { navController.popBackStack() },
                        onOpenPredictive = { navigate(HeritageRoute.PREDICTIVE_ANALYTICS) }
                    )
                }
                composable(HeritageRoute.RAINFALL_MONITOR.route) {
                    EnvironmentalDetailScreen(
                        eyebrow = "PRECIPITATION & RUNOFF",
                        title = "Rainfall monitoring",
                        subtitle = "${selectedMonument.location} · Monthly precipitation",
                        currentValue = "${selectedMonument.rainfallMm.toInt()} mm",
                        unitLabel = "Monsoon exposure risk: Moderate",
                        status = ConditionStatus.MODERATE,
                        icon = Icons.Rounded.Grain,
                        accentColor = HgInfoText,
                        trackColor = HgInfoBg,
                        series = SampleData.rainfallSeries,
                        useBarChart = true,
                        chartUnit = "",
                        metrics = listOf("Peak Jul" to "285 mm", "Annual est." to "980 mm"),
                        advisory = "Verify stone drip grooves and lower plinth drainage channels prior to peak July–September rainfall.",
                        onBack = { navController.popBackStack() },
                        onOpenPredictive = { navigate(HeritageRoute.PREDICTIVE_ANALYTICS) }
                    )
                }
                composable(HeritageRoute.POLLUTION_MONITOR.route) {
                    EnvironmentalDetailScreen(
                        eyebrow = "AIR QUALITY & DEPOSITION",
                        title = "Pollution monitoring",
                        subtitle = "${selectedMonument.location} · Particulate & acidic gas preview",
                        currentValue = "${selectedMonument.aqiValue}",
                        unitLabel = "AQI Index · Moderate particulate load",
                        status = ConditionStatus.WATCH,
                        icon = Icons.Rounded.Air,
                        accentColor = HgAlertDot,
                        trackColor = HgWarningBg,
                        series = SampleData.pollutionSeries,
                        useBarChart = true,
                        chartUnit = "",
                        metrics = listOf("PM2.5" to "42 µg/m³", "SO₂ / NO₂" to "11 / 28"),
                        advisory = "Winter particulate spikes correlate with darkened patina bands along windward carved reliefs.",
                        onBack = { navController.popBackStack() },
                        onOpenPredictive = { navigate(HeritageRoute.PREDICTIVE_ANALYTICS) }
                    )
                }
                composable(HeritageRoute.FUTURE_PREDICTION.route) {
                    FutureDamagePredictionScreen(
                        monument = selectedMonument,
                        scenarios = SampleData.forecastScenarios,
                        onBack = { navController.popBackStack() },
                        onOpenFuture3D = { navigate(HeritageRoute.FUTURE_3D) },
                        onOpenEnvironment = { navigate(HeritageRoute.ENVIRONMENT_DASHBOARD) }
                    )
                }
                composable(HeritageRoute.FUTURE_3D.route) {
                    Future3DVisualisationScreen(
                        monument = selectedMonument,
                        scenarios = SampleData.forecastScenarios,
                        onBack = { navController.popBackStack() },
                        onOpenRestoration = { navigate(HeritageRoute.RESTORATION_STUDIO) }
                    )
                }
                composable(HeritageRoute.PREDICTIVE_ANALYTICS.route) {
                    PredictiveAnalyticsDashboardScreen(
                        monuments = monuments,
                        scenarios = SampleData.forecastScenarios,
                        onBack = { navController.popBackStack() },
                        onOpenFuturePrediction = { navigate(HeritageRoute.FUTURE_PREDICTION) },
                        onOpenFuture3D = { navigate(HeritageRoute.FUTURE_3D) },
                        onOpenEnvironment = { navigate(HeritageRoute.ENVIRONMENT_DASHBOARD) }
                    )
                }

                // === RESTORATION, MAINTENANCE & REPORTS ===
                composable(HeritageRoute.RESTORATION_STUDIO.route) {
                    RestorationStudioScreen(
                        monument = selectedMonument,
                        referenceCount = referenceCount,
                        onBack = { navController.popBackStack() },
                        onOpenReferences = { navigate(HeritageRoute.HISTORICAL_REFERENCES) },
                        onPreviewProposal = { region ->
                            selectedRestorationRegion = region
                            navigate(HeritageRoute.RESTORATION_PROPOSAL)
                        },
                        onOpenMaintenance = { navigate(HeritageRoute.MAINTENANCE_PLANNING) }
                    )
                }
                composable(HeritageRoute.HISTORICAL_REFERENCES.route) {
                    HistoricalReferencesScreen(
                        referenceCount = referenceCount,
                        onAddReference = { referenceCount++ },
                        onDone = { navController.popBackStack() },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.RESTORATION_PROPOSAL.route) {
                    RestorationProposalScreen(
                        monument = selectedMonument,
                        region = selectedRestorationRegion,
                        referenceCount = referenceCount,
                        onBack = { navController.popBackStack() },
                        onSaveProposal = {
                            showToast("Proposed reconstruction saved to local preview")
                            navigate(HeritageRoute.REPORTS_DOWNLOADS)
                        },
                        onReviewReferences = { navigate(HeritageRoute.HISTORICAL_REFERENCES) }
                    )
                }
                composable(HeritageRoute.MAINTENANCE_PLANNING.route) {
                    MaintenancePlanningScreen(
                        tasks = maintenanceTasks,
                        onToggleTask = { id ->
                            val idx = maintenanceTasks.indexOfFirst { it.id == id }
                            if (idx >= 0) {
                                maintenanceTasks[idx] = maintenanceTasks[idx].copy(completed = !maintenanceTasks[idx].completed)
                            }
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.REPORTS_DOWNLOADS.route) {
                    ReportsAndDownloadsScreen(
                        monument = selectedMonument,
                        reports = SampleData.reports,
                        onBack = { navController.popBackStack() },
                        onExportPdf = { name -> showToast("Export preview ready: $name") }
                    )
                }

                // === PROFILE & SUPPORT ===
                composable(HeritageRoute.PROFILE.route) {
                    ProfileScreen(
                        userName = userName,
                        userEmail = userEmail,
                        unreadCount = unreadAlerts,
                        onBack = { navController.popBackStack() },
                        onOpenSettings = { navigate(HeritageRoute.SETTINGS) },
                        onOpenNotifications = { navigate(HeritageRoute.NOTIFICATIONS) },
                        onOpenReports = { navigate(HeritageRoute.REPORTS_DOWNLOADS) },
                        onOpenHelp = { navigate(HeritageRoute.HELP_SUPPORT) },
                        onOpenAbout = { navigate(HeritageRoute.ABOUT) },
                        onOpenScreenDirectory = { showDirectorySheet = true },
                        onLogout = {
                            navController.navigate(HeritageRoute.LOGIN.route) {
                                popUpTo(HeritageRoute.HOME.route) { inclusive = true }
                            }
                        }
                    )
                }
                composable(HeritageRoute.SETTINGS.route) {
                    SettingsScreen(
                        userName = userName,
                        userEmail = userEmail,
                        darkTheme = darkTheme,
                        onToggleDarkTheme = onToggleDarkTheme,
                        onSaveProfile = { newName, newEmail ->
                            userName = newName.ifBlank { userName }
                            userEmail = newEmail.ifBlank { userEmail }
                            showToast("Settings saved locally")
                            navController.popBackStack()
                        },
                        onResetPassword = { navigate(HeritageRoute.FORGOT_PASSWORD) },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.NOTIFICATIONS.route) {
                    NotificationsScreen(
                        notifications = notifications,
                        onMarkAllRead = {
                            for (i in notifications.indices) {
                                notifications[i] = notifications[i].copy(isUnread = false)
                            }
                            showToast("All notifications marked read")
                        },
                        onNotificationClick = { item ->
                            val idx = notifications.indexOfFirst { it.id == item.id }
                            if (idx >= 0) notifications[idx] = item.copy(isUnread = false)
                            when (item.category) {
                                "Damage" -> navigate(HeritageRoute.DAMAGE_ANALYSIS)
                                "Environment" -> navigate(HeritageRoute.ENVIRONMENT_DASHBOARD)
                                "Forecast" -> navigate(HeritageRoute.FUTURE_PREDICTION)
                                else -> navigate(HeritageRoute.DIGITAL_TWIN)
                            }
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(HeritageRoute.HELP_SUPPORT.route) {
                    HelpSupportScreen(faqs = SampleData.faqs, onBack = { navController.popBackStack() })
                }
                composable(HeritageRoute.ABOUT.route) {
                    AboutScreen(
                        onBack = { navController.popBackStack() },
                        onReplayOnboarding = {
                            navController.navigate(HeritageRoute.SPLASH.route) {
                                popUpTo(HeritageRoute.HOME.route) { inclusive = true }
                            }
                        }
                    )
                }
            }
        }
    }

    if (showDirectorySheet) {
        ModalBottomSheet(
            onDismissRequest = { showDirectorySheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.background
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                EyebrowLabel("ALL ${HeritageRoute.entries.size} SCREENS")
                Text(
                    "Screen directory",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                Text(
                    "Tap any route to jump directly across the HeritageGuard AI app.",
                    style = MaterialTheme.typography.bodySmall,
                    color = HgSlate
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(420.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    items(HeritageRoute.entries) { route ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showDirectorySheet = false
                                    navigate(route)
                                },
                            shape = RoundedCornerShape(10.dp),
                            color = if (route == currentRoute) HgGold.copy(alpha = 0.2f) else MaterialTheme.colorScheme.background
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = route.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (route == currentRoute) FontWeight.Bold else FontWeight.Normal
                                    )
                                )
                                Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = HgSlate)
                            }
                        }
                        HorizontalDivider(color = HgBorder.copy(alpha = 0.5f))
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
