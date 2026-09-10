package com.example.aasifali.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aasifali.data.model.*
import com.example.aasifali.data.repository.PortfolioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class AppTab(val title: String) {
    HOME("Overview"),
    PROJECTS("Projects"),
    SKILLS("Skills"),
    TIMELINE("Timeline"),
    SCRATCHPAD("Scratchpad")
}

data class PortfolioUiState(
    val selectedTab: AppTab = AppTab.HOME,
    val selectedProjectCategory: ProjectCategory = ProjectCategory.ALL,
    val projectSearchQuery: String = "",
    val skillSearchQuery: String = "",
    val selectedProjectForDetail: Project? = null,
    val showContactSheet: Boolean = false,
    val showAddIdeaDialog: Boolean = false,
    val isDarkTheme: Boolean = true,
    val contactMessageSuccess: String? = null
)

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {

    val repository = PortfolioRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(PortfolioUiState())
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    val profile: DeveloperProfile = repository.developerProfile
    val allProjects: List<Project> = repository.projects
    val allSkills: List<Skill> = repository.skills
    val allTimeline: List<TimelineItem> = repository.timeline
    val projectIdeas: StateFlow<List<ProjectIdea>> = repository.ideas
    val bookmarkedProjectIds: StateFlow<Set<String>> = repository.bookmarkedProjectIds

    fun selectTab(tab: AppTab) {
        _uiState.value = _uiState.value.copy(selectedTab = tab)
    }

    fun selectCategory(category: ProjectCategory) {
        _uiState.value = _uiState.value.copy(selectedProjectCategory = category)
    }

    fun setProjectSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(projectSearchQuery = query)
    }

    fun setSkillSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(skillSearchQuery = query)
    }

    fun openProjectDetail(project: Project?) {
        _uiState.value = _uiState.value.copy(selectedProjectForDetail = project)
    }

    fun setContactSheetVisible(visible: Boolean) {
        _uiState.value = _uiState.value.copy(showContactSheet = visible)
    }

    fun setAddIdeaDialogVisible(visible: Boolean) {
        _uiState.value = _uiState.value.copy(showAddIdeaDialog = visible)
    }

    fun toggleDarkTheme() {
        _uiState.value = _uiState.value.copy(isDarkTheme = !_uiState.value.isDarkTheme)
    }

    fun toggleBookmark(projectId: String) {
        repository.toggleBookmark(projectId)
    }

    fun addIdea(title: String, description: String, priority: IdeaPriority, category: String) {
        repository.addIdea(title, description, priority, category)
        setAddIdeaDialogVisible(false)
    }

    fun deleteIdea(id: String) {
        repository.deleteIdea(id)
    }

    fun clearContactMessage() {
        _uiState.value = _uiState.value.copy(contactMessageSuccess = null)
    }
}
