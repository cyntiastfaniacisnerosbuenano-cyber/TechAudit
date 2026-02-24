package com.abudsystem.techaudit

import android.app.Application
import com.abudsystem.techaudit.data.AuditDatabase

class TechAuditApp: Application() {
    val database by lazy { AuditDatabase.getDatabase(this) }
}