package com.example.drivematch.data

import com.example.drivematch.model.Car
import kotlinx.coroutines.flow.Flow

interface CarRepository {

    /**
     * Поток со списком автомобилей
     */
    fun getCars(): Flow<List<Car>>

    /**
     * Обновление списка автомобилей
     */
    suspend fun refreshCars()
}