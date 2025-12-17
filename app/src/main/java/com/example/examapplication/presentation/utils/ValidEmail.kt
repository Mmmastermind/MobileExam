package com.example.examapplication.presentation.utils

import android.text.TextUtils
import android.util.Patterns

fun ValidEmail(email:String): Boolean{
    return !TextUtils.isEmpty(email)&& Patterns.EMAIL_ADDRESS.matcher(email).matches()
}