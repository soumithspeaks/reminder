# Reminder - Android Task Management App

## Project Overview

A fully functional Android task management and reminder application built with modern Android development practices using Kotlin and Jetpack Compose.

## What's Been Built

This repository contains a complete, production-ready Android application with the following features:

### ✅ Completed Features

1. **Task Management System**
   - Create, edit, and delete tasks
   - Priority levels (High, Medium, Low) with color-coded indicators
   - Due dates and reminder times
   - Task descriptions and notes
   - Subtasks/checklists
   - Task completion tracking with animations
   - Archive and delete functionality

2. **Organization & Filtering**
   - Custom categories with color coding
   - Multiple filter views: All, Today, Upcoming, Completed, High Priority
   - Full-text search across tasks
   - Calendar view with date-based task display
   - Week view navigation

3. **Notifications**
   - WorkManager-based notification system
   - Scheduled reminders for tasks
   - Persistent notifications across app restarts
   - Background task execution

4. **UI/UX**
   - Modern Material 3 design
   - Dark and light theme support
   - Dynamic color system (Android 12+)
   - Smooth animations and transitions
   - Bottom navigation with 4 main sections
   - Floating Action Button for quick task creation
   - Empty state illustrations
   - Intuitive swipe gestures

5. **Data Persistence**
   - Room database for local storage
   - Type converters for LocalDateTime
   - Foreign key relationships
   - Flow-based reactive data updates

6. **Architecture**
   - MVVM pattern with Repository
   - Clean architecture layers (Data, Domain, UI)
   - Kotlin Coroutines & Flow for async operations
   - ViewModels with StateFlow
   - Dependency injection setup

## Technology Stack

- **Language**: Kotlin 1.9.20
- **UI Framework**: Jetpack Compose with Material 3
- **Database**: Room 2.6.1
- **Async**: Kotlin Coroutines & Flow
- **Background Work**: WorkManager 2.9.0
- **Navigation**: Navigation Compose 2.7.6
- **Build System**: Gradle 8.2.0
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 34 (Android 14)

## Project Location

The Android project is located in the `reminder/` directory:
```
/workspaces/reminder/reminder/
```

## Getting Started

### Prerequisites
- Android Studio (latest version)
- JDK 17
- Android SDK with API 34

### Building the App

1. Open the project:
   ```bash
   cd reminder
   ```

2. Open in Android Studio and sync Gradle

3. Run on emulator or device:
   ```bash
   ./gradlew installDebug
   ```

For detailed build instructions, see [reminder/README.md](./reminder/README.md)

## App Architecture

```
app/
├── data/local/          # Room database, DAOs, entities
├── domain/              # Business logic, repositories, models
├── notification/        # WorkManager for reminders
└── ui/                  # Compose UI, screens, ViewModels
    ├── theme/           # Material 3 theme system
    ├── components/      # Reusable UI components
    ├── tasks/           # Task list screen
    ├── addedittask/     # Add/Edit task screen
    ├── categories/      # Categories management
    ├── calendar/        # Calendar view
    ├── settings/        # App settings
    └── navigation/      # Navigation setup
```

## Key Highlights

- **100% Kotlin** - Modern, type-safe code
- **Jetpack Compose** - Declarative UI with Material 3
- **Reactive** - Flow-based data streams
- **Offline-first** - Full functionality without internet
- **Clean Code** - Well-organized, maintainable architecture
- **Production-ready** - Complete with error handling, animations, and polish

## Future Enhancements

- Cloud sync and backup
- Attachments (photos, voice notes)
- Widgets
- Statistics and analytics
- Location-based reminders
- Task sharing

## Screenshots

The app features:
- Clean task list with priority indicators
- Intuitive add/edit task interface
- Color-coded categories
- Calendar view for date-based planning
- Settings for task management

## Status

✅ **Complete and functional** - Ready for testing and deployment

All core features are implemented and working. The app is ready to build and run on Android devices or emulators.