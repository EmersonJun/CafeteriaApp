package com.cafeteria.app.data.repository

import com.cafeteria.app.data.model.Region
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RegionRepository @Inject constructor() {

    private var nextId = 6

    private val _regions = MutableStateFlow<List<Region>>(getInitialRegions())
    val regions: StateFlow<List<Region>> = _regions.asStateFlow()

    fun createRegion(region: Region): Region {
        val newRegion = region.copy(id = nextId++)
        _regions.value = _regions.value + newRegion
        return newRegion
    }

    fun updateRegion(region: Region) {
        _regions.value = _regions.value.map {
            if (it.id == region.id) region else it
        }
    }

    fun deleteRegion(regionId: Int) {
        _regions.value = _regions.value.filter { it.id != regionId }
    }

    fun getRegionById(regionId: Int): Region? {
        return _regions.value.find { it.id == regionId }
    }

    private fun getInitialRegions(): List<Region> {
        return listOf(
            Region(
                id = 1,
                name = "Antigua",
                country = "Guatemala",
                description = "Uma das regiões mais famosas da Guatemala, conhecida por seus cafés complexos e aromáticos cultivados em solo vulcânico.",
                altitude = "1500-1700m",
                climate = "Subtropical de altitude",
                harvestSeason = "Janeiro a Março",
                characteristics = listOf("Chocolate", "Especiarias", "Floral", "Acidez Viva")
            ),
            Region(
                id = 2,
                name = "Yirgacheffe",
                country = "Etiópia",
                description = "Berço do café arábica, produz grãos com perfil floral e cítrico único, processados tradicionalmente.",
                altitude = "1700-2200m",
                climate = "Tropical de altitude",
                harvestSeason = "Outubro a Janeiro",
                characteristics = listOf("Floral", "Cítrico", "Bergamota", "Corpo Leve")
            ),
            Region(
                id = 3,
                name = "Sumatra Mandheling",
                country = "Indonésia",
                description = "Região famosa pelo processamento úmido que cria cafés com corpo pesado e notas terrosas.",
                altitude = "1000-1500m",
                climate = "Tropical úmido",
                harvestSeason = "Setembro a Dezembro",
                characteristics = listOf("Terroso", "Herbal", "Corpo Pesado", "Baixa Acidez")
            ),
            Region(
                id = 4,
                name = "Kona",
                country = "Havaí (EUA)",
                description = "Café raro cultivado nas encostas vulcânicas do Mauna Loa, com sabor suave e delicado.",
                altitude = "150-900m",
                climate = "Tropical marítimo",
                harvestSeason = "Agosto a Janeiro",
                characteristics = listOf("Suave", "Frutado", "Amanteigado", "Acidez Brilhante")
            ),
            Region(
                id = 5,
                name = "Cerrado Mineiro",
                country = "Brasil",
                description = "Maior região produtora do Brasil, conhecida por cafés doces e encorpados com notas de chocolate.",
                altitude = "800-1300m",
                climate = "Tropical de altitude",
                harvestSeason = "Maio a Setembro",
                characteristics = listOf("Chocolate", "Caramelo", "Nozes", "Doce Natural")
            )
        )
    }
}