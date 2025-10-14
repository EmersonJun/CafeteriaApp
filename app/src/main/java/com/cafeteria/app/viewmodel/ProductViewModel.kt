    package com.cafeteria.app.viewmodel

    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import com.cafeteria.app.data.model.Product
    import com.cafeteria.app.data.repository.CartRepository
    import com.cafeteria.app.data.repository.ProductRepository
    import dagger.hilt.android.lifecycle.HiltViewModel
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.StateFlow
    import kotlinx.coroutines.flow.asStateFlow
    import kotlinx.coroutines.launch
    import javax.inject.Inject

    /**
     * Estados possíveis da tela de produtos
     */
    sealed class ProductUiState {
        object Loading : ProductUiState()
        data class Success(val products: List<Product>) : ProductUiState()
        data class Error(val message: String) : ProductUiState()
    }

    /**
     * ViewModel para gerenciar a lógica da tela de produtos
     */
    @HiltViewModel
    class ProductViewModel @Inject constructor(
        private val productRepository: ProductRepository,
        private val cartRepository: CartRepository
    ) : ViewModel() {

        private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
        val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

        private val _snackbarMessage = MutableStateFlow<String?>(null)
        val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

        init {
            loadProducts()
        }

        /**
         * Carrega os produtos da API
         */
        fun loadProducts() {
            viewModelScope.launch {
                _uiState.value = ProductUiState.Loading

                productRepository.getProducts()
                    .onSuccess { products ->
                        _uiState.value = ProductUiState.Success(products)
                    }
                    .onFailure { exception ->
                        _uiState.value = ProductUiState.Error(
                            exception.message ?: "Erro ao carregar produtos"
                        )
                    }
            }
        }

        /**
         * Adiciona um produto ao carrinho
         */
        fun addToCart(product: Product) {
            cartRepository.addToCart(product)
            _snackbarMessage.value = "${product.title} adicionado ao carrinho!"
        }

        /**
         * Limpa a mensagem do snackbar
         */
        fun clearSnackbarMessage() {
            _snackbarMessage.value = null
        }
    }
