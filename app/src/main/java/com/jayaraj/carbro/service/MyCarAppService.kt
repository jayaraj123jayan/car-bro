package com.jayaraj.carbro.service

import android.content.Intent
import androidx.car.app.CarContext
import androidx.car.app.Session
import androidx.car.app.Screen
import androidx.car.app.CarAppService
import androidx.car.app.ScreenManager
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Template
import androidx.car.app.validation.HostValidator

class MyCarAppService : CarAppService() {
    override fun createHostValidator(): HostValidator {
        return HostValidator.Builder(applicationContext)
            .addAllowedHosts(androidx.car.app.R.array.hosts_allowlist_sample) // For development only
            .build()
    }

    override fun onCreateSession(): Session {
        return MyCarSession();
    }
}