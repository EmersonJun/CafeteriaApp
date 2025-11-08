package com.cafeteria.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.cafeteria.app.data.model.Region
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * DataStore para salvar regiões
 * CRIAR EM: app/src/main/java/com/cafeteria/app/data/local/RegionDataStore.kt
 */
private val Context.regionDataStore by preferencesDataStore(name = "regions_prefs")

class RegionDataStore(private val context: Context) {

    private val REGIONS_KEY = stringPreferencesKey("regions")
    private val NEXT_ID_KEY = stringPreferencesKey("next_region_id")
    private val gson = Gson()

    /**
     * Recupera as regiões salvas
     */
    fun getRegions(): Flow<List<Region>> {
        return context.regionDataStore.data.map { prefs ->
            val json = prefs[REGIONS_KEY] ?: return@map emptyList()
            try {
                val type = object : TypeToken<List<Region>>() {}.type
                gson.fromJson<List<Region>>(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    /**
     * Salva as regiões
     */
    suspend fun saveRegions(regions: List<Region>) {
        val json = gson.toJson(regions)
        context.regionDataStore.edit { prefs ->
            prefs[REGIONS_KEY] = json
        }
    }

    /**
     * Recupera o próximo ID
     */
    fun getNextId(): Flow<Int> {
        return context.regionDataStore.data.map { prefs ->
            prefs[NEXT_ID_KEY]?.toIntOrNull() ?: 6
        }
    }

    /**
     * Salva o próximo ID
     */
    suspend fun saveNextId(nextId: Int) {
        context.regionDataStore.edit { prefs ->
            prefs[NEXT_ID_KEY] = nextId.toString()
        }
    }
}