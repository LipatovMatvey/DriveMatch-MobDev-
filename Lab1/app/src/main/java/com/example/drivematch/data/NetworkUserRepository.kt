package com.example.drivematch.data

import com.example.drivematch.dao.UserDao
import com.example.drivematch.data.remote.UserApi
import com.example.drivematch.data.remote.toDto
import com.example.drivematch.data.remote.toModel
import com.example.drivematch.entity.toEntity
import com.example.drivematch.entity.toModel
import com.example.drivematch.model.User
import kotlin.coroutines.cancellation.CancellationException

class NetworkUserRepository(
    private val api: UserApi,
    private val userDao: UserDao
) : UserRepository {

    override suspend fun getUser(): User =
        try {
            api.getUser().toModel().also { userDao.upsertUser(it.toEntity()) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            userDao.getCurrentUser()?.toModel() ?: throw e
        }

    override suspend fun updateUser(user: User): User =
        api.updateUser(user.toDto()).toModel().also { userDao.upsertUser(it.toEntity()) }

    override suspend fun topUp(amount: Int): User =
        api.topUp(amount).toModel().also { userDao.upsertUser(it.toEntity()) }
}