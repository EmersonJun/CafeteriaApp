package com.cafeteria.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cafeteria.app.data.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * ViewModel do carrinho
 * SUBSTITUIR: app/src/main/java/com/cafeteria/app/viewmodel/CartViewModel.kt
 */
@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    // Lista de itens do carrinho
    val cartItems = cartRepository.cartItems

    // Total do carrinho (calculado automaticamente)
    val total: StateFlow<Double> = cartRepository.cartItems
        .map { items ->
            items.sumOf { it.totalPrice }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )

    /**
     * Atualiza a quantidade de um item
     */
    fun updateQuantity(productId: Int, quantity: Int) {
        cartRepository.updateQuantity(productId, quantity)
    }

    /**
     * Remove um item do carrinho
     */
    fun removeFromCart(productId: Int) {
        cartRepository.removeFromCart(productId)
    }

    /**
     * Finaliza a compra (limpa o carrinho)
     */
    fun checkout() {
        cartRepository.clearCart()
    }
}