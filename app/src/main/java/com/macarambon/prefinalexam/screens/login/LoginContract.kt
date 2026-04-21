package com.macarambon.prefinalexam.screens.login

import com.macarambon.prefinalexam.data.models.UserInfo

interface LoginContract {
    interface View {
        fun showSuccess(message: String)
        fun showError(message: String)
    }
    interface Presenter {
        fun onLoginClicked(username: String, password: String)
    }

    interface Model {
        fun authenticate(username: String, password: String): UserInfo?
    }
}