package com.example.devoir_jetpack.ui.profile

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devoir_jetpack.ui.theme.DevoirjetpackTheme

// Écran complet : deux profils différents, l'un en clair, l'autre en sombre.
// La hauteur est augmentée pour voir toute la LazyColumn dans la preview.

@Preview(name = "Profil junior – clair", showBackground = true, heightDp = 1500)
@Composable
fun ProfileScreenLightPreview() {
    DevoirjetpackTheme {
        ProfileScreen(
            profile = sampleJuniorProfile(),
            onContactClick = { }
        )
    }
}

@Preview(
    name = "Profil full-stack – sombre",
    showBackground = true,
    heightDp = 1300,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProfileScreenDarkPreview() {
    DevoirjetpackTheme {
        ProfileScreen(
            profile = sampleFullStackProfile(),
            onContactClick = { }
        )
    }
}

// Composants isolés : utiles pour vérifier un élément de liste seul.

@Preview(name = "ProjectCard", showBackground = true)
@Composable
fun ProjectCardPreview() {
    DevoirjetpackTheme {
        ProjectCard(
            title = "Product Explorer",
            description = "Catalogue de produits avec écran de détail.",
            technologies = "Kotlin · Compose · Material 3",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "SkillChip", showBackground = true)
@Composable
fun SkillChipPreview() {
    DevoirjetpackTheme {
        SkillChip(
            skill = "Jetpack Compose",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "En-tête non disponible – sombre", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ProfileHeaderUnavailablePreview() {
    DevoirjetpackTheme {
        ProfileHeader(
            name = "Sacha Martin",
            role = "Développeur full-stack freelance",
            isAvailable = false
        )
    }
}
