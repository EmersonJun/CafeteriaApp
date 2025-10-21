package com.cafeteria.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cafeteria.app.data.model.Review

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewFormDialog(
    review: Review? = null,
    onDismiss: () -> Unit,
    onSave: (Review) -> Unit
) {
    var productName by remember { mutableStateOf(review?.productName ?: "") }
    var userName by remember { mutableStateOf(review?.userName ?: "") }
    var rating by remember { mutableStateOf(review?.rating ?: 0f) }
    var comment by remember { mutableStateOf(review?.comment ?: "") }
    var brewMethod by remember { mutableStateOf(review?.brewMethod ?: "") }
    var showError by remember { mutableStateOf(false) }

    val brewMethods = listOf(
        "Expresso",
        "Filtrado (V60)",
        "French Press",
        "Aeropress",
        "Chemex",
        "Moka",
        "Cold Brew",
        "Outro"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 700.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (review == null) "Nova Avaliação" else "Editar Avaliação",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, "Fechar")
                    }
                }

                HorizontalDivider()

                OutlinedTextField(
                    value = productName,
                    onValueChange = {
                        productName = it
                        showError = false
                    },
                    label = { Text("Nome do Café *") },
                    placeholder = { Text("Ex: Café Expresso Italiano") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = showError && productName.isBlank(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = userName,
                    onValueChange = {
                        userName = it
                        showError = false
                    },
                    label = { Text("Seu Nome *") },
                    placeholder = { Text("Ex: João Silva") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = showError && userName.isBlank(),
                    singleLine = true
                )

                Column {
                    Text(
                        text = "Avaliação *",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (showError && rating == 0f)
                            MaterialTheme.colorScheme.error
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 1..5) {
                            IconButton(
                                onClick = { rating = i.toFloat() },
                                modifier = Modifier.size(56.dp)
                            ) {
                                Icon(
                                    imageVector = if (i <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                                    contentDescription = "$i estrelas",
                                    tint = if (i <= rating)
                                        MaterialTheme.colorScheme.primary
                                    else
                                        MaterialTheme.colorScheme.outline,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        }
                    }

                    if (rating > 0) {
                        Text(
                            text = "${rating.toInt()} estrela${if (rating > 1) "s" else ""}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }

                var expandedBrewMethod by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expandedBrewMethod,
                    onExpandedChange = { expandedBrewMethod = it }
                ) {
                    OutlinedTextField(
                        value = brewMethod,
                        onValueChange = { },
                        readOnly = true,
                        label = { Text("Método de Preparo") },
                        placeholder = { Text("Selecione...") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedBrewMethod) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedBrewMethod,
                        onDismissRequest = { expandedBrewMethod = false }
                    ) {
                        brewMethods.forEach { method ->
                            DropdownMenuItem(
                                text = { Text(method) },
                                onClick = {
                                    brewMethod = method
                                    expandedBrewMethod = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = comment,
                    onValueChange = {
                        comment = it
                        showError = false
                    },
                    label = { Text("Comentário *") },
                    placeholder = { Text("Compartilhe sua experiência...") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = showError && comment.isBlank(),
                    minLines = 4,
                    maxLines = 8
                )

                if (showError) {
                    Text(
                        text = "* Por favor, preencha todos os campos obrigatórios",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancelar")
                    }

                    Button(
                        onClick = {
                            if (productName.isBlank() || userName.isBlank() ||
                                rating == 0f || comment.isBlank()) {
                                showError = true
                                return@Button
                            }

                            val newReview = Review(
                                id = review?.id ?: 0,
                                productId = review?.productId ?: 1,
                                productName = productName,
                                userName = userName,
                                rating = rating,
                                comment = comment,
                                brewMethod = brewMethod,
                                favorite = review?.favorite ?: false
                            )

                            onSave(newReview)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(if (review == null) "Criar" else "Salvar")
                    }
                }
            }
        }
    }
}