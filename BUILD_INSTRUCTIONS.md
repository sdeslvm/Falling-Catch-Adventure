# 🔨 Build Instructions for Catch Falling

## Prerequisites

### 1. Java Development Kit (JDK)
- **Required**: Java 11 or higher
- **Check**: `java -version`
- **Install**:
  - macOS: `brew install openjdk@11`
  - Windows/Linux: Download from [java.com](https://java.com)

### 2. Android SDK
- **Required**: SDK API 34+
- **Path**: Usually `/Users/username/Library/Android/sdk` (macOS)
- **Install**: Download Android Studio or SDK Command Line Tools

### 3. Gradle (Optional)
- The project uses Gradle wrapper (`gradlew`), so you don't need to install Gradle
- If you have Gradle installed: `gradle --version` should show 8.4 or compatible

## Setup Steps

### Step 1: Verify Java Installation
```bash
java -version
# Output should show: openjdk version "11.0.x" or higher
# or
# java version "1.8.0_xxx" (8 is minimum but 11 is recommended)
```

If Java is not installed:
```bash
# macOS with Homebrew
brew install openjdk@11

# Then set JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 11)
```

### Step 2: Install Android SDK
**Option A: Android Studio**
1. Download [Android Studio](https://developer.android.com/studio)
2. Install and run
3. Go to: Settings → Appearance & Behavior → System Settings → Android SDK
4. Ensure "API 34" is installed
5. Note the SDK location (usually shows in settings)

**Option B: Command Line Tools Only**
```bash
# Download from https://developer.android.com/studio/command-line/sdkmanager
# Install tools
sdkmanager "platforms;android-34"
sdkmanager "build-tools;34.0.0"
```

### Step 3: Configure local.properties
Edit `local.properties` in project root:

**macOS:**
```properties
sdk.dir=/Users/YOUR_USERNAME/Library/Android/sdk
```

**Windows:**
```properties
sdk.dir=C:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\sdk
```

**Linux:**
```properties
sdk.dir=/home/YOUR_USERNAME/Android/Sdk
```

Replace `YOUR_USERNAME` with your actual username.

### Step 4: Verify Gradle Wrapper
```bash
ls -l gradlew
# Output should show: -rwxr-xr-x (executable)

# If not executable:
chmod +x gradlew
```

## Building the Project

### Option 1: Debug APK (Recommended for Testing)
```bash
./gradlew assembleDebug
```

**Output location:**
```
app/build/outputs/apk/debug/app-debug.apk
```

**What to expect:**
```
...
BUILD SUCCESSFUL in 45s
86 actionable tasks: 86 executed
```

### Option 2: Full Build (Debug + Tests)
```bash
./gradlew build
```

### Option 3: Release APK (For Production)
```bash
./gradlew assembleRelease
```

**Note:** Release build requires keystore signing (optional setup)

## Installing on Device/Emulator

### Prerequisites
- Connected Android device (USB debugging enabled)
- OR Android Emulator running

### Install Debug APK
```bash
# Automatic install
./gradlew installDebug

# OR manual install
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Launch App
```bash
# Automatic launch
./gradlew installDebug
adb shell am start -n com.example.catchfalling/.MainActivity

# OR manual launch
adb shell am start -n com.example.catchfalling/.MainActivity
```

## Troubleshooting

### Error: "SDK location not found"
**Solution:**
```bash
# Verify SDK path
ls ~/Library/Android/sdk

# Update local.properties with correct path
echo "sdk.dir=$(find ~ -name 'android-sdk-macosx' -o -name 'sdk' | head -1)" >> local.properties
```

### Error: "Unable to find a matching variant"
**Solution:** Ensure Android SDK 34 is installed
```bash
sdkmanager "platforms;android-34"
sdkmanager "build-tools;34.0.0"
```

### Error: "Gradle daemon process terminated"
**Solution:** Clear Gradle cache
```bash
./gradlew clean
rm -rf ~/.gradle/wrapper
./gradlew build
```

### Error: "Unrecognized VM option 'MaxPermSize=512m'"
**Solution:** You're using Java 21+ (not compatible). Use Java 11:
```bash
# Set Java 11 explicitly
export JAVA_HOME=$(/usr/libexec/java_home -v 11)
./gradlew build
```

### Build is very slow (first time)
This is normal! Gradle downloads dependencies:
- First build: 2-5 minutes (downloads 500MB+ dependencies)
- Subsequent builds: 30-60 seconds
- Use `./gradlew build --offline` after first successful build for faster builds

## Development Workflow

### Fast Iterative Development
```bash
# Clean build (remove all artifacts)
./gradlew clean

# Build and install in one command
./gradlew installDebug

# Watch for changes (requires Live Editing)
./gradlew build -w  # Watch mode (not typical for Android)
```

### Useful Commands

```bash
# Check dependencies
./gradlew dependencies

# Run specific task
./gradlew assembleDebug --info

# Skip tests (faster)
./gradlew build -x test

# Verbose output (for debugging)
./gradlew build -d

# Cancel daemon (if stuck)
./gradlew --stop
```

## IDE Integration (Android Studio)

### Import Project
1. Open Android Studio
2. File → Open
3. Select project root folder
4. Click OK (let Gradle sync)
5. Wait for build to complete

### Build from IDE
- Menu: Build → Make Project
- Or: Cmd+B (macOS) / Ctrl+B (Windows/Linux)

### Run on Device
1. Connect device with USB
2. Click "Run" (green play button)
3. Select device
4. App launches automatically

## APK Details

**Debug APK Size:** ~3-4 MB
**Release APK Size:** ~2-3 MB (with ProGuard)

**App Info:**
- Package: `com.example.catchfalling`
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Version: 1.0

## Next Steps

1. ✅ Build successfully
2. ✅ Install on device
3. ✅ Test gameplay
4. ✅ (Optional) Add audio implementation
5. ✅ (Optional) Submit to Play Store

## Support

If you encounter issues:
1. Check Java version: `java -version`
2. Verify SDK path in `local.properties`
3. Clear cache: `./gradlew clean`
4. Check Android SDK is installed: `~/Library/Android/sdk/` (macOS)
5. Read full build output: `./gradlew build --info`

---

**Last Updated:** 2026-03-11
**Project:** Catch Falling v1.0
**Gradle:** 8.4
**Java:** 11+
**Android SDK:** 34
