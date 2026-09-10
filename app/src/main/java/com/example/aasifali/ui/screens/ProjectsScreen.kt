package com.example.aasifali.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aasifali.data.model.Project
import com.example.aasifali.data.model.ProjectCategory
import com.example.aasifali.ui.components.ProjectCard

@Composable
fun ProjectsScreen(
    projects: List<Project>,
    bookmarkedIds: Set<String>,
    selectedCategory: ProjectCategory,
    searchQuery: String,
    onCategorySelected: (ProjectCategory) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onProjectClick: (Project) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showOnlyBookmarked by remember { mutableStateOf(false) }

    val filteredProjects = remember(projects, selectedCategory, searchQuery, showOnlyBookmarked, bookmarkedIds) {
        projects.filter { project ->
            val matchesCategory = (selectedCategory == ProjectCategory.ALL) || (project.category == selectedCategory)
            val matchesSearch = searchQuery.isBlank() ||
                    project.title.contains(searchQuery, ignoreCase = true) ||
                    project.tagLine.contains(searchQuery, ignoreCase = true) ||
                    project.description.contains(searchQuery, ignoreCase = true) ||
                    project.techStack.any { it.contains(searchQuery, ignoreCase = true) }
            val matchesBookmark = !showOnlyBookmarked || bookmarkedIds.contains(project.id)

            matchesCategory && matchesSearch && matchesBookmark
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .testTag("projects_screen")
    ) {
        // Top Search Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("projects_search_input"),
                    placeholder = { Text("Search projects, tech stack, tags...") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Category Filter Pills
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = showOnlyBookmarked,
                        onClick = { showOnlyBookmarked = !showOnlyBookmarked },
                        label = { Text("Saved (${bookmarkedIds.size})") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    )

                    ProjectCategory.entries.forEach { category ->
                        FilterChip(
                            selected = (selectedCategory == category && !showOnlyBookmarked),
                            onClick = {
                                showOnlyBookmarked = false
                                onCategorySelected(category)
                            },
                            label = { Text(category.label) }
                        )
                    }
                }
            }
        }

        // Projects List or Empty State
        if (filteredProjects.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No matching projects found",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Try clearing your filters or search keywords.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    FilledTonalButton(onClick = {
                        onSearchQueryChange("")
                        onCategorySelected(ProjectCategory.ALL)
                        showOnlyBookmarked = false
                    }) {
                        Text("Reset Filters")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "${filteredProjects.size} ${if (filteredProjects.size == 1) "Project" else "Projects"}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(filteredProjects, key = { it.id }) { project ->
                    ProjectCard(
                        project = project,
                        isBookmarked = bookmarkedIds.contains(project.id),
                        onBookmarkToggle = { onBookmarkToggle(project.id) },
                        onClick = { onProjectClick(project) }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}
