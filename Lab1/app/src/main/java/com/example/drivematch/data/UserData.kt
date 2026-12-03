package com.example.drivematch.data

import com.example.drivematch.model.User

val sampleUser1 = User(
    id = 1,
    fullName = "Иванов Иван Иванович",
    birthDate = "15.03.1995",
    city = "Москва",
    licenseCategories = listOf("B", "B1"),
    licenseNumber = "99 12 345678",
    licenseValidUntil = "20.06.2032",
    balance = 0
)