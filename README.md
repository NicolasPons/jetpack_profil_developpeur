# Profil développeur – Amélioration UI

Seconde version de l'application « Profil développeur », réalisée pour le devoir *Amélioration UI* du chapitre Compose UI.
La première version reste disponible dans son propre dépôt : [DevoirJetPack](https://github.com/NicolasPons/DevoirJetPack).

## Description

L'application affiche le profil d'une développeuse Android junior sur un seul écran qui défile :

- un en-tête avec avatar, badge de disponibilité, nom et rôle ;
- une présentation courte ;
- une liste horizontale de compétences ;
- une liste de projets ;
- une zone de contact (email, localisation, disponibilité) avec un bouton « Contacter ».

Les données sont locales, écrites dans `ProfileData.kt`. Le bouton « Contacter » déclenche un callback vide : le composant signale le clic, et `MainActivity` décide quoi faire.

## Organisation du code

| Fichier | Contenu |
|---|---|
| `MainActivity.kt` | `Scaffold`, `innerPadding` et callback du bouton |
| `ui/profile/ProfileData.kt` | `DeveloperProfileUi`, `ProjectUi` et deux profils d'exemple |
| `ui/profile/ProfileScreen.kt` | L'écran, construit avec une `LazyColumn` |
| `ui/profile/ProfileComponents.kt` | Les composables réutilisables |
| `ui/profile/ProfilePreviews.kt` | Les previews |
| `ui/theme/` | Couleurs, typographie, formes et thème Material 3 |

## Composants Compose utilisés

| Composant | Utilisation |
|---|---|
| `Text` | Nom, rôle, titres de section, descriptions, technologies |
| `Button` | `ContactButton` : action principale « Contacter » |
| `Icon` | Titres de section, puces de compétences, cartes de projets, champs de contact, badge, bouton |
| `Image` | `ProfileAvatar` : avatar placeholder (`res/drawable/avatar_placeholder.xml`) découpé en cercle |
| `Card` | `AboutCard`, `ProjectCard`, `ContactCard` |
| `OutlinedTextField` | `ContactField` en lecture seule (`readOnly = true`) pour l'email, la localisation et la disponibilité |

## Layouts utilisés

| Layout | Utilisation |
|---|---|
| `Column` | Contenu de l'en-tête, de la carte de contact et du texte des projets |
| `Row` | `SectionTitle` (icône + titre), `SkillChip`, `ProjectCard` (icône + textes) |
| `Box` | `ProfileAvatar` : le badge de disponibilité est superposé en bas à droite de l'image |
| `Spacer` | Espaces contrôlés entre les éléments de l'en-tête, des cartes et du bouton |
| `Surface` | Fond de l'écran, en-tête coloré (`primaryContainer`), puces de compétences, badge |

## Listes : `LazyColumn` et `LazyRow`

- **`LazyColumn`** : `ProfileScreen` est une `LazyColumn`. L'écran défile, et seuls les éléments visibles sont composés. Les sections fixes sont ajoutées avec `item { }`, et les projets avec `items(profile.projects) { project -> ProjectCard(...) }`. Chaque projet est donc affiché par le même composable réutilisable, qui reçoit ses données en paramètres.
- **`LazyRow`** : `SkillRow` affiche les compétences sur une ligne qui défile horizontalement. Chaque compétence est affichée par `SkillChip`.

Le padding externe est géré par la liste (`contentPadding = PaddingValues(16.dp)` et `Arrangement.spacedBy(12.dp)`). Chaque carte gère son padding interne.

## Choix de thème

- **Couleurs** : un `colorScheme` clair et un `colorScheme` sombre, définis dans `Color.kt` et `Theme.kt`. L'indigo (`primary`, `primaryContainer`) porte l'identité de l'application. Le vert d'eau (`tertiary`) est réservé à la disponibilité (badge). Les conteneurs de surface (`surfaceContainer*`) sont aussi définis, pour que les `Card` restent dans la même teinte.
- **Couleurs dynamiques désactivées** : sur Android 12+, Material You remplacerait les couleurs par celles du fond d'écran. Je les ai désactivées pour garder la même identité visuelle sur tous les appareils.
- **Typographie** : `ProfileTypography` définit une hiérarchie claire : `headlineMedium` pour le nom, `titleLarge` pour les sections, `titleMedium` pour les titres de cartes, `body*` pour les textes et `label*` pour les puces et les technologies.
- **Formes** : `ProfileShapes` arrondit les puces (`small`, 8 dp), les cartes (`medium`, 16 dp) et l'en-tête (`large`, 24 dp).
- **Clair / sombre** : le thème suit le réglage du système (`isSystemInDarkTheme()`). Les composants utilisent uniquement `MaterialTheme.colorScheme`, `typography` et `shapes`, sans couleur codée en dur, donc tout bascule automatiquement. Un thème XML sombre (`values-night/themes.xml`) évite un fond blanc au démarrage.

## Accessibilité

- L'avatar a une `contentDescription` (« Photo de profil de … »).
- Le badge décrit son sens (« Disponible » / « Non disponible »), car l'information n'est pas écrite à côté.
- Les icônes décoratives (titres, champs, bouton) ont `contentDescription = null`, car le texte visible suffit.
- Le bouton « Contacter » est un `Button` : il expose déjà son rôle de bouton.

## Previews

`ProfilePreviews.kt` contient :

- l'écran complet du profil junior en thème clair ;
- l'écran complet du profil full-stack (non disponible) en thème sombre ;
- `ProjectCard`, `SkillChip` et l'en-tête non disponible, affichés seuls.

## Captures d'écran

| Clair – haut | Clair – bas | Sombre – haut | Sombre – bas |
|---|---|---|---|
| ![Thème clair, haut de l'écran](docs/capture-clair-haut.png) | ![Thème clair, bas de l'écran](docs/capture-clair-bas.png) | ![Thème sombre, haut de l'écran](docs/capture-sombre.png) | ![Thème sombre, bas de l'écran](docs/capture-sombre-bas.png) |

## Quelles notions du chapitre Compose UI avez-vous réutilisées dans cette application ?

J'ai réutilisé les **composants fondamentaux** : `Text`, `Button`, `Icon`, `Image`, `Card` et un `OutlinedTextField` en lecture seule.
Je les ai organisés avec les **layouts** `Column`, `Row`, `Box` (pour superposer le badge à l'avatar), `Spacer` et `Surface`.
J'ai affiché les collections avec des **listes modernes** : une `LazyColumn` pour l'écran et les projets, et une `LazyRow` pour les compétences.
Chaque élément de liste est rendu par un composable réutilisable (`ProjectCard`, `SkillChip`).
Enfin, j'ai appliqué **Material Design 3** : `colorScheme`, `typography` et `shapes` personnalisés dans le thème, avec un rendu clair et un rendu sombre.
J'ai aussi gardé les bonnes pratiques du premier bloc : `modifier: Modifier = Modifier` sur chaque composable, padding externe géré par le parent, données en paramètres et clics remontés par callback.
