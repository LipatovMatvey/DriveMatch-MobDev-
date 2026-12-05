package com.example.drivematch.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.example.drivematch.model.Rental

@Entity(tableName = "rentals")
data class RentalEntity(
    @PrimaryKey val id: Int,
    val carId: Int,
    val hours: Int,
    val totalPrice: Int,
    val startedAtMillis: Long
)

fun RentalEntity.toModel(): Rental = Rental(
    id = id,
    carId = carId,
    hours = hours,
    totalPrice = totalPrice,
    startedAtMillis = startedAtMillis
)

fun Rental.toEntity(): RentalEntity = RentalEntity(
    id = id,
    carId = carId,
    hours = hours,
    totalPrice = totalPrice,
    startedAtMillis = startedAtMillis
)