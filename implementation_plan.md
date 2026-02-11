ANDROID REMINDER APP – SIMPLE MINIMAL DARK THEME IMPLEMENTATION PLAN

PROJECT OVERVIEW
- Platform: Android
- Language: Kotlin
- Type: Local Reminder / To-Do App
- Internet: Not required
- Database: Room (SQLite)
- Scheduler: AlarmManager
- Notifications: Local Notifications
- Theme: Dark, minimal, modern

CORE FEATURES (MVP)
1. Add reminder/task
2. Select date & time
3. Save reminder locally
4. Trigger notification at exact time
5. Mark task as completed (checkbox)
6. Delete task
7. Minimal dark-themed UI

APP STRUCTURE

com.yourapp.reminder
|
|-- data
|   |-- ReminderEntity
|   |-- ReminderDao
|   |-- AppDatabase
|
|-- ui
|   |-- MainActivity
|   |-- AddReminderActivity
|
|-- receiver
|   |-- ReminderReceiver
|
|-- utils
|   |-- NotificationHelper

DATABASE DESIGN (Room)

ReminderEntity Fields:
- id (Primary Key, AutoGenerate)
- title (String)
- description (String, optional)
- timeInMillis (Long)
- isCompleted (Boolean)

DAO FUNCTIONS
- insertReminder(reminder)
- deleteReminder(reminder)
- updateReminder(reminder)
- getAllReminders()


UI DESIGN – MINIMAL & DARK THEME

MainActivity Layout:
- Dark background
- RecyclerView to display all reminders
- Each item layout (horizontal LinearLayout):
    [Checkbox] [Task Title] [Time & Date aligned to right]
- Checkbox: mark as completed
- Task Title: simple TextView
- Time & Date: aligned to right using ConstraintLayout or LinearLayout with weight
- FloatingActionButton (bottom-right) to add a new task

AddReminderActivity Layout:
- Dark background
- EditText: Task title (mandatory)
- EditText: Description (optional)
- DatePicker
- TimePicker
- Save Button (floating or bottom)
- On Save:
    - Validate title
    - Convert date + time → milliseconds
    - Save to Room
    - Schedule alarm via AlarmManager

STEPS TO IMPLEMENT

STEP 1 – PROJECT SETUP
- New Android project (Empty Activity)
- Language: Kotlin
- Min SDK: 24
- Add Room, Lifecycle, ViewBinding dependencies
- Enable Dark Theme in styles.xml (Theme.Material3.DayNight.DarkActionBar)
- Use minimal fonts & spacing

STEP 2 – CREATE ROOM DATABASE
- ReminderEntity
- ReminderDao
- AppDatabase
- Initialize database in Application class

STEP 3 – BUILD UI

MainActivity:
- RecyclerView with adapter
- Item layout:
    [Checkbox] [Task Title] [Date & Time aligned right]
- Checkbox toggles isCompleted
- Delete swipe option (optional)

AddReminderActivity:
- EditText: title
- EditText: description
- DatePicker
- TimePicker
- Save button → saves to DB + schedules alarm

STEP 4 – SCHEDULE REMINDER

Use AlarmManager:
- Get system AlarmManager
- Create Intent → ReminderReceiver
- Put reminder ID in intent
- Create PendingIntent
- Use setExactAndAllowWhileIdle(timeInMillis)

STEP 5 – CREATE BROADCAST RECEIVER

ReminderReceiver:
- Triggered when alarm fires
- Extract reminder ID
- Build and show notification using NotificationManager

STEP 6 – CREATE NOTIFICATION HELPER

- Create Notification Channel (Android 8+)
- Build notification with:
    - Task title
    - Description (optional)
    - Small icon
    - Auto cancel enabled
- Use reminder ID as notification ID

STEP 7 – DELETE TASK

- Cancel pending alarm
- Remove task from Room database

STEP 8 – MARK AS COMPLETED

- Checkbox toggles isCompleted
- Cancel scheduled alarm if not triggered

STEP 9 – HANDLE DEVICE REBOOT (OPTIONAL BUT RECOMMENDED)

- BootReceiver → listen to BOOT_COMPLETED
- Reschedule all pending reminders

EDGE CASES
- Empty title → prevent saving
- Past date/time → prevent saving
- Duplicate alarms → avoid
- Unique PendingIntent per reminder ID

TESTING CHECKLIST
- Reminder after 1 minute
- Multiple reminders
- App closed / phone locked
- Delete before time
- Mark complete before time
- Restart phone

FINAL WORKFLOW

User opens app → sees dark-themed minimal list:
[Checkbox] [Task Title] [Time & Date right-aligned]
↓
User adds task → saves in Room → schedules alarm
↓
Alarm triggers → BroadcastReceiver → Notification shown
↓
User marks task complete or deletes task


