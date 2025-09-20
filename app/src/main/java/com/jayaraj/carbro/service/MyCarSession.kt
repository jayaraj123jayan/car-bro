package com.jayaraj.carbro.service

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session
import androidx.car.app.CarContext
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.lifecycle.DefaultLifecycleObserver

class MyCarSession : Session(), DefaultLifecycleObserver {
    override fun onCreateScreen(intent: Intent): Screen {
        lifecycle.addObserver(this)
        return MyCarScreen(carContext)
    }
    override fun onDestroy(owner: androidx.lifecycle.LifecycleOwner) {
        //handle destroy
    }
}
