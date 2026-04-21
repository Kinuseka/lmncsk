package com.macarambon.prefinalexam.utils

import android.app.Activity
import android.content.Context
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

fun Activity.Toast(message: String) = Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
fun Activity.getEdittext(id: Int) = findViewById<EditText>(id)
fun Activity.getButton(id: Int) = findViewById<Button>(id)

