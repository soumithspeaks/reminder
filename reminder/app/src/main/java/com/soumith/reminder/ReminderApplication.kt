package com.soumith.reminder

import android.app.Application
import com.soumith.reminder.data.local.ReminderDatabase

class ReminderApplication : Application() {
    val database: ReminderDatabase by lazy { ReminderDatabase.getDatabase(this) }
}
