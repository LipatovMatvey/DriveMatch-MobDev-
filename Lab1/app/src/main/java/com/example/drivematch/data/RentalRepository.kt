package com.example.drivematch.data

import com.example.drivematch.model.Rental
import com.example.drivematch.model.RentalItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

interface RentalRepository {

    /**
     * Получение списка всех арендованных автомобилей
     */
    fun getRentals(): Flow<List<Rental>>

    /**
     * Создание аренды
     */
    suspend fun createRental(carId: Int, hours: Int): Rental

    /**
     * Список аренд вместе с данными автомобилей
     */
    fun getRentalItems(): Flow<List<RentalItem>>

    /**
     * Отмена аренды по её идентификатору
     */
    suspend fun cancelRental(id: Int)

    /**
     * Обновление данных об автомобилях
     */
    suspend fun refreshCars()
}

object InMemoryRentalRepository : RentalRepository {
    private val rentals = MutableStateFlow<List<Rental>>(emptyList())

    override fun getRentals(): Flow<List<Rental>> = rentals

    override suspend fun createRental(carId: Int, hours: Int): Rental {
        val car = carsData.first {it.id == carId}
        val rental = Rental(
            id = (rentals.value.maxOfOrNull { it.id } ?: 0) + 1,
            carId = carId,
            hours = hours,
            totalPrice = car.priceFor(hours),
            startedAtMillis = System.currentTimeMillis()
        )
        rentals.update { it + rental }
        return rental
    }

    override fun getRentalItems(): Flow<List<RentalItem>> = rentals.map { list ->
        val carsById = carsData.associateBy { it.id }
        list.mapNotNull { rental -> carsById[rental.carId]?.let { RentalItem(rental, it) } }
            .asReversed()
    }

    override suspend fun cancelRental(id: Int) {
        rentals.update { list -> list.filterNot { it.id == id } }
    }

    override suspend fun refreshCars() = Unit
}