package com.example.drivematch.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class UserApi(
    private val client: HttpClient,
    private val baseUrl: String
) {

    /**
     * Получение профиля пользователя
     */
    suspend fun getUser(): UserDto = client.get("$baseUrl/profile").body()

    /**
     * Обновление профиля пользователя
     */
    suspend fun updateUser(dto: UserDto): UserDto =
        client.post("$baseUrl/profile") {
            contentType(ContentType.Application.Json)
            setBody(dto)
        }.body()

    /**
     * Пополнение баланса на указанную сумму
     */
    suspend fun topUp(amount: Int): UserDto =
        client.post("$baseUrl/profile/balance/top-up") {
            contentType(ContentType.Application.Json)
            setBody(TopUpRequestDto(amount))
        }.body()
}