package com.macarambon.prefinalexam.screens.login

import android.app.Activity
import android.os.Bundle
import com.macarambon.prefinalexam.R
import com.macarambon.prefinalexam.app.prefinalExam
import com.macarambon.prefinalexam.utils.Toast
import com.macarambon.prefinalexam.utils.getButton
import com.macarambon.prefinalexam.utils.getEdittext

class LoginActivity: Activity(), LoginContract.View {
    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        setContentView(R.layout.activity_login)
        val edittextUsername = getEdittext(R.id.usernameEdittext)
        val edittextPassword = getEdittext(R.id.passwordEdittext)
        val buttonLogin = getButton(R.id.loginButton)


        val app = application as prefinalExam
        val presenter = LoginPresenter(this, app)

        buttonLogin.setOnClickListener {
            val username = edittextUsername.text.toString()
            val password = edittextPassword.text.toString()
            presenter.onLoginClicked(username, password)
        }


    }

    override fun showError(message: String) {
        Toast("Login Failed! $message")
    }

    override fun showSuccess(message: String) {
        Toast("Login Successful: $message")
    }
}