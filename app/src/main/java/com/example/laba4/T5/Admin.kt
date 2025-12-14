package com.example.laba4.T5

class Admin(name: String) : User(name), Authorizable {
    override fun describe() {
        println("Администратор: $name")
    }

    override fun authorize(password: String): Boolean {
        return true // любой пароль подходит
    }
}