package com.example.drivematch.model

data class RentalItem(

    /**
     * Данные об аренде
     */
    val rental: Rental,

    /**
     * Арендованный автомобиль
     */
    val car: Car
)