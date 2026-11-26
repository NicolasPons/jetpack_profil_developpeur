package com.example.devoir_jetpack.ui.profile

// Données locales écrites directement dans le code : pas d'API, pas de stockage.

data class ProjectUi(
    val title: String,
    val description: String,
    val technologies: String
)

data class DeveloperProfileUi(
    val name: String,
    val role: String,
    val description: String,
    val skills: List<String>,
    val projects: List<ProjectUi>,
    val email: String,
    val location: String,
    val availability: String,
    val isAvailable: Boolean
)

fun sampleJuniorProfile(): DeveloperProfileUi = DeveloperProfileUi(
    name = "Camille Durand",
    role = "Développeuse Android junior",
    description = "Étudiante en master informatique, je crée des applications mobiles " +
        "avec Kotlin et Jetpack Compose. Je cherche un stage pour progresser sur des projets concrets.",
    skills = listOf("Kotlin", "Jetpack Compose", "Material 3", "Git", "Android Studio", "Figma"),
    projects = listOf(
        ProjectUi(
            title = "Product Explorer",
            description = "Catalogue de produits avec écran de détail, réalisé pendant les TP du cours.",
            technologies = "Kotlin · Compose · Material 3"
        ),
        ProjectUi(
            title = "Fiche profil développeur",
            description = "Première version de ce profil : composables réutilisables, modifiers et previews.",
            technologies = "Kotlin · Compose"
        ),
        ProjectUi(
            title = "Site de l'association étudiante",
            description = "Site vitrine présentant les événements et les membres du bureau.",
            technologies = "HTML · CSS · JavaScript"
        )
    ),
    email = "camille.durand@example.com",
    location = "Lyon, France",
    availability = "Disponible pour un stage",
    isAvailable = true
)

fun sampleFullStackProfile(): DeveloperProfileUi = DeveloperProfileUi(
    name = "Sacha Martin",
    role = "Développeur full-stack freelance",
    description = "Freelance depuis cinq ans, je conçois des applications web et leurs services backend, " +
        "de la maquette jusqu'à la mise en production.",
    skills = listOf("TypeScript", "React", "Node.js", "PostgreSQL", "Docker"),
    projects = listOf(
        ProjectUi(
            title = "Plateforme de réservation",
            description = "Réservation de salles pour un réseau d'espaces de coworking.",
            technologies = "React · Node.js · PostgreSQL"
        ),
        ProjectUi(
            title = "Tableau de bord logistique",
            description = "Suivi en temps réel des livraisons pour une PME de transport.",
            technologies = "TypeScript · Docker"
        )
    ),
    email = "sacha.martin@example.com",
    location = "Nantes, France",
    availability = "Non disponible avant mars",
    isAvailable = false
)
