package com.example.drivematch.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert
import com.example.drivematch.entity.CarEntity

@Dao
interface CarDao {
    @Query("SELECT * FROM cars")
    suspend fun getAll(): List<CarEntity>

    @Query("SELECT * FROM cars WHERE uid = :id")
    suspend fun getById(id: Int): CarEntity?

    @Upsert
    suspend fun upsertAll(cars: List<CarEntity>)
}