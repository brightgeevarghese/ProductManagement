package com.example.emsapp

import android.app.Application
import com.example.emsapp.data.AppDataContainer

class MyApplication: Application() {
    var appDataContainer: AppDataContainer = AppDataContainer(this)
}