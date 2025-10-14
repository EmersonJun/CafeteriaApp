package com.cafeteria.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cafeteria.app.data.model.Region

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionFormDialog(
    region: Region? = null,
    onDismiss: () -> Unit,
    onSave: (Region) -> Unit
) {
    var name by remember { mutableStateOf(region?.name ?: "") }
    var country by remember { mutableStateOf(region?.country ?: "") }
    var description by remember { mutableStateOf(region?.description ?: "") }
    var altitude by remember { mutableStateOf(region?.altitude ?: "") }
    var climate by remember { mutableStateOf(region?.climate ?: "") }
    var harvestSeason by remember { mutableStateOf(region?.harvestSeason ?: "") }
    var characteristicsText by remember {
        mutableStateOf(region?.characteristics?.joinToString(", ") ?: "")
    }

    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 600.dp)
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
                // Cabeçalho
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (region == null) "Nova Região" else "Editar Região",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar")
                    }
                }

                HorizontalDivider()

                // Formulário
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        showError = false
                    },
                    label = { Text("Nome da Região *") },
                    placeholder = { Text("Ex: Yirgacheffe") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = showError && name.isBlank(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = country,
                    onValueChange = {
                        country = it
                        showError = false
                    },
                    label = { Text("País *") },
                    placeholder = { Text("Ex: Etiópia") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = showError && country.isBlank(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = {
                        description = it
                        showError = false
                    },
                    label = { Text("Descrição *") },
                    placeholder = { Text("Descrição da região...") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = showError && description.isBlank(),
                    minLines = 3,
                    maxLines = 5
                )

                OutlinedTextField(
                    value = altitude,
                    onValueChange = { altitude = it },
                    label = { Text("Altitude") },
                    placeholder = { Text("Ex: 1700-2200m") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = climate,
                    onValueChange = { climate = it },
                    label = { Text("Clima") },
                    placeholder = { Text("Ex: Tropical de altitude") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = harvestSeason,
                    onValueChange = { harvestSeason = it },
                    label = { Text("Época de Colheita") },
                    placeholder = { Text("Ex: Outubro a Janeiro") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = characteristicsText,
                    onValueChange = { characteristicsText = it },
                    label = { Text("Características") },
                    placeholder = { Text("Ex: Floral, Cítrico, Bergamota") },
                    supportingText = { Text("Separe as características por vírgula") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )

                if (showError) {
                    Text(
                        text = "* Por favor, preencha todos os campos obrigatórios",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                // Botões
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
                            if (name.isBlank() || country.isBlank() || description.isBlank()) {
                                showError = true
                                return@Button
                            }

                            val characteristics = characteristicsText
                                .split(",")
                                .map { it.trim() }
                                .filter { it.isNotBlank() }

                            val newRegion = Region(
                                id = region?.id ?: 0,
                                name = name,
                                country = country,
                                description = description,
                                altitude = altitude,
                                climate = climate,
                                harvestSeason = harvestSeason,
                                characteristics = characteristics
                            )

                            onSave(newRegion)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(if (region == null) "Criar" else "Salvar")
                    }
                }
            }
        }
    }
}