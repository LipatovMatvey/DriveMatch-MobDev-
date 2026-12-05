package com.example.drivematch.data

import com.example.drivematch.dao.CarDao
import com.example.drivematch.data.remote.CarApi
import com.example.drivematch.data.remote.toModel
import com.example.drivematch.entity.toEntity
import com.example.drivematch.entity.toModel
import com.example.drivematch.model.Car
import kotlin.coroutines.cancellation.CancellationException

class NetworkCarRepository(
    private val api: CarApi,
    private val baseUrl: String,
    private val carDao: CarDao
) : CarRepository {

    override suspend fun getCars(): List<Car> =
        try {
            val cars = api.getCars().map { it.toModel(baseUrl) }
            carDao.upsertAll(cars.map { it.toEntity() })
            cars
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val cached = carDao.getAll().map { it.toModel() }
            if (cached.isEmpty()) throw e
            cached
        }
}