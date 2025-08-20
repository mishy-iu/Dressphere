package com.mitchelle.dressphere.repository

import com.mitchelle.dressphere.data.UserDao
import com.mitchelle.dressphere.model.User


class UserRepository(private val userDao: UserDao) {
    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.loginUser(email, password)
    }
}