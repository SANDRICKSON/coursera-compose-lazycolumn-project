# Animal Explorer - Jetpack Compose LazyColumn App

A modern Android application built with Jetpack Compose that showcases a scrollable list of animals with navigation to detailed views featuring animated color transitions. Perfect for learning Compose fundamentals including LazyColumn, Navigation, State management, and Animations.

## 📱 App Preview

| Animal List | Detail View | Color Animation |
|-------------|-------------|-----------------|
| Scrollable list of 40+ animals | Animal name display | Background color cycles every 2 seconds |

## ✨ Features

- **LazyColumn Implementation**: Efficiently displays 40+ animals with automatic recycling
- **Navigation Compose**: Seamless navigation between list and detail screens
- **Animated Colors**: Dynamic background color transitions in detail view
- **Material Design 3**: Modern UI with Material Theme support
- **Emoji Integration**: Visual animal representation with emojis
- **Responsive Layout**: Adapts to different screen sizes and orientations
- **Smooth Animations**: 2-second color transition animations

## 🏗️ Project Structure

```
app/src/main/java/com/example/courseracomposelazycolumnproject/
├── MainActivity.kt                    # Main activity with navigation
└── ui/theme/
    ├── Color.kt                       # Theme color definitions
    ├── Theme.kt                       # Material Theme configuration
    └── Type.kt                        # Typography styles
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog | 2023.1.1 or later
- JDK 11 or later
- Android SDK with minimum API level 21
- Kotlin plugin installed

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/SANDRICKSON/animal-explorer-compose.git
   cd animal-explorer-compose
   ```

2. **Open in Android Studio**
    - Open Android Studio
    - Select "Open an Existing Project"
    - Navigate to the project directory

3. **Build the project**
    - Let Gradle sync complete
    - Build → Make Project (Ctrl+F9)

4. **Run the application**
    - Connect an Android device or start an emulator
    - Click Run → Run 'app' (Shift+F10)

## 📦 Dependencies

```gradle
dependencies {
    implementation 'androidx.core:core-ktx:1.12.0'
    implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.7.0'
    implementation 'androidx.activity:activity-compose:1.8.0'
    
    // Compose BOM (Bill of Materials)
    implementation platform('androidx.compose:compose-bom:2023.10.01')
    implementation 'androidx.compose.ui:ui'
    implementation 'androidx.compose.ui:ui-graphics'
    implementation 'androidx.compose.ui:ui-tooling-preview'
    implementation 'androidx.compose.material3:material3'
    
    // Navigation Compose
    implementation 'androidx.navigation:navigation-compose:2.7.5'
    
    // Coroutines
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3'
}
```

## 🔧 Technical Implementation

### MainActivity with Navigation

```kotlin
class MainActivity : ComponentActivity() {
    private val animals = listOf("🐶 Dog", "🐱 Cat", ...) // 40+ animals
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            val navController = rememberNavController()
            
            NavHost(navController, startDestination = "list") {
                composable("list") {
                    AnimalsList(animals, navController)
                }
                
                composable("detail/{animal}") { backStack ->
                    val animal = backStack.arguments?.getString("animal") ?: ""
                    val decoded = Uri.decode(animal)
                    val color = animalColors[decoded] ?: Color.LightGray
                    AnimalDetail(decoded, color)
                }
            }
        }
    }
}
```

### LazyColumn Implementation

```kotlin
@Composable
fun AnimalsList(animals: List<String>, navController: NavController) {
    LazyColumn(
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(animals) { animal ->
            AnimalsRow(animal, navController)
        }
    }
}

@Composable
fun AnimalsRow(animal: String, navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                navController.navigate("detail/${Uri.encode(animal)}")
            }
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = animal,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
```

### Animated Detail Screen

```kotlin
@Composable
fun AnimalDetail(animal: String, initialColor: Color) {
    val colors = listOf(
        Color.Red, Color.Green, Color.Blue,
        Color.Yellow, Color.Cyan, Color.Magenta
    )
    
    var currentColor by remember { mutableStateOf(initialColor) }
    
    val animatedColor by animateColorAsState(
        targetValue = currentColor,
        animationSpec = tween(2000),
        label = ""
    )
    
    LaunchedEffect(Unit) {
        while (true) {
            delay(2000)
            currentColor = colors.random()
        }
    }
    
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(200.dp).padding(8.dp)) {
            Surface(modifier = Modifier.fillMaxSize(), color = animatedColor) {}
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = animal, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(10.dp))
        Text("Animated background changes every 2 seconds")
    }
}
```

## 🎨 Animal Data

### Complete Animal List (42 animals)

| Category | Animals |
|----------|---------|
| **Pets** | 🐶 Dog, 🐱 Cat, 🐰 Rabbit, 🐴 Horse |
| **Wild Animals** | 🦁 Lion, 🐯 Tiger, 🐘 Elephant, 🦒 Giraffe, 🦓 Zebra, 🐒 Monkey, 🐻 Bear, 🐺 Wolf, 🦊 Fox, 🦌 Deer |
| **Farm Animals** | 🐮 Cow, 🐑 Sheep, 🐐 Goat, 🐷 Pig, 🐔 Chicken, 🦆 Duck |
| **Birds** | 🦅 Eagle, 🦉 Owl, 🦜 Parrot, 🐧 Penguin |
| **Marine Life** | 🐬 Dolphin, 🦈 Shark, 🐋 Whale, 🐙 Octopus, 🦭 Seal |
| **Reptiles** | 🐊 Crocodile, 🐍 Snake, 🦎 Lizard, 🐸 Frog, 🐢 Turtle |
| **Other** | 🦘 Kangaroo, 🐨 Koala, 🐼 Panda, 🐆 Leopard, 🦝 Raccoon, 🦡 Badger, 🦦 Otter |

### Color Mapping for Selected Animals

| Animal | Color |
|--------|-------|
| 🐶 Dog | `#FFCDD2` (Light Pink) |
| 🐱 Cat | `#E1BEE7` (Light Purple) |
| 🦁 Lion | `#FFF59D` (Light Yellow) |
| 🐯 Tiger | `#FFCC80` (Light Orange) |
| 🐘 Elephant | `#B0BEC5` (Light Blue Gray) |

## 🐛 Known Issues & Fixes

### 1. Incomplete Color Mapping
**Issue**: Only 5 animals have custom colors; others default to LightGray.

**Fix - Add more colors:**
```kotlin
private val animalColors = mapOf(
    "🐶 Dog" to Color(0xFFFFCDD2),
    "🐱 Cat" to Color(0xFFE1BEE7),
    "🦁 Lion" to Color(0xFFFFF59D),
    "🐯 Tiger" to Color(0xFFFFCC80),
    "🐘 Elephant" to Color(0xFFB0BEC5),
    // Add more animals
    "🦒 Giraffe" to Color(0xFFFFE082),
    "🐒 Monkey" to Color(0xFFBCAAA4),
    "🐻 Bear" to Color(0xFF8D6E63),
    "🐼 Panda" to Color(0xFFE0E0E0),
    "🐧 Penguin" to Color(0xFF90CAF9)
)
```

### 2. Hardcoded Theme Reference
**Issue**: Theme not applied to the activity.

**Fix - Apply theme:**
```kotlin
setContent {
    CourseraComposeLazyColumnProjectTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            val navController = rememberNavController()
            // Navigation code here
        }
    }
}
```

### 3. Unused NavController Parameter
**Issue**: `AnimalDetail` composable receives `NavController` but doesn't use it.

**Fix - Add back navigation:**
```kotlin
@Composable
fun AnimalDetail(animal: String, initialColor: Color, navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Animal Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.arrow_back)
                    }
                }
            )
        }
    ) {
        // Detail content
    }
}
```

### 4. No Error Handling for Navigation
**Issue**: Missing animal parameter causes blank screen.

**Fix - Handle missing parameter:**
```kotlin
composable("detail/{animal}") { backStack ->
    val animal = backStack.arguments?.getString("animal")
    if (animal.isNullOrEmpty()) {
        // Navigate back or show error
        LaunchedEffect(Unit) {
            navController.navigateUp()
        }
    } else {
        val decoded = Uri.decode(animal)
        val color = animalColors[decoded] ?: Color.LightGray
        AnimalDetail(decoded, color, navController)
    }
}
```

### 5. Animation Performance
**Issue**: Color animation runs indefinitely even when not visible.

**Fix - Stop animation when not in view:**
```kotlin
@Composable
fun AnimalDetail(animal: String, initialColor: Color) {
    var isActive by remember { mutableStateOf(true) }
    
    DisposableEffect(Unit) {
        onDispose { isActive = false }
    }
    
    LaunchedEffect(Unit) {
        while (isActive) {
            delay(2000)
            if (isActive) currentColor = colors.random()
        }
    }
}
```

## 🎯 Future Enhancements

- [ ] Add search/filter functionality for animals
- [ ] Implement favorite animals feature
- [ ] Add animal categories and filtering
- [ ] Include animal facts and information
- [ ] Add sound effects for each animal
- [ ] Implement image loading from network
- [ ] Add pull-to-refresh functionality
- [ ] Create grid view option (toggle between list and grid)
- [ ] Add animal classification (mammal, bird, reptile, etc.)
- [ ] Implement offline data persistence with Room
- [ ] Add share animal feature
- [ ] Create quiz game about animals
- [ ] Add dark/light theme toggle
- [ ] Implement accessibility features (screen reader, large text)

## 🎨 Customization Guide

### Adding New Animals

```kotlin
private val animals = listOf(
    // Add to the list
    "🦄 Unicorn",
    "🐉 Dragon",
    "🧸 Teddy Bear"
)

// Add corresponding color
private val animalColors = mapOf(
    "🦄 Unicorn" to Color(0xFFE1BEE7),
    "🐉 Dragon" to Color(0xFFFF5722),
    "🧸 Teddy Bear" to Color(0xFFD7CCC8)
)
```

### Changing Animation Speed

```kotlin
// Slower animation (5 seconds)
animationSpec = tween(5000)

// Faster animation (500ms)
animationSpec = tween(500)

// Different animation curves
animationSpec = spring(durationMillis = 2000)
```

### Custom Color Scheme

```kotlin
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6200EE),
    secondary = Color(0xFF03DAC6),
    tertiary = Color(0xFFFF0266),
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF)
)
```

## 📱 Performance Optimizations

| Technique | Implementation |
|-----------|---------------|
| **LazyColumn** | Only renders visible items |
| **remember** | Caches state across recompositions |
| **LaunchedEffect** | Manages coroutine lifecycle |
| **DisposableEffect** | Cleanup resources automatically |
| **derivedStateOf** | Minimizes unnecessary recompositions |

## 🧪 Testing

```kotlin
// Unit test for navigation
@Test
fun testNavigation() {
    composeTestRule.setContent {
        val navController = rememberNavController()
        AnimalsList(animals, navController)
    }
    composeTestRule.onNodeWithText("🐶 Dog").performClick()
    // Verify navigation occurred
}
```

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- Jetpack Compose team for the modern UI toolkit
- Material Design 3 guidelines
- Animal emoji designers

## 🔗 Links

- **Repository**: [https://github.com/SANDRICKSON/animal-explorer-compose](https://github.com/SANDRICKSON/animal-explorer-compose)
- **Compose Documentation**: [https://developer.android.com/jetpack/compose](https://developer.android.com/jetpack/compose)
- **Navigation Compose**: [https://developer.android.com/jetpack/compose/navigation](https://developer.android.com/jetpack/compose/navigation)

---

⭐️ If you found this project helpful, please give it a star on GitHub!

## 📊 Key Compose Concepts Demonstrated

| Concept | Implementation |
|---------|----------------|
| **LazyColumn** | Efficient list rendering |
| **Navigation** | Screen-to-screen transitions |
| **State Management** | `remember`, `mutableStateOf` |
| **Animations** | `animateColorAsState` |
| **Side Effects** | `LaunchedEffect`, `DisposableEffect` |
| **Theming** | Custom color schemes |
| **Layout** | Column, Box, Surface, Spacer |
| **Modifiers** | fillMaxSize, padding, clickable |

## 🎯 Learning Outcomes

After studying this project, you'll understand:
1. How to implement LazyColumn for efficient lists
2. Navigation between composable screens
3. State management in Jetpack Compose
4. Creating smooth color animations
5. Material Design 3 implementation
6. Coroutine integration with LaunchedEffect
7. Proper resource cleanup with DisposableEffect