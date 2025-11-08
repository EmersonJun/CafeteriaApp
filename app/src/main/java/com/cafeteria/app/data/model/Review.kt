package com.cafeteria.app.data.model

import java.text.SimpleDateFormat
import java.util.*

data class Review(
    val id: Int,
    val productId: Int,
    val productName: String,
    val userName: String,
    val rating: Float,
    val comment: String,
    val timestamp: Long = System.currentTimeMillis(),
    val brewMethod: String = "",
    val favorite: Boolean = false  // ✅ CORRIGIDO: estava "falsea"
) {
    fun getFormattedDate(): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }

    fun toShareText(): String {
        val stars = "⭐".repeat(rating.toInt())
        return """
            ☕ Avaliação de Café
            
            📦 Produto: $productName
            👤 Avaliado por: $userName
            $stars ($rating/5)
            🔥 Método: $brewMethod
            
            💬 Comentário:
            "$comment"
            
            📅 ${getFormattedDate()}
            
            #CafeteriaDelicia #CoffeeReview
        """.trimIndent()
    }
}