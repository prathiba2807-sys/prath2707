package com.example.heritageguardai.model

import com.example.heritageguardai.R

/**
 * Clearly labelled illustrative sample dataset for HeritageGuard AI UI previews.
 * No live backend, database, or AI inference is connected.
 */
object SampleData {

    val monuments = listOf(
        Monument(
            id = "temple_guardian",
            name = "Temple Guardian",
            location = "Khajuraho, Madhya Pradesh",
            state = "Madhya Pradesh",
            material = "Sandstone",
            period = "Chandela Dynasty",
            age = "11th century (~1,000 yrs)",
            condition = ConditionStatus.MODERATE,
            description = "An intricately carved sandstone guardian set within a recessed temple niche. Surface shows mild weathering and hairline vertical cracks near the upper torso and lower plinth.",
            architecturalStyle = "Nagara / Chandela niche relief",
            dimensions = "1.82 m × 0.64 m × 0.42 m",
            conservationStatus = "ASI Protected — Active Monitoring",
            coordinates = "24.8318° N, 79.9199° E",
            lastInspection = "1 Mar 2026",
            crackWidthMm = 2.4f,
            erosionPercent = 18.6f,
            humidityPercent = 72,
            temperatureC = 29.4f,
            rainfallMm = 148f,
            aqiValue = 94,
            heroImageRes = R.drawable.img_sculpture_relief,
            isolatedImageRes = R.drawable.img_sculpture_isolated
        ),
        Monument(
            id = "stone_elephant",
            name = "Stone Elephant",
            location = "Hampi, Karnataka",
            state = "Karnataka",
            material = "Granite",
            period = "Vijayanagara Empire",
            age = "15th century (~540 yrs)",
            condition = ConditionStatus.STABLE,
            description = "A monolithic carved granite guardian elephant positioned along the ceremonial temple corridor. Structural integrity remains sound with minor lichen traces on shaded joints.",
            architecturalStyle = "Vijayanagara monolithic carving",
            dimensions = "2.15 m × 1.38 m × 2.40 m",
            conservationStatus = "UNESCO Buffer Zone — Routine Check",
            coordinates = "15.3350° N, 76.4600° E",
            lastInspection = "18 Feb 2026",
            crackWidthMm = 0.7f,
            erosionPercent = 6.2f,
            humidityPercent = 54,
            temperatureC = 32.1f,
            rainfallMm = 62f,
            aqiValue = 58,
            heroImageRes = R.drawable.img_monument_elephant,
            isolatedImageRes = R.drawable.img_monument_elephant
        ),
        Monument(
            id = "brihadeeswarar_tower",
            name = "Brihadeeswarar Shrine",
            location = "Thanjavur, Tamil Nadu",
            state = "Tamil Nadu",
            material = "Granite",
            period = "Chola Dynasty",
            age = "11th century (1010 CE)",
            condition = ConditionStatus.WATCH,
            description = "Granite vimana sanctuary facade subject to seasonal coastal humidity and monsoon runoff. Monitoring tracks micro-spalling and soot accumulation near lower cornices.",
            architecturalStyle = "Dravidian Great Living Chola",
            dimensions = "66.0 m spire height",
            conservationStatus = "UNESCO World Heritage Site",
            coordinates = "10.7828° N, 79.1318° E",
            lastInspection = "24 Feb 2026",
            crackWidthMm = 1.5f,
            erosionPercent = 12.1f,
            humidityPercent = 76,
            temperatureC = 31.2f,
            rainfallMm = 186f,
            aqiValue = 71,
            heroImageRes = R.drawable.img_thanjavur_temple,
            isolatedImageRes = R.drawable.img_thanjavur_temple
        )
    )

    val detectedFeatures = listOf(
        DamageFeature(
            id = "f_cracks",
            name = "Surface cracks",
            region = "Upper torso",
            metricValue = "2.4 mm",
            severity = ConditionStatus.MODERATE,
            confidencePercent = 91,
            description = "Vertical micro-fissure network propagating along bedding plane near carved shoulder necklace.",
            markerX = 0.48f,
            markerY = 0.36f
        ),
        DamageFeature(
            id = "f_erosion",
            name = "Surface erosion",
            region = "Lower plinth",
            metricValue = "18.6%",
            severity = ConditionStatus.MODERATE,
            confidencePercent = 88,
            description = "Granular loss across carved base moulding likely accelerated by capillary moisture and splashback.",
            markerX = 0.52f,
            markerY = 0.78f
        ),
        DamageFeature(
            id = "f_discoloration",
            name = "Discoloration",
            region = "Right alcove",
            metricValue = "11.4%",
            severity = ConditionStatus.WATCH,
            confidencePercent = 85,
            description = "Darkened patina band along recessed shadow zone consistent with dust and trace particulate settling.",
            markerX = 0.74f,
            markerY = 0.48f
        ),
        DamageFeature(
            id = "f_bio",
            name = "Biological growth",
            region = "Left cornice",
            metricValue = "4.2%",
            severity = ConditionStatus.STABLE,
            confidencePercent = 82,
            description = "Sparse micro-lichen colonies in low-light crevice. Non-invasive soft dry brushing suggested.",
            markerX = 0.25f,
            markerY = 0.28f
        )
    )

    val crackBreakdown = listOf(
        DataPoint("Torso", 2.4f),
        DataPoint("Crown", 1.1f),
        DataPoint("Left arm", 1.8f),
        DataPoint("Plinth", 0.9f),
        DataPoint("Niche L", 1.4f)
    )

    val erosionZones = listOf(
        DataPoint("Plinth", 18.6f),
        DataPoint("Base R", 14.2f),
        DataPoint("Waist", 9.4f),
        DataPoint("Shoulders", 6.8f),
        DataPoint("Halo", 4.1f)
    )

    val aiPipelineSteps = listOf(
        PipelineStep("Image preprocessing", "Color balancing & lens distortion check", PipelineStepStatus.COMPLETE),
        PipelineStep("CNN damage classification", "Detecting crack, erosion & bio patterns", PipelineStepStatus.COMPLETE),
        PipelineStep("Multi-region segmentation", "Mapping surface bounds in sample mesh", PipelineStepStatus.IN_PROGRESS),
        PipelineStep("Assemble inspection results", "Preparing preview summary cards", PipelineStepStatus.WAITING)
    )

    val photogrammetrySteps = listOf(
        PipelineStep("Photogrammetry alignment", "48 sample viewpoints registered", PipelineStepStatus.COMPLETE),
        PipelineStep("Point cloud generation", "Dense geometry preview prepared", PipelineStepStatus.COMPLETE),
        PipelineStep("3D mesh generation", "Optimizing surface triangles", PipelineStepStatus.IN_PROGRESS),
        PipelineStep("Texture processing", "Projecting sandstone albedo map", PipelineStepStatus.WAITING)
    )

    val inspections = listOf(
        InspectionEntry(
            id = "ins_4",
            title = "Surface assessment",
            date = "1 Mar 2026",
            summary = "2.4 mm crack width · Moderate review advised",
            crackWidthMm = 2.4f,
            observer = "Ananya Rao",
            status = ConditionStatus.MODERATE
        ),
        InspectionEntry(
            id = "ins_3",
            title = "Routine monitoring",
            date = "14 Jan 2026",
            summary = "2.1 mm crack width · Minor widening noted",
            crackWidthMm = 2.1f,
            observer = "Dr. Vikram Sen",
            status = ConditionStatus.WATCH
        ),
        InspectionEntry(
            id = "ins_2",
            title = "Condition survey",
            date = "12 Aug 2025",
            summary = "1.7 mm crack width · Post-monsoon check",
            crackWidthMm = 1.7f,
            observer = "Ananya Rao",
            status = ConditionStatus.WATCH
        ),
        InspectionEntry(
            id = "ins_1",
            title = "Baseline record",
            date = "1 Feb 2025",
            summary = "1.4 mm crack width · Initial digital capture",
            crackWidthMm = 1.4f,
            observer = "Heritage Survey Team",
            status = ConditionStatus.STABLE
        )
    )

    val crackTimelineSeries = listOf(
        DataPoint("Feb 25", 1.4f),
        DataPoint("May 25", 1.55f),
        DataPoint("Aug 25", 1.7f),
        DataPoint("Nov 25", 1.95f),
        DataPoint("Jan 26", 2.1f),
        DataPoint("Mar 26", 2.4f)
    )

    val forecastScenarios = listOf(
        ForecastScenario(
            year = 2025,
            projectedCrackMm = 1.7f,
            projectedErosionPercent = 14.2f,
            riskScore = 34,
            humidityImpact = "Low seasonal stress",
            recommendation = "Continue semi-annual photographic baseline checks."
        ),
        ForecastScenario(
            year = 2026,
            projectedCrackMm = 2.4f,
            projectedErosionPercent = 18.6f,
            riskScore = 56,
            humidityImpact = "Moderate monsoon moisture cycle",
            recommendation = "Inspect upper torso fissure and verify niche drainage channels."
        ),
        ForecastScenario(
            year = 2028,
            projectedCrackMm = 3.2f,
            projectedErosionPercent = 24.5f,
            riskScore = 71,
            humidityImpact = "Elevated damp-dry cycling risk",
            recommendation = "Schedule specialist lime-mortar consolidation assessment."
        ),
        ForecastScenario(
            year = 2030,
            projectedCrackMm = 4.1f,
            projectedErosionPercent = 31.8f,
            riskScore = 84,
            humidityImpact = "High cumulative weathering scenario",
            recommendation = "Consider protective canopy shelter and micro-climate sensors."
        )
    )

    val temperatureSeries = listOf(
        DataPoint("Jan", 19.5f),
        DataPoint("Mar", 29.4f),
        DataPoint("May", 39.2f),
        DataPoint("Jul", 31.0f),
        DataPoint("Sep", 29.8f),
        DataPoint("Nov", 23.4f)
    )

    val humiditySeries = listOf(
        DataPoint("Jan", 52f),
        DataPoint("Mar", 44f),
        DataPoint("May", 38f),
        DataPoint("Jul", 81f),
        DataPoint("Sep", 76f),
        DataPoint("Nov", 64f)
    )

    val rainfallSeries = listOf(
        DataPoint("Jan", 12f),
        DataPoint("Mar", 8f),
        DataPoint("May", 24f),
        DataPoint("Jul", 285f),
        DataPoint("Sep", 192f),
        DataPoint("Nov", 18f)
    )

    val pollutionSeries = listOf(
        DataPoint("Jan", 118f),
        DataPoint("Mar", 94f),
        DataPoint("May", 82f),
        DataPoint("Jul", 54f),
        DataPoint("Sep", 63f),
        DataPoint("Nov", 112f)
    )

    val maintenanceTasks = listOf(
        MaintenanceTask(
            id = "mt_1",
            title = "Upper torso crack gauge check",
            monumentName = "Temple Guardian",
            dueDate = "12 Apr 2026",
            priority = ConditionStatus.MODERATE,
            category = "Structural",
            assignee = "Dr. Vikram Sen",
            completed = false
        ),
        MaintenanceTask(
            id = "mt_2",
            title = "Clear monsoon runoff groove at plinth",
            monumentName = "Temple Guardian",
            dueDate = "28 May 2026",
            priority = ConditionStatus.MODERATE,
            category = "Drainage",
            assignee = "Site Team A",
            completed = false
        ),
        MaintenanceTask(
            id = "mt_3",
            title = "Gentle dry-brush lichen removal",
            monumentName = "Stone Elephant",
            dueDate = "04 Jun 2026",
            priority = ConditionStatus.STABLE,
            category = "Surface Care",
            assignee = "Conservation Unit",
            completed = true
        ),
        MaintenanceTask(
            id = "mt_4",
            title = "Re-calibrate humidity logger node #04",
            monumentName = "Brihadeeswarar Shrine",
            dueDate = "18 Jun 2026",
            priority = ConditionStatus.WATCH,
            category = "Sensors",
            assignee = "Ananya Rao",
            completed = false
        ),
        MaintenanceTask(
            id = "mt_5",
            title = "Photogrammetry rescan before monsoon",
            monumentName = "Brihadeeswarar Shrine",
            dueDate = "30 Jun 2026",
            priority = ConditionStatus.WATCH,
            category = "3D Capture",
            assignee = "Digital Twin Lab",
            completed = false
        )
    )

    val reports = listOf(
        ReportItem(
            id = "rep_1",
            title = "Surface Condition Assessment",
            monumentName = "Temple Guardian",
            date = "1 Mar 2026",
            format = "PDF",
            sizeMb = "3.8 MB",
            category = "Inspection"
        ),
        ReportItem(
            id = "rep_2",
            title = "Crack Growth Forecast (2025–2030)",
            monumentName = "Temple Guardian",
            date = "26 Feb 2026",
            format = "PDF",
            sizeMb = "2.1 MB",
            category = "Prediction"
        ),
        ReportItem(
            id = "rep_3",
            title = "Seasonal Micro-Climate Log",
            monumentName = "All Monuments",
            date = "15 Feb 2026",
            format = "CSV",
            sizeMb = "640 KB",
            category = "Environment"
        ),
        ReportItem(
            id = "rep_4",
            title = "Annual Baseline Survey Bundle",
            monumentName = "Stone Elephant",
            date = "18 Feb 2026",
            format = "PDF",
            sizeMb = "5.2 MB",
            category = "Digital Twin"
        )
    )

    val notifications = listOf(
        NotificationItem(
            id = "n_1",
            title = "Surface crack flagged",
            detail = "Temple Guardian · Upper torso · 2.4 mm sample reading",
            timeAgo = "2h ago",
            category = "Damage",
            isUnread = true,
            severity = ConditionStatus.MODERATE
        ),
        NotificationItem(
            id = "n_2",
            title = "Surface erosion detected",
            detail = "Temple Guardian · Lower plinth · 18.6% affected area",
            timeAgo = "5h ago",
            category = "Damage",
            isUnread = true,
            severity = ConditionStatus.MODERATE
        ),
        NotificationItem(
            id = "n_3",
            title = "Discoloration detected",
            detail = "Brihadeeswarar Shrine · East cornice patina shift",
            timeAgo = "1d ago",
            category = "Environment",
            isUnread = false,
            severity = ConditionStatus.WATCH
        ),
        NotificationItem(
            id = "n_4",
            title = "Forecast scenario ready",
            detail = "Explore projected crack growth through 2030",
            timeAgo = "2d ago",
            category = "Forecast",
            isUnread = false,
            severity = ConditionStatus.STABLE
        ),
        NotificationItem(
            id = "n_5",
            title = "Digital twin preview available",
            detail = "Temple Guardian · Sample 3D reference model",
            timeAgo = "4d ago",
            category = "3D Twin",
            isUnread = false,
            severity = ConditionStatus.STABLE
        )
    )

    val faqs = listOf(
        FaqItem(
            question = "How do I capture a sculpture?",
            answer = "Open the AI Scan tab and follow the multi-angle capture guide: take a clear front view, oblique 35–45° passes around both sides, close-ups of cracks or erosion, and avoid harsh noon glare."
        ),
        FaqItem(
            question = "Are predictions guaranteed?",
            answer = "No. All forecast charts and 2025–2030 scenarios in this prototype use clearly labelled illustrative sample data to demonstrate how predictive conservation workflows behave."
        ),
        FaqItem(
            question = "Does HeritageGuard restore the original?",
            answer = "No. The AI Restoration Studio creates non-destructive visual previews only. Every proposed reconstruction requires review by an accredited conservation specialist before any physical intervention."
        ),
        FaqItem(
            question = "Where are my changes saved?",
            answer = "This frontend prototype keeps sample changes in local session state for interactive preview purposes. No backend database or external cloud storage is connected."
        )
    )
}
