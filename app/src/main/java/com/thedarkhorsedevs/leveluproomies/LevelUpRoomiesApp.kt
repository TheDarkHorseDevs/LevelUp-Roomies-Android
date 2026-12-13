package com.thedarkhorsedevs.leveluproomies

import android.app.Application
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions

class LevelUpRoomiesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        if (FirebaseApp.getApps(this).isEmpty()) {
            val options = FirebaseOptions.Builder()
                .setProjectId("id")
                .setApplicationId("applicationid")
                .setApiKey("apikey")
                .setDatabaseUrl("url")
                .setStorageBucket("storage")
                .build()
            FirebaseApp.initializeApp(this, options)
        }
    }
}
