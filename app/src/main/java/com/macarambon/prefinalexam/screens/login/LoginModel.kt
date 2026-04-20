package com.macarambon.prefinalexam.screens.login

import com.macarambon.prefinalexam.data.models.User

class LoginModel {
    private val userInfo = User("1", "Test", "Yes")

    fun authenticate(username: String, password: String): User? {
        return if (userInfo.username == username && userInfo.password == password) userInfo else null
    }
}