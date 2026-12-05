package com.example.drivematch.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.example.drivematch.model.User

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val uid: Int,
    val fullName: String,
    val birthDate: String,
    val city: String,
    val licenseCategories: List<String>,
    val licenseNumber: String,
    val licenseValidUntil: String,
    val balance: Int
)

fun UserEntity.toModel(): User = User(
    id = uid,
    fullName = fullName,
    birthDate = birthDate,
    city = city,
    licenseCategories = licenseCategories,
    licenseNumber = licenseNumber,
    licenseValidUntil = licenseValidUntil,
    balance = balance
)

fun User.toEntity(): UserEntity = UserEntity(
    uid = id,
    fullName = fullName,
    birthDate = birthDate,
    city = city,
    licenseCategories = licenseCategories,
    licenseNumber = licenseNumber,
    licenseValidUntil = licenseValidUntil,
    balance = balance
)