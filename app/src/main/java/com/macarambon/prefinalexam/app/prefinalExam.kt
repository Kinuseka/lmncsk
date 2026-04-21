package com.macarambon.prefinalexam.app

import android.app.Application
import com.macarambon.prefinalexam.data.models.User

class prefinalExam : Application() {
    val user = User("1", "Test", "Test")
    override fun onCreate(){
        super.onCreate()
    }
}
