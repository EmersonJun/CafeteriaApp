package com.cafeteria.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cafeteria.app.viewmodel.CartViewModel

/**
 * Tela do carrinho de compras
 * SUBSTITUIR: app/src/main/java/com/cafeteria/app/ui/screens/CartScreen.kt
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onNavigateBack: () -> Unit,
    viewModel: CartViewModel = hiltViewModel()
) {
    // ✅ Corrigido: collectAsStateWithLifecycle com valores iniciais
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val total by viewModel.total.collectAsStateWithLifecycle(initialValue = 0.0)

    var showSuccessDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Carrinho") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        if (cartItems.isEmpty()) {
            // Carrinho vazio
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.padding(32.dp)
                ) {
                    Text(
                        text = "🛒",
                        style = MaterialTheme.typography.displayLarge
                    )
                    Text(
                        text = "Carrinho vazio",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "Adicione produtos para continuar",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = onNavigateBack) {
                        Text("Voltar às Compras")
                    }
                }
            }
        } else {
            // Carrinho com itens
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                // Lista de itens
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = cartItems,
                        key = { it.product.id }
                    ) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Info do produto
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.product.name,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "R$ %.2f".format(item.product.price),
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "Qtd: ${item.quantity}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }

                                // Botões de ação
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Diminuir quantidade
                                    IconButton(
                                        onClick = {
                                            viewModel.updateQuantity(
                                                item.product.id,
                                                item.quantity - 1
                                            )
                                        }
                                    ) {
                                        Text("-", style = MaterialTheme.typography.titleLarge)
                                    }

                                    // Aumentar quantidade
                                    IconButton(
                                        onClick = {
                                            viewModel.updateQuantity(
                                                item.product.id,
                                                item.quantity + 1
                                            )
                                        }
                                    ) {
                                        Text("+", style = MaterialTheme.typography.titleLarge)
                                    }

                                    // Remover item
                                    TextButton(
                                        onClick = {
                                            viewModel.removeFromCart(item.product.id)
                                        }
                                    ) {
                                        Text(
                                            "Remover",
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Total e botão de finalizar
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total:",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = "R$ %.2f".format(total),
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.checkout()
                                showSuccessDialog = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Finalizar Compra")
                        }
                    }
                }
            }
        }
    }

    // Diálogo de sucesso
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = {
                showSuccessDialog = false
                onNavigateBack()
            },
            icon = {
                Text("✅", style = MaterialTheme.typography.displayMedium)
            },
            title = {
                Text("Compra concluída!")
            },
            text = {
                Text("Seu pedido foi realizado com sucesso! ☕✨")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        onNavigateBack()
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}