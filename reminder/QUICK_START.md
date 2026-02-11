# Quick Start Guide

## Building and Running the Reminder App

### Method 1: Using Android Studio (Recommended)

1. **Open the Project**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to `/workspaces/reminder/reminder`
   - Click "OK"

2. **Sync Project**
   - Wait for Gradle sync to complete automatically
   - If it doesn't start, click "Sync Project with Gradle Files" in the toolbar

3. **Run the App**
   - Connect an Android device via USB (with USB debugging enabled)
   - Or start an Android emulator (API 26+)
   - Click the "Run" button (green play icon)
   - Select your device/emulator
   - Wait for the app to build and install

### Method 2: Using Command Line

1. **Navigate to Project Directory**
   ```bash
   cd /workspaces/reminder/reminder
   ```

2. **Make Gradle Wrapper Executable (Linux/Mac)**
   ```bash
   chmod +x gradlew
   ```

3. **Build the App**
   ```bash
   ./gradlew build
   ```

4. **Install on Connected Device**
   ```bash
   ./gradlew installDebug
   ```

### Method 3: Generate APK

1. **Debug APK**
   ```bash
   cd /workspaces/reminder/reminder
   ./gradlew assembleDebug
   ```
   APK location: `app/build/outputs/apk/debug/app-debug.apk`

2. **Release APK (unsigned)**
   ```bash
   ./gradlew assembleRelease
   ```
   APK location: `app/build/outputs/apk/release/app-release-unsigned.apk`

3. **Install APK on Device**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## Troubleshooting

### Gradle Sync Issues

If Gradle sync fails:
1. Check internet connection (Gradle downloads dependencies)
2. Update Gradle wrapper: `./gradlew wrapper --gradle-version 8.2`
3. Clean and rebuild: `./gradlew clean build`
4. Invalidate caches in Android Studio: File → Invalidate Caches → Restart

### Build Errors

**"SDK location not found"**
- Create `local.properties` in the project root:
  ```properties
  sdk.dir=/path/to/your/Android/Sdk
  ```

**"Unsupported Java version"**
- Ensure JDK 17 is installed
- Set JAVA_HOME environment variable
- In Android Studio: File → Project Structure → SDK Location → JDK location

**"Gradle daemon disappeared unexpectedly"**
- Increase heap size in `gradle.properties`:
  ```properties
  org.gradle.jvmargs=-Xmx4096m
  ```

### Runtime Issues

**App crashes on launch**
- Check Android version (minimum API 26 / Android 8.0)
- Clear app data: Settings → Apps → Reminder → Storage → Clear data
- Reinstall the app

**Notifications not working**
- Grant notification permission: Settings → Apps → Reminder → Permissions
- Check Do Not Disturb settings

## Device Requirements

- **Minimum**: Android 8.0 (API 26)
- **Recommended**: Android 11+ (API 30+) for best experience
- **Storage**: ~50MB
- **RAM**: 2GB+ recommended

## First Run

On first launch:
1. Grant notification permission when prompted (Android 13+)
2. The app will create a local database
3. Start by tapping the "+" button to create your first task
4. Explore categories to organize your tasks
5. Set reminders for important tasks

## Testing the App

### Create a Test Task
1. Tap the floating "+" button
2. Enter "Test Task" as title
3. Select "High" priority
4. Set a due date for tomorrow
5. Set a reminder for 5 minutes from now
6. Tap "Save"

### Expected Behavior
- Task appears in the list with red high-priority indicator
- Task shows up in "Today" or "Upcoming" filter
- After 5 minutes, you'll receive a notification
- Tap the checkbox to mark complete (smooth animation)
- Swipe to delete

## Directory Structure

```
reminder/
├── app/
│   ├── src/main/
│   │   ├── java/com/soumith/reminder/  # Source code
│   │   ├── res/                          # Resources
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/                               # Gradle wrapper
├── build.gradle.kts                      # Root build file
├── settings.gradle.kts
└── README.md
```

## Next Steps

After successfully running the app:
1. Explore all screens using bottom navigation
2. Create multiple tasks with different priorities
3. Organize tasks into categories
4. Test the calendar view
5. Check settings for additional options

## Getting Help

If you encounter issues:
1. Check the main [README.md](README.md) for detailed documentation
2. Review error messages in Android Studio's Logcat
3. Verify all prerequisites are installed
4. Try a clean rebuild: `./gradlew clean build`

## Performance Tips

For faster builds:
- Enable parallel execution in `gradle.properties`
- Use incremental builds
- Keep Android Studio updated
- Use SSD for better I/O performance
- Close other resource-intensive applications

Enjoy using the Reminder app! 🎉
