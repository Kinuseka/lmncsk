package com.macarambon.prefinalexam.screens.login

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.macarambon.prefinalexam.R

class LoginActivity: Activity(), LoginContract.View {
    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        setContentView(R.layout.activity_login)
        val edittextUsername = findViewById<EditText>(R.id.usernameEdittext)
        val edittextPassword = findViewById<EditText>(R.id.passwordEdittext)
        val buttonLogin = findViewById<Button>(R.id.loginButton)

        val presenter = LoginPresenter(this)

        buttonLogin.setOnClickListener {
            val username = edittextUsername.text.toString()
            val password = edittextPassword.text.toString()
            presenter.onLoginClicked(username, password)
        }


    }

    override fun showError(message: String) {
        Toast.makeText(this, "Login Failed! $message", Toast.LENGTH_SHORT).show()
    }

    override fun showSuccess(message: String) {
        Toast.makeText(this, "Login Successful: $message", Toast.LENGTH_SHORT).show()
    }
}