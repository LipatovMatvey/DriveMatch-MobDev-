package com.example.drivematch.data

import com.example.drivematch.data.remote.BASE_URL
import com.example.drivematch.data.remote.CarApi
import com.example.drivematch.data.remote.RentalApi
import com.example.drivematch.data.remote.UserApi
import com.example.drivematch.data.remote.createHttpClient
import com.example.drivematch.database.AppDatabase

object AppContainer {

    private lateinit var database: AppDatabase

    fun init(database: AppDatabase) {
        this.database = database
    }
    private val httpClient by lazy { createHttpClient() }

    val carRepository: CarRepository by lazy {
        NetworkCarRepository(CarApi(httpClient, BASE_URL), BASE_URL, database.carDao())
    }

    val userRepository: UserRepository by lazy {
        NetworkUserRepository(UserApi(httpClient, BASE_URL), database.userDao())
    }

    val rentalRepository: RentalRepository by lazy {
        NetworkRentalRepository(
            RentalApi(httpClient, BASE_URL),
            database.rentalDao(),
            carRepository
        )
    }
}
