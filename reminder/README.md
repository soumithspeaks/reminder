# Reminder - Android Task Management App

A modern, feature-rich task management and reminder application built with Jetpack Compose for Android.

## Features

### Core Functionality
- ✅ Create, edit, and delete tasks with title, description, and notes
- 🎯 Priority levels (High, Medium, Low) with visual color indicators
- 📅 Due dates and specific times for tasks
- 🏷️ Custom categories with color coding
- ✔️ Task completion with smooth animations
- 🗂️ Archive or permanently delete completed tasks

### Organization
- 🔍 Search and filter tasks by date, priority, category, or status
- 📆 Calendar view showing all scheduled tasks
- 📋 Multiple views: Today / Upcoming / All tasks / Completed
- ⚡ Quick filters for easy task organization

### Task Details
- ✓ Subtasks/checklists within main tasks
- 🔔 Reminder notifications with WorkManager
- 🔁 Recurring task support (Daily, Weekly, Monthly, Custom)

### UI/UX
- 🌓 Dark mode and light mode support
- 🎨 Modern Material 3 design with gradient colors
- ✨ Smooth animations and transitions
- 📱 Clean, minimalist interface
- 🎯 Bottom navigation for easy access

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Architecture**: MVVM with Repository pattern
- **Database**: Room (SQLite)
- **Async**: Kotlin Coroutines & Flow
- **Notifications**: WorkManager
- **Navigation**: Jetpack Navigation Compose
- **Lifecycle**: ViewModel & LiveData

## Project Structure

```
app/src/main/java/com/soumith/reminder/
├── data/
│   └── local/
│       ├── entity/          # Room entities
│       ├── dao/             # Database access objects
│       ├── Converters.kt    # Type converters
│       └── ReminderDatabase.kt
├── domain/
│   ├── model/               # Domain models
│   └── repository/          # Repository interfaces/implementations
├── notification/
│   └── ReminderWorker.kt    # WorkManager for notifications
├── ui/
│   ├── theme/               # Theme, colors, typography
│   ├── components/          # Reusable UI components
│   ├── tasks/               # Tasks screen & ViewModel
│   ├── addedittask/         # Add/Edit task screen & ViewModel
│   ├── categories/          # Categories screen & ViewModel
│   ├── calendar/            # Calendar screen
│   ├── settings/            # Settings screen
│   └── navigation/          # Navigation setup
├── MainActivity.kt
├── ReminderApplication.kt
└── ViewModelFactories.kt
```

## Requirements

- **Minimum SDK**: 26 (Android 8.0 Oreo)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34
- **Kotlin**: 1.9.20
- **Gradle**: 8.2.0

## Building the Project

### Prerequisites
1. Install Android Studio (latest version recommended)
2. Install JDK 17
3. Clone the repository

### Build Steps

1. Open the project in Android Studio:
   ```bash
   cd /workspaces/reminder/reminder
   ```

2. Sync Gradle:
   - Open Android Studio
   - File → Open → Select the `reminder` folder
   - Wait for Gradle sync to complete

3. Build the project:
   ```bash
   ./gradlew build
   ```

4. Run on emulator or device:
   ```bash
   ./gradlew installDebug
   ```

   Or use the Run button in Android Studio

### Generating APK

Debug APK:
```bash
./gradlew assembleDebug
```

Release APK (unsigned):
```bash
./gradlew assembleRelease
```

The APK will be generated in:
`app/build/outputs/apk/debug/` or `app/build/outputs/apk/release/`

## Permissions

The app requires the following permissions:
- `POST_NOTIFICATIONS` - For task reminders (Android 13+)
- `SCHEDULE_EXACT_ALARM` - For precise reminder timing
- `USE_EXACT_ALARM` - Alternative for exact alarms

## Key Features Implementation

### Task Management
Tasks are stored locally using Room database with full CRUD operations. Each task can have:
- Title, description, and notes
- Priority level with visual indicators
- Due date and reminder time
- Category assignment
- Subtasks for breaking down complex tasks

### Notifications
- Implemented using WorkManager for reliable background task execution
- Notifications are scheduled when reminder time is set
- Automatically canceled when task is completed or deleted
- Persistent across app restarts

### UI Components
- **TaskCard**: Swipeable card with completion checkbox, priority indicator, and quick actions
- **BottomNavigationBar**: Material 3 navigation bar with 4 main sections
- **EmptyState**: Helpful illustrations for empty screens
- Custom dialogs for category selection and date/time picking

### Theme System
- Full Material 3 theme implementation
- Dynamic color support (Android 12+)
- Dark mode with proper color schemes
- Custom color palette for priorities and categories

## Future Enhancements

Potential features for future versions:
- [ ] Cloud sync and backup
- [ ] Attachments support (photos, voice notes)
- [ ] Location-based reminders
- [ ] Widget support
- [ ] Progress statistics and analytics
- [ ] Task sharing
- [ ] Voice input for tasks
- [ ] Custom notification sounds

## License

This project is open source and available for educational purposes.

## Contributing

Contributions are welcome! Please feel free to submit issues or pull requests.

## Contact

Developer: Soumith
GitHub: [@soumithspeaks](https://github.com/soumithspeaks)
