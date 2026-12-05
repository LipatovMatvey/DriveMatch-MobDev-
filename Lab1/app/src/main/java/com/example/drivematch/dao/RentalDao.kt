package com.example.drivematch.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert
import com.example.drivematch.entity.RentalEntity

@Dao
interface RentalDao {
    @Query("SELECT * FROM rentals")
    suspend fun getAll(): List<RentalEntity>

    @Query("SELECT * FROM rentals WHERE id = :id")
    suspend fun getById(id: Int): RentalEntity?

    @Upsert
    suspend fun upsert(rental: RentalEntity)

    @Query("DELETE FROM rentals WHERE id = :id")
    suspend fun deleteById(id: Int)
}