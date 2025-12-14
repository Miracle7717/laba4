package com.example.laba4.T1

import com.example.laba4.T5.Admin
import com.example.laba4.T5.Guest
import com.example.laba4.T5.checkAccess

fun main() {
    val admin = Admin("Nemzzz")
    val guest = Guest("D4VD")

    admin.describe()
    checkAccess(admin)

    guest.describe()
    checkAccess(guest)
}