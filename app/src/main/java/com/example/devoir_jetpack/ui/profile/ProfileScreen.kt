package com.example.devoir_jetpack.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(
    profile: DeveloperProfileUi,
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Surface racine : le fond de l'écran suit le thème clair ou sombre.
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        // LazyColumn : l'écran défile et ne compose que les éléments visibles.
        // Padding externe : contentPadding place les sections à 16 dp des bords.
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ProfileHeader(
                    name = profile.name,
                    role = profile.role,
                    isAvailable = profile.isAvailable,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                SectionTitle(
                    title = "À propos",
                    icon = Icons.Filled.Person,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                AboutCard(
                    description = profile.description,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                SectionTitle(
                    title = "Compétences",
                    icon = Icons.Filled.Build,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                SkillRow(skills = profile.skills)
            }
            item {
                SectionTitle(
                    title = "Projets",
                    icon = Icons.Filled.Work,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            // Chaque projet est affiché par le même composable réutilisable.
            items(profile.projects) { project ->
                ProjectCard(
                    title = project.title,
                    description = project.description,
                    technologies = project.technologies,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                SectionTitle(
                    title = "Contact",
                    icon = Icons.Filled.Email,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                ContactCard(
                    email = profile.email,
                    location = profile.location,
                    availability = profile.availability,
                    onContactClick = onContactClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
