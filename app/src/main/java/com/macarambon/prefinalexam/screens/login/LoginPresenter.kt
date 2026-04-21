package com.macarambon.prefinalexam.screens.login

import com.macarambon.prefinalexam.app.prefinalExam

class LoginPresenter(private var view: LoginContract.View?, private val app: prefinalExam) : LoginContract.Presenter {

    private val model = LoginModel(app)
    override fun onLoginClicked(username: String, password: String){
        if (username.isNullOrEmpty() || password.isNullOrEmpty()){
            view?.showError("Username and Password must not be empty")
            return
        }
        val user = model.authenticate(username, password)
        if (user != null){
            view?.showSuccess("Login Successful!")
        } else {
            view?.showError("Invalid Username or Password.")
        }
    }

}