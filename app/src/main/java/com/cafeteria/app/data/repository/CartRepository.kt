package com.cafeteria.app.data.repository

import com.cafeteria.app.data.model.CartItem
import com.cafeteria.app.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepository @Inject constructor() {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    fun addToCart(product: Product) {
        val currentItems = _cartItems.value.toMutableList()
        val existingItem = currentItems.find { it.product.id == product.id }

        if (existingItem != null) {
            currentItems.remove(existingItem)
            currentItems.add(existingItem.copy(quantity = existingItem.quantity + 1))
        } else {
            currentItems.add(CartItem(product, 1))
        }

        _cartItems.value = currentItems.toList()
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
    }

    fun updateQuantity(productId: Int, quantity: Int) {
        if (quantity <= 0) {
            removeFromCart(productId)
            return
        }

        val currentItems = _cartItems.value.toMutableList()
        val itemIndex = currentItems.indexOfFirst { it.product.id == productId }

        if (itemIndex != -1) {
            val oldItem = currentItems[itemIndex]
            currentItems[itemIndex] = oldItem.copy(quantity = quantity)
            _cartItems.value = currentItems.toList()
        }
    }

    fun getTotal(): Double {
        return _cartItems.value.sumOf { it.totalPrice }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }
}