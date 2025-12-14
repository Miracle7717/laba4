package com.example.laba4.task4

class Car(model: String) : Vehicle(model), Movable {
    override fun fuelUp() {
        println("$model: Машина заправлена")
    }

    override fun move(distance: Int) {
        println("$model: Машина проехала $distance км")
    }
}