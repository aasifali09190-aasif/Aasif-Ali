package com.example.aasifali.data.repository

import android.content.Context
import com.example.aasifali.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class PortfolioRepository(private val context: Context) {

    private val prefs = context.getSharedPreferences("aasif_portfolio_prefs", Context.MODE_PRIVATE)

    private val _ideas = MutableStateFlow<List<ProjectIdea>>(emptyList())
    val ideas: StateFlow<List<ProjectIdea>> = _ideas.asStateFlow()

    private val _bookmarkedProjectIds = MutableStateFlow<Set<String>>(emptySet())
    val bookmarkedProjectIds: StateFlow<Set<String>> = _bookmarkedProjectIds.asStateFlow()

    init {
        loadIdeas()
        loadBookmarks()
    }

    val developerProfile = DeveloperProfile()

    val projects = listOf(
        Project(
            id = "proj-1",
            title = "Aasif-Ali App & Portfolio",
            tagLine = "Modern Android Showcase App built with Jetpack Compose & Material 3",
            description = "A responsive Android application built with Jetpack Compose, Kotlin Coroutines, MVVM architecture, and Material Design 3. Demonstrates edge-to-edge UI, custom themes, reactive state management, and offline-first notes/ideas persistence.",
            category = ProjectCategory.ANDROID,
            techStack = listOf("Kotlin", "Jetpack Compose", "Material 3", "Coroutines", "StateFlow"),
            highlights = listOf(
                "Adaptive layout with support for dark/light theme switching",
                "Reactive state flows for real-time UI updates",
                "Full-bleed edge-to-edge layout with safe area inset handling"
            ),
            isFeatured = true,
            stars = 24
        ),
        Project(
            id = "proj-2",
            title = "CloudTask Pro & Task Orchestrator",
            tagLine = "High-throughput task management & background worker pipeline",
            description = "A resilient task scheduling and telemetry pipeline designed for decoupled microservices and Android companion dashboards. Employs asynchronous job processing, WebSocket notifications, and structured logging.",
            category = ProjectCategory.FULL_STACK,
            techStack = listOf("Kotlin", "Ktor", "PostgreSQL", "Docker", "WebSockets"),
            highlights = listOf(
                "Real-time event streaming via WebSockets",
                "Automatic retry policies with exponential backoff",
                "Clean architecture with modular decoupled service layers"
            ),
            isFeatured = true,
            stars = 42
        ),
        Project(
            id = "proj-3",
            title = "PulseFit Tracker & Health Engine",
            tagLine = "Offline-first health tracker with sensor integration",
            description = "Health and wellness companion app recording activity metrics, heart rate cadence, and custom workout routines. Implements zero-leak sensor listeners and local SQLite persistence.",
            category = ProjectCategory.ANDROID,
            techStack = listOf("Android SDK", "Jetpack Compose", "Sensors API", "Room", "Navigation Compose"),
            highlights = listOf(
                "Low-power step and motion sensor event processing",
                "Interactive animated progress rings and chart visualizers",
                "100% offline functionality with seamless sync hooks"
            ),
            isFeatured = true,
            stars = 38
        ),
        Project(
            id = "proj-4",
            title = "DevSec CI/CD Guardian CLI",
            tagLine = "Automated linting, security scanning, and container audit tool",
            description = "Command-line utility and GitHub Action for automated vulnerability checks, dependency audit, and license compliance verification across polyglot repositories.",
            category = ProjectCategory.SYSTEMS,
            techStack = listOf("Go", "Docker", "GitHub Actions", "Bash", "Shell Scripting"),
            highlights = listOf(
                "Scans pull requests for hardcoded secrets and security regressions",
                "Integrates with standard SARIF reporting formats",
                "Reduced deployment pipeline audit times by 40%"
            ),
            isFeatured = false,
            stars = 19
        ),
        Project(
            id = "proj-5",
            title = "EchoPulse AI Assistant",
            tagLine = "Multimodal productivity assistant powered by Gemini API",
            description = "An intelligent contextual assistant app that summarizes documents, generates code snippets, and organizes daily meeting notes using Gemini multimodal capabilities.",
            category = ProjectCategory.FULL_STACK,
            techStack = listOf("Kotlin", "Gemini API", "Compose Multiplatform", "Ktor Client"),
            highlights = listOf(
                "Streaming token responses with smooth typography reveals",
                "Zero latency prompt templates for quick developer workflows",
                "Secure API key management via server-side proxies"
            ),
            isFeatured = true,
            stars = 55
        ),
        Project(
            id = "proj-6",
            title = "Compose Flow Motion Kit",
            tagLine = "Lightweight micro-interaction and spring physics library for Compose",
            description = "Open source animation toolkit bringing fluid spring-based gestures, staggered entrance reveals, and magnetic snap interactions to Jetpack Compose components.",
            category = ProjectCategory.OPEN_SOURCE,
            techStack = listOf("Jetpack Compose", "Kotlin", "Canvas API", "Spring Physics"),
            highlights = listOf(
                "Published on MavenCentral with comprehensive Robolectric tests",
                "Zero external third-party dependencies",
                "Optimized to minimize recompositions during animation ticks"
            ),
            isFeatured = false,
            stars = 87
        )
    )

    val skills = listOf(
        Skill("Kotlin & Android SDK", SkillCategory.MOBILE, 95, "Expert", listOf("Coroutines", "Flow", "Compose", "Architecture Components")),
        Skill("Jetpack Compose", SkillCategory.MOBILE, 92, "Expert", listOf("M3 Design", "Custom Layouts", "Animations", "Canvas")),
        Skill("Java & OOP Principles", SkillCategory.LANGUAGES, 90, "Advanced", listOf("Multithreading", "Design Patterns", "JVM Internals")),
        Skill("Python & Scripting", SkillCategory.LANGUAGES, 85, "Advanced", listOf("Automation", "Data Processing", "FastAPI")),
        Skill("Backend & APIs", SkillCategory.BACKEND, 88, "Advanced", listOf("RESTful APIs", "Ktor", "Node.js", "WebSockets")),
        Skill("Databases & Persistence", SkillCategory.BACKEND, 86, "Advanced", listOf("Room / SQLite", "PostgreSQL", "DataStore")),
        Skill("Git & Version Control", SkillCategory.TOOLS, 94, "Expert", listOf("Branching", "Code Review", "Rebase", "GitOps")),
        Skill("CI/CD & DevOps", SkillCategory.TOOLS, 82, "Proficient", listOf("GitHub Actions", "Docker", "Gradle DSL", "Release Automation")),
        Skill("Software Architecture", SkillCategory.TOOLS, 90, "Advanced", listOf("Clean Architecture", "MVVM", "MVI", "Repository Pattern"))
    )

    val timeline = listOf(
        TimelineItem(
            id = "exp-1",
            period = "2023 - Present",
            role = "Senior Android & Full Stack Engineer",
            organization = "Independent & Open Source Development",
            description = "Leading development of high-performance Android applications and modern scalable backend microservices. Architecting Kotlin Jetpack Compose user interfaces and managing cloud deployments.",
            keySkills = listOf("Kotlin", "Jetpack Compose", "Coroutines", "System Design")
        ),
        TimelineItem(
            id = "exp-2",
            period = "2021 - 2023",
            role = "Software Developer (Mobile & Cloud)",
            organization = "Tech Innovation Lab",
            description = "Developed native Android apps and client-server synchronization protocols. Migrated legacy XML Android codebases to Jetpack Compose with enhanced modularity and 30% faster build cycles.",
            keySkills = listOf("Android SDK", "Java", "REST APIs", "Room DB")
        ),
        TimelineItem(
            id = "exp-3",
            period = "2019 - 2021",
            role = "Junior Software Engineer",
            organization = "Digital Solutions Studio",
            description = "Collaborated on cross-functional teams to build responsive frontend web portals and client mobile components. Implemented unit tests, CI automation, and bug resolutions.",
            keySkills = listOf("Kotlin", "Git", "Gradle", "Agile/Scrum")
        ),
        TimelineItem(
            id = "edu-1",
            period = "2015 - 2019",
            role = "Bachelor of Science in Computer Science / Engineering",
            organization = "University Degree Program",
            description = "Graduated with honors. Coursework centered on Data Structures, Algorithms, Distributed Computing, Database Systems, and Object-Oriented Software Design.",
            keySkills = listOf("Computer Science", "Algorithms", "Data Structures"),
            isEducation = true
        )
    )

    fun toggleBookmark(projectId: String) {
        val current = _bookmarkedProjectIds.value.toMutableSet()
        if (current.contains(projectId)) {
            current.remove(projectId)
        } else {
            current.add(projectId)
        }
        _bookmarkedProjectIds.value = current
        saveBookmarks(current)
    }

    private fun loadBookmarks() {
        val raw = prefs.getString("bookmarked_projects", "") ?: ""
        if (raw.isNotEmpty()) {
            val set = raw.split(",").filter { it.isNotBlank() }.toSet()
            _bookmarkedProjectIds.value = set
        }
    }

    private fun saveBookmarks(bookmarks: Set<String>) {
        prefs.edit().putString("bookmarked_projects", bookmarks.joinToString(",")).apply()
    }

    fun addIdea(title: String, description: String, priority: IdeaPriority, category: String) {
        val newIdea = ProjectIdea(
            id = UUID.randomUUID().toString(),
            title = title.trim(),
            description = description.trim(),
            priority = priority,
            category = category,
            createdAt = System.currentTimeMillis()
        )
        val updated = listOf(newIdea) + _ideas.value
        _ideas.value = updated
        persistIdeas(updated)
    }

    fun deleteIdea(id: String) {
        val updated = _ideas.value.filter { it.id != id }
        _ideas.value = updated
        persistIdeas(updated)
    }

    private fun loadIdeas() {
        val raw = prefs.getString("project_ideas_json", null)
        if (raw == null) {
            // Seed starter ideas for Aasif Ali's roadmap
            val starterIdeas = listOf(
                ProjectIdea(
                    id = "seed-1",
                    title = "Compose Shader Gallery",
                    description = "Explore AGSL runtime shaders in Jetpack Compose for chromatic aberration and fluid liquid physics.",
                    priority = IdeaPriority.HIGH,
                    category = "Android & Graphics"
                ),
                ProjectIdea(
                    id = "seed-2",
                    title = "Offline Peer-to-Peer File Transfer",
                    description = "Wi-Fi Direct high-speed local transfer engine for Android with end-to-end encryption.",
                    priority = IdeaPriority.MEDIUM,
                    category = "Systems"
                ),
                ProjectIdea(
                    id = "seed-3",
                    title = "Developer Portfolio App Enhancements",
                    description = "Add interactive code snippets runner and benchmark viewer directly inside the Android app.",
                    priority = IdeaPriority.HIGH,
                    category = "Tooling"
                )
            )
            _ideas.value = starterIdeas
            persistIdeas(starterIdeas)
        } else {
            try {
                val array = JSONArray(raw)
                val list = mutableListOf<ProjectIdea>()
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    list.add(
                        ProjectIdea(
                            id = obj.getString("id"),
                            title = obj.getString("title"),
                            description = obj.getString("description"),
                            priority = IdeaPriority.valueOf(obj.optString("priority", "MEDIUM")),
                            category = obj.optString("category", "General"),
                            createdAt = obj.optLong("createdAt", System.currentTimeMillis())
                        )
                    )
                }
                _ideas.value = list
            } catch (e: Exception) {
                _ideas.value = emptyList()
            }
        }
    }

    private fun persistIdeas(list: List<ProjectIdea>) {
        val array = JSONArray()
        for (idea in list) {
            val obj = JSONObject()
            obj.put("id", idea.id)
            obj.put("title", idea.title)
            obj.put("description", idea.description)
            obj.put("priority", idea.priority.name)
            obj.put("category", idea.category)
            obj.put("createdAt", idea.createdAt)
            array.put(obj)
        }
        prefs.edit().putString("project_ideas_json", array.toString()).apply()
    }
}
