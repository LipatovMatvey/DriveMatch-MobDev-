package com.example.drivematch.data

import com.example.drivematch.dao.RentalDao
import com.example.drivematch.data.remote.CreateRentalRequest
import com.example.drivematch.data.remote.RentalApi
import com.example.drivematch.data.remote.toModel
import com.example.drivematch.entity.toEntity
import com.example.drivematch.entity.toModel
import com.example.drivematch.model.Rental
import com.example.drivematch.model.RentalItem

class NetworkRentalRepository(
    private val api: RentalApi,
    private val rentalDao: RentalDao,
    private val carRepository: CarRepository
) : RentalRepository {

    // Списка аренд на сервере нет, источник данных здесь база
    override suspend fun getRentals(): List<Rental> =
        rentalDao.getAll().map { it.toModel() }

    override suspend fun createRental(carId: Int, hours: Int): Rental {
        val rental = api.createRental(CreateRentalRequest(carId, hours)).toModel()
        rentalDao.upsert(rental.toEntity())
        return rental
    }

    override suspend fun cancelRental(id: Int) {
        rentalDao.deleteById(id)
    }

    override suspend fun getRentalItems(): List<RentalItem> {
        val rentals = getRentals()
        if (rentals.isEmpty()) return emptyList()
        val carsById = carRepository.getCars().associateBy { it.id }
        return rentals
            .mapNotNull { rental ->
                carsById[rental.carId]?.let { car -> RentalItem(rental, car) }
            }
            .asReversed()
    }
}