package com.cafeteria.app.data.model

import com.google.gson.annotations.SerializedName

/**
 * Modelo de dados para representar um café da API
 */
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    @SerializedName("image_url")
    val imageUrl: String,
    val region: String,
    val weight: Int,
    @SerializedName("flavor_profile")
    val flavorProfile: List<String>,
    @SerializedName("grind_option")
    val grindOption: List<String>,
    @SerializedName("roast_level")
    val roastLevel: Int
) {
    // Propriedades para compatibilidade com o código existente
    val title: String get() = name
    val image: String get() = imageUrl
    val category: String get() = "coffee"
}

/**
 * Modelo para itens no carrinho
 * ✅ Mudado de var para val para ser imutável
 */
data class CartItem(
    val product: Product,
    val quantity: Int = 1  // ✅ val (imutável)
) {
    val totalPrice: Double
        get() = product.price * quantity
}