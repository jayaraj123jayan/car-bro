package com.jayaraj.carbro.service

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class MyCarScreen(carContext: CarContext) : Screen(carContext) {
    override fun onGetTemplate(): Template {
        val row = Row.Builder()
            .setTitle("Hello Car!")
            .setOnClickListener{
                screenManager.push(MyCarScreen(carContext))
            }
            .build()
        val list = androidx.car.app.model.ItemList.Builder()
            .addItem(row)
            .build()
        return ListTemplate.Builder()
            .setSingleList(list)
            .setTitle("My Car App")
            .build()
    }
}