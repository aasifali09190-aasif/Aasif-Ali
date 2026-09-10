package com.example.aasifali.data.model

data class Project(
    val id: String,
    val title: String,
    val tagLine: String,
    val description: String,
    val category: ProjectCategory,
    val techStack: List<String>,
    val highlights: List<String>,
    val githubUrl: String = "https://github.com/aasifali09190-aasif",
    val liveUrl: String? = null,
    val isFeatured: Boolean = false,
    val stars: Int = 12
)

enum class ProjectCategory(val label: String) {
    ALL("All"),
    ANDROID("Android & Kotlin"),
    FULL_STACK("Full Stack"),
    SYSTEMS("Tools & Cloud"),
    OPEN_SOURCE("Open Source")
}

data class Skill(
    val name: String,
    val category: SkillCategory,
    val proficiencyPercent: Int,
    val levelLabel: String,
    val tags: List<String>
)

enum class SkillCategory(val label: String) {
    MOBILE("Mobile Development"),
    LANGUAGES("Core Languages"),
    BACKEND("Backend & Cloud"),
    TOOLS("Tools & Architecture")
}

data class TimelineItem(
    val id: String,
    val period: String,
    val role: String,
    val organization: String,
    val description: String,
    val keySkills: List<String>,
    val isEducation: Boolean = false
)

data class ProjectIdea(
    val id: String,
    val title: String,
    val description: String,
    val priority: IdeaPriority = IdeaPriority.MEDIUM,
    val category: String = "Mobile",
    val createdAt: Long = System.currentTimeMillis()
)

enum class IdeaPriority(val label: String) {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low")
}

data class DeveloperProfile(
    val name: String = "Aasif Ali",
    val title: String = "Android & Full Stack Software Engineer",
    val email: String = "aasifali09190@gmail.com",
    val github: String = "https://github.com/aasifali09190-aasif",
    val location: String = "Global / Remote Ready",
    val bio: String = "Passionate software engineer focused on building clean, performant, and resilient Android and cloud-connected applications. Experienced with modern Kotlin, Jetpack Compose, reactive architectures, and scalable full-stack engineering.",
    val yearsExperience: String = "4+",
    val completedProjects: Int = 18,
    val openSourceContributions: Int = 45,
    val codeCoffeeCups: String = "1,000+"
)
