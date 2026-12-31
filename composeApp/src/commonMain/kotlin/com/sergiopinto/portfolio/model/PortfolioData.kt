package com.sergiopinto.portfolio.model
import com.sergiopinto.portfolio.resources.Res
import com.sergiopinto.portfolio.resources.*
import org.jetbrains.compose.resources.DrawableResource


data class ProjectItem(
    val id: String,
    val title: String,
    val locationAndPeriod: String,
    val roleBadge: String,
    val summary: String,
    val challenge: String,
    val contributions: List<String>,
    val tags: List<String>,
    val screenshots: List<DrawableResource> = emptyList(),
    val isFeatured: Boolean = false
)

data class TechnicalChallengeProject(
    val id: String,
    val title: String,
    val badge: String,
    val summary: String,
    val technicalHighlights: List<String>,
    val tags: List<String>,
    val repoUrl: String,
    val localVideoPath: String? = null,
    val videoThumbnail: DrawableResource? = null,
    val screenshots: List<DrawableResource> = emptyList()
)

data class SkillCategory(
    val name: String,
    val skills: List<String>
)

data class ContactRow(
    val label: String,
    val value: String,
    val uri: String? = null
)

data class EducationInfo(
    val degree: String,
    val institution: String,
    val locationAndPeriod: String,
    val websiteLabel: String,
    val websiteUri: String
)

object PortfolioContent {
    const val FULL_NAME = "Sergio Alonso Pinto Calderon"
    const val HEADER_NAME = "SERGIO ALONSO PINTO CALDERON"
    const val ROLE_SUBTITLE = "Senior Android Developer & Mobile Tech Lead"
    const val EXPERIENCE_BADGE = "7+ Years Experience · Mobile Engineering"
    const val BIO =
        "Designing, building, and leading native Android applications across LATAM and Europe. " +
            "Specialized in Clean Architecture, Jetpack Compose, and offline-first hardware integrations."

    const val NDA_TITLE = "Proprietary Commercial Projects · NDA Compliant Overview"
    const val NDA_SUBTITLE = "Source code restricted; architecture & technical impact detailed below."

    val projects = listOf(
        ProjectItem(
            id = "mw-trade-kory",
            title = "MW Trade S.A.C. (KORY Platform)",
            locationAndPeriod = "Peru – South Korea (Hybrid) · Apr 2026 – Present",
            roleBadge = "Software Architecture Lead",
            summary = "Leading the technical architecture of KORY (koryperu.com), a cross-border Korea–Peru e-commerce platform, integrating Shopify, Claude AI automation, and distributed engineering teams.",
            challenge = "Scaling a cross-border e-commerce operation (local and direct-from-Korea D2C/T2C) while coordinating multidisciplinary teams across Peru and South Korea and automating operational workflows.",
            contributions = listOf(
                "Led the software architecture and evolution of the KORY e-commerce platform on Shopify, including custom checkout validations (DNI integration), kit bundling logic, and mobile UX optimizations.",
                "Integrated Claude AI and AI-assisted workflows into engineering and internal operations, driving automated reporting, order/data export tooling, and process automation.",
                "Directed cross-border agile sprints, technical roadmaps, and end-to-end purchase flow testing across engineering, marketing, and logistics teams in Peru and South Korea."
            ),
            tags = listOf(
                "Software Architecture",
                "Shopify",
                "Claude AI",
                "AI Automation",
                "E-Commerce",
                "Cross-Border Leadership"
            ),
            screenshots = listOf(Res.drawable.mw_1, Res.drawable.mw_3, Res.drawable.mw_4),
            isFeatured = true
        ),
        ProjectItem(
            id = "grupo-salinas",
            title = "Grupo Salinas (Banco Azteca)",
            locationAndPeriod = "Mexico / Remote · Mar 2024 – Mar 2026",
            roleBadge = "Android Developer · Whiz / Ten Pearls",
            summary = "Implemented mission-critical banking operations and user management features for Banco Azteca using Jetpack Compose and modern Android UI tooling.",
            challenge = "Delivering high-reliability banking operations and user management flows within a large-scale financial ecosystem with strict security and UI responsiveness standards.",
            contributions = listOf(
                "Built and scaled core banking and user management screens with Jetpack Compose.",
                "Collaborated across enterprise Android engineering squads to translate complex financial rules into maintainable modules.",
                "Applied Clean Architecture, rigorous code validation, and modern AI-assisted engineering workflows."
            ),
            tags = listOf("Jetpack Compose", "Kotlin", "Clean Architecture", "MVVM", "Coroutines"),
            isFeatured = true,
            screenshots = listOf(Res.drawable.azteca_1,Res.drawable.azteca_2, Res.drawable.azteca_3)
        ),
        ProjectItem(
            id = "switch-case",
            title = "Switch Case Technologies S.A.C",
            locationAndPeriod = "Arequipa, Peru · Oct 2023 – Mar 2024",
            roleBadge = "Mobile Technical Lead",
            summary = "Managed and directed projects in the mobile development area, leading the Android team and establishing modern mobile best practices.",
            challenge = "Aligning technical requirements with delivery timelines while raising architecture and code quality standards across the Android engineering team.",
            contributions = listOf(
                "Directed mobile application development alongside the Android engineering team.",
                "Applied requirements management from discovery through release.",
                "Implemented innovative mobile solutions and standardized clean development practices."
            ),
            tags = listOf("Kotlin", "Mobile Tech Lead", "Clean Architecture", "Requirements Management", "Agile", "Team Leadership", "Koin"),
            screenshots = listOf(Res.drawable.sc_1,Res.drawable.sc_2, Res.drawable.sc_3)

        ),
        ProjectItem(
            id = "ntt-data",
            title = "NTT DATA (Centers Team)",
            locationAndPeriod = "Spain / Remote · Feb 2022 – Oct 2023",
            roleBadge = "Centers Senior Developer",
            summary = "Developed multi-client enterprise mobile solutions across European Telecom operators, a Chilean banking app, and a Peruvian medical clinic appointment platform.",
            challenge = "Operating across multiple international clients, regulated industries, and diverse codebases under fast-paced agile delivery cycles.",
            contributions = listOf(
                "Implemented mobile requirements for European mobile network and telecommunications operators.",
                "Maintained and delivered new features for a regulated Chilean banking application.",
                "Built and maintained appointment and reservation management flows for a medical clinic app in Peru."
            ),
            tags = listOf("Kotlin", "Java", "MVVM", "Dagger", "Retrofit", "Scrum", "Firebase", "Jenkins", "Clean Architecture"),
            screenshots = listOf(Res.drawable.ntt_1,Res.drawable.ntt_2, Res.drawable.ntt_3)
        ),
        ProjectItem(
            id = "web-control",
            title = "Web Control Systems S.A.C",
            locationAndPeriod = "Chile · Dec 2019 – Feb 2022",
            roleBadge = "Mobile Development Area Lead",
            summary = "Led mobile engineering for major mining clients with offline-first persistence (Room/SQLite) and NFC, Bluetooth, and infrared hardware access validation.",
            challenge = "Major mining operations required rugged field apps that work reliably in remote sites with intermittent or zero connectivity while integrating physical access-control hardware.",
            contributions = listOf(
                "Headed the Mobile Development Area, coordinating client requirements and allocating tasks by team capacity.",
                "Engineered online/offline personnel management and equipment distribution backed by Room and SQLite.",
                "Integrated contactless NFC, Bluetooth, and infrared hardware validation directly into Android workflows."
            ),
            tags = listOf("Offline-First", "Room", "SQLite", "NFC", "Bluetooth", "Infrared", "Team Leadership", "Kotlin", "Java", "MVVM", "Dagger", "Retrofit", "Scrum", "C#", "SQL Server", "Koin", "Dagger", "Clean Architecture"),
            screenshots = listOf(Res.drawable.wc_1,Res.drawable.wc_2, Res.drawable.wc_3)

        ),
        ProjectItem(
            id = "freelance",
            title = "Freelance Android Developer",
            locationAndPeriod = "Peru · Dec 2018 – Dec 2019",
            roleBadge = "Freelance · FinTech Startup",
            summary = "Built a native Android mobile application from scratch for an entrepreneurship and innovation FinTech startup.",
            challenge = "Taking an early-stage FinTech product idea from zero to a functional native Android application with lean startup resources.",
            contributions = listOf(
                "Designed and implemented the end-to-end native Android mobile application.",
                "Collaborated directly on entrepreneurship and innovation product requirements.",
                "Delivered a production-ready mobile foundation for the FinTech startup."
            ),
            tags = listOf("Java", "Android SDK", "Firebase", "FinTech")
        )
    )

    val personalProjects = listOf(
        TechnicalChallengeProject(
            id = "wechat-moments-compose",
            title = "WeChat Moments — Jetpack Compose & Testing Challenge",
            badge = "Technical Challenge · Public Code",
            summary = "Implementation of full feed, pagination, and responsive UI requirements on top of a WeChat Moments starter repository, built with Jetpack Compose (Material 3), reactive ViewModels, Moshi + KSP, and a multi-layered test suite.",
            technicalHighlights = listOf(
                "Implemented the Moments feed in Jetpack Compose & Material 3 (profile header, avatar, comments, and dynamic 0–9 image grids via Coil Compose) with responsive support across screen sizes and orientations.",
                "Built in-memory caching and local pagination logic in AndroidX ViewModel with Kotlin Coroutines: fetches tweets once, displays 5 items initially, resets to 5 on pull-to-refresh, and loads 5 more on bottom scroll.",
                "Integrated Retrofit, OkHttp, and Moshi with KSP compile-time codegen for type-safe JSON parsing against a local Mountebank mock server.",
                "Developed comprehensive unit tests using JUnit 4, MockK, Coroutines Test, Turbine (Flow/StateFlow emissions), and OkHttp MockWebServer (API & parsing verification).",
                "Added Android instrumented UI tests with Jetpack Compose UI Test (junit4), MockK Android, and Espresso to validate screen rendering and user interactions."
            ),
            tags = listOf(
                "Jetpack Compose",
                "Material 3",
                "ViewModel",
                "Coroutines & Flow",
                "Coil",
                "Retrofit & OkHttp",
                "Moshi + KSP",
                "Turbine",
                "MockK",
                "MockWebServer",
                "Compose UI Test"
            ),
            repoUrl = "https://github.com/AlonsoPinto77/WeChatLookAlike",
            screenshots = listOf(Res.drawable.ch_1, Res.drawable.ch_2, Res.drawable.ch_3)
        ),
        TechnicalChallengeProject(
            id = "join2save-group-purchases",
            title = "Join2Save — Social Group-Buying E-Commerce App",
            badge = "App & Leadership Contest · Public Code",
            summary = "Native Android social e-commerce app ('Compra en grupo, ahorra en grande') built for an app development and leadership competition. Enables users to unlock group discounts by inviting friends or matching automatically with nearby buyers via Automatch.",
            technicalHighlights = listOf(
                "Architected a 3-module Clean Architecture project (:app, :data, :domain) keeping core business logic in a pure Kotlin/JVM :domain module decoupled from Android dependencies, wired end-to-end with Koin DI.",
                "Implemented frictionless onboarding: Firebase Auth + AndroidX Credential Manager (Google Sign-In), interest-based category selection, and friend discovery/invitations with user ratings.",
                "Built 3 complete checkout flows: Group Buy with friends (real-time invitation tracking until the 5-buyer quorum is met), Automatch (automatic pairing with nearby buyers), and Individual Buy with smart savings nudges and payment method selection.",
                "Engineered the data and UI layers with Room (KTX), Retrofit + Gson + OkHttp, ViewBinding, Navigation Component, ViewPager2 product carousels, Glide image loading, and Lottie animations."
            ),
            tags = listOf(
                "Kotlin",
                "Clean Architecture",
                "Multi-Module",
                "Koin DI",
                "Room",
                "Retrofit & OkHttp",
                "Firebase Auth",
                "Credential Manager",
                "Navigation Component",
                "ViewPager2",
                "Lottie",
                "Glide"
            ),
            repoUrl = "https://github.com/AlonsoPinto77/GroupPurchases",
            videoThumbnail = Res.drawable.prev_js,
            localVideoPath = "videos/demo_app.mp4"
        )
    )

    val skillCategories = listOf(
        SkillCategory(
            name = "UI & Architecture",
            skills = listOf("Jetpack Compose", "XML", "Material Design","Glide", "Clean Architecture", "MVVM", "MVC", "Adobe XD", "Figma")
        ),
        SkillCategory(
            name = "Languages & Core",
            skills = listOf("Kotlin", "Java", "Android SDK", "Android OS Advanced", "C# / .NET", "SQL / SQL Server")
        ),
        SkillCategory(
            name = "Async, DI & Data",
            skills = listOf("Kotlin Coroutines", "Dagger", "Koin", "Room", "SQLite", "Retrofit", "Firebase", "JSON", "Postman")
        ),
        SkillCategory(
            name = "Hardware & Enterprise",
            skills = listOf("NFC / Contactless", "Bluetooth", "Infrared", "Backbase", "Gradle", "Maven", "Git (GitHub / GitLab)", "Testing")
        ),
        SkillCategory(
            name = "Leadership & AI",
            skills = listOf("Technical Leadership", "Agile / Scrum", "AI Code Validation", "Gemini", "Claude", "ChatGPT")
        )
    )

    val contactRows = listOf(
        ContactRow("Email", "serpica77@gmail.com", "mailto:serpica77@gmail.com"),
        ContactRow("Phone", "(+51) 957456641", "tel:+51957456641"),
        ContactRow("Location", "Arequipa, Peru (Remote / International)"),
        ContactRow(
            "LinkedIn",
            "linkedin.com/in/sergio-alonso-pinto-calderon-942237177/",
            "https://www.linkedin.com/in/sergio-alonso-pinto-calderon-942237177/"
        ),
        ContactRow("Languages", "Spanish (Native) · English (C1 Reading/Listening, B2 Speaking/Writing)")
    )

    val education = EducationInfo(
        degree = "Bachelor's Degree in Software Engineering",
        institution = "Universidad Católica de Santa María (UCSM)",
        locationAndPeriod = "Arequipa, Peru · Mar 2014 – Mar 2019",
        websiteLabel = "www.ucsm.edu.pe",
        websiteUri = "https://www.ucsm.edu.pe"
    )
}
