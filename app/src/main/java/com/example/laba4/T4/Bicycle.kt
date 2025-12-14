package com.example.laba4.task4

class Bicycle(model: String) : Vehicle(model), Movable {
    override fun fuelUp() {
        println("$model: Велосипед не требует топлива")
    }

    override fun move(distance: Int) {
        println("$model: Велосипед проехал $distance км")
    }
}