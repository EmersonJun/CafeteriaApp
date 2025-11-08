package com.cafeteria.app.data.repository

import com.cafeteria.app.data.local.CartDataStore
import com.cafeteria.app.data.model.CartItem
import com.cafeteria.app.data.model.Product
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository para gerenciar o carrinho com persistência
 * SUBSTITUIR: app/src/main/java/com/cafeteria/app/data/repository/CartRepository.kt
 */
@Singleton
class CartRepository @Inject constructor(
    private val cartDataStore: CartDataStore
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    init {
        // Carrega itens salvos ao iniciar
        scope.launch {
            cartDataStore.getCart().collect { savedItems ->
                if (_cartItems.value.isEmpty() && savedItems.isNotEmpty()) {
                    _cartItems.value = savedItems
                }
            }
        }
    }

    /**
     * Salva o carrinho atual
     */
    private fun persist() {
        scope.launch {
            cartDataStore.saveCart(_cartItems.value)
        }
    }

    /**
     * Adiciona um produto ao carrinho
     */
    fun addToCart(product: Product) {
        val existing = _cartItems.value.find { it.product.id == product.id }
        val updated = if (existing != null) {
            _cartItems.value.map {
                if (it.product.id == product.id) {
                    it.copy(quantity = it.quantity + 1)
                } else {
                    it
                }
            }
        } else {
            _cartItems.value + CartItem(product, 1)
        }

        _cartItems.value = updated
        persist()
    }

    /**
     * Atualiza a quantidade de um item
     */
    fun updateQuantity(id: Int, qty: Int) {
        _cartItems.value = _cartItems.value.map {
            if (it.product.id == id) it.copy(quantity = qty) else it
        }.filter { it.quantity > 0 }
        persist()
    }

    /**
     * Remove um item do carrinho
     */
    fun removeFromCart(id: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != id }
        persist()
    }

    /**
     * Limpa todo o carrinho
     */
    fun clearCart() {
        _cartItems.value = emptyList()
        scope.launch {
            cartDataStore.clearCart()
        }
    }

    /**
     * Calcula o total do carrinho
     */
    fun getTotal(): Double = _cartItems.value.sumOf { it.totalPrice }
}