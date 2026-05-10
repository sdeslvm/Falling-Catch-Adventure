# 🎮 Catch Falling - Mobile Game

An Android game built with **Kotlin** and **Jetpack Compose** where players control a character to catch falling objects.

## 🎯 Game Mechanics

### Main Gameplay
- **Player**: Control a character at the bottom of the screen via swipe gestures
- **Falling Objects**:
  - 🪙 **Coins** (yellow): +10 points
  - ⭐ **Gold Coins** (bright gold): +50 points + Mini-Game trigger
  - 🗑 **Trash** (gray): -1 life

### Mini-Game
When you catch a gold coin:
1. Screen transitions to mini-game mode
2. Red target flies around the screen
3. Tap it as many times as possible in 5 seconds
4. Each hit: +10 points
5. Return to main game automatically

### Objective
- Survive as long as possible
- Collect coins to increase score
- Unlock achievements at score milestones (100, 500, 1000, 5000)

## 🏗 Architecture

### Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Build System**: Gradle 8.4
- **Min SDK**: 24 | Target SDK: 34
- **Package**: com.example.catchfalling

### Project Structure
```
app/src/main/
├── java/com/example/catchfalling/
│   ├── MainActivity.kt               # App entry point
│   ├── data/                         # Game data models
│   │   ├── GameState.kt
│   │   ├── FallingObject.kt
│   │   ├── Achievement.kt
│   │   └── SoundSettings.kt
│   ├── viewmodel/                    # State management
│   │   ├── GameViewModel.kt
│   │   ├── SettingsViewModel.kt
│   │   └── AchievementViewModel.kt
│   ├── ui/
│   │   ├── screen/                   # UI screens
│   │   │   ├── MenuScreen.kt
│   │   │   ├── GameScreen.kt
│   │   │   ├── SettingsScreen.kt
│   │   │   ├── AchievementsScreen.kt
│   │   │   ├── WinScreen.kt
│   │   │   └── GameOverScreen.kt
│   │   └── theme/                    # Theme configuration
│   │       ├── Color.kt
│   │       └── Theme.kt
│   └── navigation/
│       └── AppNavGraph.kt            # Navigation logic
├── res/
│   ├── drawable/                     # 38 PNG images
│   │   ├── bg_*.png                  # Backgrounds (1080x1920)
│   │   ├── btn_*.png                 # Buttons
│   │   ├── icon_*.png                # Icons
│   │   ├── player.png                # Game objects
│   │   ├── coin.png
│   │   ├── gold_coin.png
│   │   ├── trash.png
│   │   ├── mini_target.png
│   │   └── achievement_*.png         # Achievement blocks
│   └── values/
│       ├── strings.xml
│       └── themes.xml
└── AndroidManifest.xml
```

## 🎨 Visual Design

### All Image-Based UI
- **Zero Canvas Drawing** for static elements
- Every screen has a full-size background PNG (1080×1920)
- All buttons and UI elements are pre-rendered images
- Uses `ContentScale.FillBounds` for responsive scaling
- Supports all screen orientations (sensor-based)

### Generated Assets
- 7 background images
- 8 menu buttons (280×100 or 200×80)
- 4 toggle button pairs (on/off)
- 5 game object images
- 8 achievement blocks (tier 1-4, locked/unlocked)
- 5 UI icons

## 🚀 How to Build

### Prerequisites
- Android SDK (API 34+)
- JDK 11+
- Gradle 8.4 (included via wrapper)

### Setup
1. Clone/navigate to the project
2. Update `local.properties` with your Android SDK path:
   ```properties
   sdk.dir=/path/to/android/sdk
   ```

### Build
```bash
# Debug APK
./gradlew assembleDebug

# Release APK (with ProGuard)
./gradlew assembleRelease

# Run tests
./gradlew test

# Full build with checks
./gradlew build
```

## 🎮 How to Play

1. **Start Game**: Tap "PLAY" button on menu
2. **Move**: Swipe left/right to control player
3. **Catch Objects**: Position player to catch falling items
4. **Avoid Trash**: Don't let bad items hit the ground (or lose lives)
5. **Mini-Game**: When you catch gold coin, tap the red target rapidly
6. **Continue**: Game ends when lives reach 0
7. **Achievements**: Unlock by reaching score milestones

## ⚙️ Settings

- **SFX Toggle**: Enable/disable sound effects
- **Music Toggle**: Enable/disable background music
- **Sound settings persist** across sessions

## 🏆 Achievements

Unlock by reaching score milestones:
- **Tier 1**: 100 points (Gold)
- **Tier 2**: 500 points (Silver)
- **Tier 3**: 1000 points (Bronze)
- **Tier 4**: 5000 points (Platinum)

## 📝 Notes

- Game automatically adapts to all screen sizes
- All animations are smooth (60 FPS target)
- Navigation preserves app state properly
- Back button works correctly on all screens
- Sound system ready for implementation (hooks in place)

## 🔧 Future Enhancements

- [ ] Actual audio implementation (SoundPool)
- [ ] Difficulty levels
- [ ] Leaderboard with high scores
- [ ] Power-ups (shield, slow-motion, etc.)
- [ ] Multiple game modes
- [ ] Particle effects for coin collection
- [ ] Player customization
