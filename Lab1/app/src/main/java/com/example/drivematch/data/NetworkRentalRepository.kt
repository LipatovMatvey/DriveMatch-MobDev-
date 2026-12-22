package com.example.drivematch.data

import com.example.drivematch.dao.RentalDao
import com.example.drivematch.data.remote.CreateRentalRequest
import com.example.drivematch.data.remote.RentalApi
import com.example.drivematch.data.remote.toModel
import com.example.drivematch.entity.toEntity
import com.example.drivematch.entity.toModel
import com.example.drivematch.model.Rental
import com.example.drivematch.model.RentalItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.combine

class NetworkRentalRepository(
    private val api: RentalApi,
    private val rentalDao: RentalDao,
    private val carRepository: CarRepository
) : RentalRepository {
    override fun getRentals(): Flow<List<Rental>> =
        rentalDao.getAll().map { entities -> entities.map { it.toModel() } }

    override suspend fun createRental(carId: Int, hours: Int): Rental {
        val rental = api.createRental(CreateRentalRequest(carId, hours)).toModel()
        rentalDao.upsert(rental.toEntity())
        return rental
    }

    override suspend fun cancelRental(id: Int) {
        rentalDao.deleteById(id)
    }

    override fun getRentalItems(): Flow<List<RentalItem>> =
        combine(getRentals(), carRepository.getCars()) { rentals, cars ->
            val carsById = cars.associateBy { it.id }
            rentals
                .mapNotNull { rental -> carsById[rental.carId]?.let { RentalItem(rental, it) } }
                .asReversed()
        }

    override suspend fun refreshCars() = carRepository.refreshCars()
}