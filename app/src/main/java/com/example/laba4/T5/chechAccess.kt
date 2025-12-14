package com.example.laba4.T5

fun checkAccess(user: User) {
    if (user is Authorizable) {
        val authorized = user.authorize("1234")
        if (authorized) {
            println("Доступ разрешен")
        } else {
            println("Доступ запрещен")
        }
    } else {
        println("Нет авторизации для этого пользователя")
    }
}