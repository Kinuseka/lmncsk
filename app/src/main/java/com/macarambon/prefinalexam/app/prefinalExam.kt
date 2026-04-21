package com.macarambon.prefinalexam.app

import android.app.Application
import com.macarambon.prefinalexam.data.models.UserInfo

class prefinalExam : Application() {
    val userInfo = UserInfo("1", "Test", "Test")
}
