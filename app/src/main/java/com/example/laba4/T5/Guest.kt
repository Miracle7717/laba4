package com.example.laba4.T5

class Guest(name: String) : User(name) {
    override fun describe() {
        println("Гость: $name")
    }
}