package com.example.drivematch.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Upsert
import com.example.drivematch.entity.CarEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CarDao {
    @Query("SELECT * FROM cars")
    fun getAll(): Flow<List<CarEntity>>

    @Query("SELECT * FROM cars WHERE uid = :id")
    suspend fun getById(id: Int): CarEntity?

    @Upsert
    suspend fun upsertAll(cars: List<CarEntity>)

    @Query("DELETE FROM cars")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(cars: List<CarEntity>) {
        deleteAll()
        upsertAll(cars)
    }
}