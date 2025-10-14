package com.cafeteria.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cafeteria.app.data.model.CartItem
import com.cafeteria.app.data.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para gerenciar a lógica do carrinho
 */
@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    val cartItems: StateFlow<List<CartItem>> = cartRepository.cartItems

    private val _showSuccessDialog = MutableStateFlow(false)
    val showSuccessDialog: StateFlow<Boolean> = _showSuccessDialog.asStateFlow()

    /**
     * Total do carrinho calculado de forma reativa
     * Atualiza automaticamente quando os itens do carrinho mudam
     */
    val total: StateFlow<Double> = cartRepository.cartItems.map { items ->
        items.sumOf { it.totalPrice }
    }.stateIn(
        scope = viewModelScope,
        started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
        initialValue = 0.0
    )

    /**
     * Remove um item do carrinho
     */
    fun removeFromCart(productId: Int) {
        cartRepository.removeFromCart(productId)
    }

    /**
     * Atualiza a quantidade de um item
     */
    fun updateQuantity(productId: Int, quantity: Int) {
        cartRepository.updateQuantity(productId, quantity)
    }

    /**
     * Finaliza a compra
     */
    fun checkout() {
        viewModelScope.launch {
            _showSuccessDialog.value = true
        }
    }

    /**
     * Confirma a compra e limpa o carrinho
     */
    fun confirmPurchase() {
        cartRepository.clearCart()
        _showSuccessDialog.value = false
    }

    /**
     * Fecha o diálogo sem confirmar
     */
    fun dismissDialog() {
        _showSuccessDialog.value = false
    }
}