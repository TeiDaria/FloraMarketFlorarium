package com.example.floramarket

import java.security.MessageDigest

class TestStaticAnalysis {

    // Ошибка 1 (Безопасность): жёстко заданный пароль и слабый алгоритм хеширования MD5
    fun getSecretHash(): ByteArray {
        val dbPassword = "admin_password_12345"
        val md = MessageDigest.getInstance("MD5")
        return md.digest(dbPassword.toByteArray())
    }

    // Ошибка 2 (Надёжность / NPE): гарантированное разыменование null через оператор !!
    fun triggerNullPointer(): Int {
        val text: String? = null
        return text!!.length
    }

    // Ошибка 3 (Обработка исключений): пустой блок catch с перехватом общего Exception
    fun parseCount(input: String): Int {
        try {
            return input.toInt()
        } catch (e: Exception) {
        }
        return 0
    }

    // Ошибка 4 (Логическая ошибка): сравнение переменной с самой собой (всегда истинно)
    fun checkQuantity(quantity: Int): Boolean {
        if (quantity == quantity) {
            return true
        }
        return false
    }

    // Ошибка 5 (Стиль и поддерживаемость): нарушение стиля именования, неиспользуемая переменная и магические числа
    fun Calculate_Discount(amount: Int): Int {
        val unusedValue = 999
        return amount * 15 / 100
    }
}