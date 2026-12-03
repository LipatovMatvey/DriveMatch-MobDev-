package com.example.drivematch.data.remote

import com.example.drivematch.model.User
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val fullName: String,
    val birthDate: String,
    val city: String,
    val licenseCategories: List<String>,
    val licenseNumber: String,
    val licenseValidUntil: String,
    val balance: Int = 0
)

@Serializable
data class TopUpRequestDto(val amount: Int)

fun UserDto.toModel(): User = User(
    id = id,
    fullName = fullName,
    birthDate = birthDate,
    city = city,
    licenseCategories = licenseCategories,
    licenseNumber = licenseNumber,
    licenseValidUntil = licenseValidUntil,
    balance = balance
)

fun User.toDto(): UserDto = UserDto(
    id = id,
    fullName = fullName,
    birthDate = birthDate,
    city = city,
    licenseCategories = licenseCategories,
    licenseNumber = licenseNumber,
    licenseValidUntil = licenseValidUntil,
    balance = balance
)