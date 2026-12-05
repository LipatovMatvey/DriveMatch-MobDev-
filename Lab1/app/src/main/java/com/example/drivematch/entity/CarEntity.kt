package com.example.drivematch.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.example.drivematch.model.Car
import com.example.drivematch.model.CarColor
import com.example.drivematch.model.DriveType
import com.example.drivematch.model.FuelType
import com.example.drivematch.model.TransmissionType

@Entity(tableName = "cars")
data class CarEntity(
    @PrimaryKey val uid: Int,
    @ColumnInfo(name = "brand") val brand: String,
    @ColumnInfo(name = "model") val model: String,
    @ColumnInfo(name = "pricePerHour") val pricePerHour: Int,
    @ColumnInfo(name="photos") val photos: List<String>,
    @ColumnInfo(name="horsepower") val horsepower: Int,
    @ColumnInfo(name="engineVolume") val engineVolume : Double,
    @ColumnInfo(name="driveType") val driveType : DriveType,
    @ColumnInfo(name="fuelType") val fuelType : FuelType,
    @ColumnInfo(name = "transmissionType") val transmissionType : TransmissionType,
    @ColumnInfo(name = "color") val color : CarColor,
    @ColumnInfo(name = "year") val year : Int

)

fun CarEntity.toModel(): Car = Car(
    id = uid,
    brand = brand,
    model = model,
    pricePerHour = pricePerHour,
    photos = photos,
    horsepower = horsepower,
    engineVolume = engineVolume,
    driveType = driveType,
    fuelType = fuelType,
    transmissionType = transmissionType,
    color = color,
    year = year
)

fun Car.toEntity(): CarEntity = CarEntity(
    uid = id,
    brand = brand,
    model = model,
    pricePerHour = pricePerHour,
    photos = photos,
    horsepower = horsepower,
    engineVolume = engineVolume,
    driveType = driveType,
    fuelType = fuelType,
    transmissionType = transmissionType,
    color = color,
    year = year
)