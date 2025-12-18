package com.example.healthimcapp

import android.app.Application
import com.example.healthimcapp.data.AppDatabase

class HealthApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
}
