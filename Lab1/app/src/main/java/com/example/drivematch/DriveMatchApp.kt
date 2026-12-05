package com.example.drivematch

import android.app.Application
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.drivematch.data.AppContainer
import com.example.drivematch.database.AppDatabase

class DriveMatchApp : Application() {
    val db: AppDatabase by lazy {
        Room.databaseBuilder<AppDatabase>(applicationContext, "driveMatch_db")
            .setDriver(AndroidSQLiteDriver())
            .build()
    }

    override fun onCreate() {
        super.onCreate()
        AppContainer.init(db)
    }
}