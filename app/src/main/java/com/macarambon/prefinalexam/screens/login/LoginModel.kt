package com.macarambon.prefinalexam.screens.login

import com.macarambon.prefinalexam.app.prefinalExam
import com.macarambon.prefinalexam.data.models.User

class LoginModel(private val app: prefinalExam) {
    private val userInfo = app.user

    fun authenticate(username: String, password: String): User? {
        return if (userInfo.username == username && userInfo.password == password) userInfo else null
    }
}