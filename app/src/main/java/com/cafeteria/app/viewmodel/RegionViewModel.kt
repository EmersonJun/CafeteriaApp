package com.cafeteria.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cafeteria.app.data.model.Region
import com.cafeteria.app.data.repository.RegionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegionViewModel @Inject constructor(
    private val regionRepository: RegionRepository
) : ViewModel() {

    val regions: StateFlow<List<Region>> = regionRepository.regions

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _selectedRegion = MutableStateFlow<Region?>(null)
    val selectedRegion: StateFlow<Region?> = _selectedRegion.asStateFlow()

    fun createRegion(region: Region) {
        viewModelScope.launch {
            try {
                regionRepository.createRegion(region)
                _snackbarMessage.value = "Região ${region.name} criada com sucesso!"
            } catch (e: Exception) {
                _snackbarMessage.value = "Erro ao criar região: ${e.message}"
            }
        }
    }

    fun updateRegion(region: Region) {
        viewModelScope.launch {
            try {
                regionRepository.updateRegion(region)
                _snackbarMessage.value = "Região ${region.name} atualizada!"
                _selectedRegion.value = null
            } catch (e: Exception) {
                _snackbarMessage.value = "Erro ao atualizar região: ${e.message}"
            }
        }
    }

    fun deleteRegion(regionId: Int) {
        viewModelScope.launch {
            try {
                regionRepository.deleteRegion(regionId)
                _snackbarMessage.value = "Região deletada com sucesso!"
            } catch (e: Exception) {
                _snackbarMessage.value = "Erro ao deletar região: ${e.message}"
            }
        }
    }

    fun selectRegion(region: Region?) {
        _selectedRegion.value = region
    }

    fun clearSnackbarMessage() {
        _snackbarMessage.value = null
    }
}