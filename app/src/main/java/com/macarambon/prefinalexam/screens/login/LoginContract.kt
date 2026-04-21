package com.macarambon.prefinalexam.screens.login

interface LoginContract {
    interface View {
        fun showSuccess(message: String)
        fun showError(message: String)
    }
    interface Presenter {
        fun onLoginClicked(username: String, password: String)
    }
}