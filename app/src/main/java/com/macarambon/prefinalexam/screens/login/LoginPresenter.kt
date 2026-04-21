package com.macarambon.prefinalexam.screens.login

class LoginPresenter(private var view: LoginContract.View?, private val model: LoginModel) : LoginContract.Presenter {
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