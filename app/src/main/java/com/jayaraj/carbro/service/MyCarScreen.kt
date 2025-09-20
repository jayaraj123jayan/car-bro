package com.jayaraj.carbro.service

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.MessageTemplate

class MyCarScreen(carContext: CarContext) : Screen(carContext) {
    override fun onGetTemplate(): MessageTemplate {


        return MessageTemplate.Builder("My Test App")
            .build()
    }
}