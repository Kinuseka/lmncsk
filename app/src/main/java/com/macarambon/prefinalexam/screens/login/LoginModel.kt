package com.macarambon.prefinalexam.screens.login

import com.macarambon.prefinalexam.app.prefinalExam
import com.macarambon.prefinalexam.data.models.UserInfo

class LoginModel(private val app: prefinalExam): LoginContract.Model{
    private val userInfo = app.userInfo

    override fun authenticate(username: String, password: String): UserInfo? {
        return if (userInfo.username == username && userInfo.password == password) userInfo else null
    }
}