package com.example.aasifali

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.aasifali.ui.components.ContactBottomSheet
import com.example.aasifali.ui.components.ProjectDetailDialog
import com.example.aasifali.ui.screens.*
import com.example.aasifali.ui.theme.AasifAliTheme
import com.example.aasifali.viewmodel.AppTab
import com.example.aasifali.viewmodel.PortfolioViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: PortfolioViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val bookmarkedIds by viewModel.bookmarkedProjectIds.collectAsStateWithLifecycle()
            val projectIdeas by viewModel.projectIdeas.collectAsStateWithLifecycle()

            AasifAliTheme(darkTheme = uiState.isDarkTheme) {
                PortfolioApp(
                    viewModel = viewModel,
                    uiState = uiState,
                    bookmarkedIds = bookmarkedIds,
                    projectIdeas = projectIdeas
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioApp(
    viewModel: PortfolioViewModel,
    uiState: com.example.aasifali.viewmodel.PortfolioUiState,
    bookmarkedIds: Set<String>,
    projectIdeas: List<com.example.aasifali.data.model.ProjectIdea>
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .testTag("portfolio_app_scaffold"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = viewModel.profile.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Portfolio & Showcase",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {
                    // Dark / Light Theme Toggle
                    IconButton(
                        onClick = { viewModel.toggleDarkTheme() },
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (uiState.isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Toggle Theme"
                        )
                    }

                    // Contact Quick Action
                    IconButton(
                        onClick = { viewModel.setContactSheetVisible(true) },
                        modifier = Modifier.testTag("top_contact_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Contact"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier.testTag("bottom_navigation_bar"),
                tonalElevation = 6.dp
            ) {
                NavigationBarItem(
                    selected = uiState.selectedTab == AppTab.HOME,
                    onClick = { viewModel.selectTab(AppTab.HOME) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.selectedTab == AppTab.HOME) Icons.Filled.Home else Icons.Outlined.Home,
                            contentDescription = "Overview"
                        )
                    },
                    label = { Text("Overview") },
                    modifier = Modifier.testTag("nav_tab_home")
                )

                NavigationBarItem(
                    selected = uiState.selectedTab == AppTab.PROJECTS,
                    onClick = { viewModel.selectTab(AppTab.PROJECTS) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.selectedTab == AppTab.PROJECTS) Icons.Filled.Code else Icons.Outlined.Code,
                            contentDescription = "Projects"
                        )
                    },
                    label = { Text("Projects") },
                    modifier = Modifier.testTag("nav_tab_projects")
                )

                NavigationBarItem(
                    selected = uiState.selectedTab == AppTab.SKILLS,
                    onClick = { viewModel.selectTab(AppTab.SKILLS) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.selectedTab == AppTab.SKILLS) Icons.Filled.Layers else Icons.Outlined.Layers,
                            contentDescription = "Skills"
                        )
                    },
                    label = { Text("Skills") },
                    modifier = Modifier.testTag("nav_tab_skills")
                )

                NavigationBarItem(
                    selected = uiState.selectedTab == AppTab.TIMELINE,
                    onClick = { viewModel.selectTab(AppTab.TIMELINE) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.selectedTab == AppTab.TIMELINE) Icons.Filled.Timeline else Icons.Outlined.Timeline,
                            contentDescription = "Timeline"
                        )
                    },
                    label = { Text("Timeline") },
                    modifier = Modifier.testTag("nav_tab_timeline")
                )

                NavigationBarItem(
                    selected = uiState.selectedTab == AppTab.SCRATCHPAD,
                    onClick = { viewModel.selectTab(AppTab.SCRATCHPAD) },
                    icon = {
                        Icon(
                            imageVector = if (uiState.selectedTab == AppTab.SCRATCHPAD) Icons.Filled.Lightbulb else Icons.Outlined.Lightbulb,
                            contentDescription = "Scratchpad"
                        )
                    },
                    label = { Text("Ideas") },
                    modifier = Modifier.testTag("nav_tab_scratchpad")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState.selectedTab) {
                AppTab.HOME -> {
                    HomeScreen(
                        profile = viewModel.profile,
                        featuredProjects = viewModel.allProjects.filter { it.isFeatured },
                        bookmarkedIds = bookmarkedIds,
                        topSkills = viewModel.allSkills,
                        onNavigateTab = { viewModel.selectTab(it) },
                        onProjectClick = { viewModel.openProjectDetail(it) },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) },
                        onContactClick = { viewModel.setContactSheetVisible(true) }
                    )
                }

                AppTab.PROJECTS -> {
                    ProjectsScreen(
                        projects = viewModel.allProjects,
                        bookmarkedIds = bookmarkedIds,
                        selectedCategory = uiState.selectedProjectCategory,
                        searchQuery = uiState.projectSearchQuery,
                        onCategorySelected = { viewModel.selectCategory(it) },
                        onSearchQueryChange = { viewModel.setProjectSearchQuery(it) },
                        onProjectClick = { viewModel.openProjectDetail(it) },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) }
                    )
                }

                AppTab.SKILLS -> {
                    SkillsScreen(
                        skills = viewModel.allSkills,
                        searchQuery = uiState.skillSearchQuery,
                        onSearchQueryChange = { viewModel.setSkillSearchQuery(it) }
                    )
                }

                AppTab.TIMELINE -> {
                    TimelineScreen(
                        timelineItems = viewModel.allTimeline
                    )
                }

                AppTab.SCRATCHPAD -> {
                    ScratchpadScreen(
                        ideas = projectIdeas,
                        showAddDialog = uiState.showAddIdeaDialog,
                        onShowAddDialogChange = { viewModel.setAddIdeaDialogVisible(it) },
                        onAddIdea = { title, desc, priority, category ->
                            viewModel.addIdea(title, desc, priority, category)
                        },
                        onDeleteIdea = { viewModel.deleteIdea(it) }
                    )
                }
            }
        }

        // Detailed Project Modal
        uiState.selectedProjectForDetail?.let { project ->
            ProjectDetailDialog(
                project = project,
                onDismiss = { viewModel.openProjectDetail(null) }
            )
        }

        // Contact Modal Sheet
        if (uiState.showContactSheet) {
            ContactBottomSheet(
                profile = viewModel.profile,
                onDismiss = { viewModel.setContactSheetVisible(false) }
            )
        }
    }
}
