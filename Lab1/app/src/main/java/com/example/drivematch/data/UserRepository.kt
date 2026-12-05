package com.example.drivematch.data

import com.example.drivematch.model.User

interface UserRepository {

    /**
     * Получение пользователя
     */
    suspend fun getUser(): User

    /**
     * Обновление пользователя
     */
    suspend fun updateUser(user: User): User

    /**
     * Пополнение баланса
     */
    suspend fun topUp(amount: Int): User
}

