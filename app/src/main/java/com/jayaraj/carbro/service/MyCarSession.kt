package com.jayaraj.carbro.service

import androidx.car.app.Screen
import androidx.car.app.Session
import androidx.car.app.CarContext
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate

class MyCarSession : Session() {
    override fun onCreateScreen(intent: android.content.Intent): Screen {
        return MyCarScreen(carContext)
    }
}
