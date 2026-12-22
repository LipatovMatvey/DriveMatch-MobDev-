package com.example.drivematch.data

import com.example.drivematch.dao.CarDao
import com.example.drivematch.data.remote.CarApi
import com.example.drivematch.data.remote.toModel
import com.example.drivematch.entity.toEntity
import com.example.drivematch.entity.toModel
import com.example.drivematch.model.Car
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NetworkCarRepository(
    private val api: CarApi,
    private val baseUrl: String,
    private val carDao: CarDao
) : CarRepository {

    override fun getCars(): Flow<List<Car>> =
        carDao.getAll().map { entities -> entities.map { it.toModel() } }

    override suspend fun refreshCars() {
        val cars = api.getCars().map { it.toModel(baseUrl) }
        carDao.replaceAll(cars.map { it.toEntity() })
    }
}