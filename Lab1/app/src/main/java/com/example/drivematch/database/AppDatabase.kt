package com.example.drivematch.database

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.drivematch.dao.CarDao
import com.example.drivematch.dao.RentalDao
import com.example.drivematch.dao.UserDao
import com.example.drivematch.entity.CarEntity
import com.example.drivematch.entity.RentalEntity
import com.example.drivematch.entity.UserEntity

@Database(entities = [UserEntity::class, CarEntity::class, RentalEntity::class], version = 1)
@ColumnTypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun carDao(): CarDao
    abstract fun rentalDao(): RentalDao
}