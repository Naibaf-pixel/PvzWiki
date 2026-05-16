package com.example.pvzwiki.content.cloudinary

import android.app.Application
import com.cloudinary.android.MediaManager;

class CloudinaryApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val config = mapOf(
            "cloud_name" to "TU_CLOUD_NAME",
            "api_key" to "TU_API_KEY",
            "api_secret" to "TU_API_SECRET")}
    }