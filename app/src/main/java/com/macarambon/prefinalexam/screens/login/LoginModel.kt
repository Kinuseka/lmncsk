package com.macarambon.prefinalexam.screens.login

import com.macarambon.prefinalexam.app.PrefinalExam
import com.macarambon.prefinalexam.data.models.User

class LoginModel(private val app: PrefinalExam) {
    private val userInfo = app.user
    fun authenticate(username: String, password: String): User? {
        return if (userInfo.username == username && userInfo.password == password) userInfo else null
    }
}