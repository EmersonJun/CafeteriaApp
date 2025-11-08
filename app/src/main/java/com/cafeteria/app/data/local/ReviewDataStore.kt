package com.cafeteria.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.cafeteria.app.data.model.Review
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * DataStore para salvar avaliações de café
 *
 * CRIAR EM: app/src/main/java/com/cafeteria/app/data/local/ReviewDataStore.kt
 *
 * Este arquivo salva:
 * - Todas as avaliações criadas pelo usuário
 * - Favoritos marcados
 * - O próximo ID disponível
 */
private val Context.reviewDataStore by preferencesDataStore(name = "reviews_prefs")

class ReviewDataStore(private val context: Context) {

    private val REVIEWS_KEY = stringPreferencesKey("reviews")
    private val NEXT_ID_KEY = stringPreferencesKey("next_review_id")
    private val gson = Gson()

    /**
     * Recupera todas as avaliações salvas
     * @return Flow com a lista de avaliações
     */
    fun getReviews(): Flow<List<Review>> {
        return context.reviewDataStore.data.map { prefs ->
            val json = prefs[REVIEWS_KEY] ?: return@map emptyList()
            try {
                val type = object : TypeToken<List<Review>>() {}.type
                gson.fromJson<List<Review>>(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    /**
     * Salva todas as avaliações
     * @param reviews Lista de avaliações para salvar
     */
    suspend fun saveReviews(reviews: List<Review>) {
        val json = gson.toJson(reviews)
        context.reviewDataStore.edit { prefs ->
            prefs[REVIEWS_KEY] = json
        }
    }

    /**
     * Recupera o próximo ID disponível para novas avaliações
     * @return Flow com o próximo ID
     */
    fun getNextId(): Flow<Int> {
        return context.reviewDataStore.data.map { prefs ->
            prefs[NEXT_ID_KEY]?.toIntOrNull() ?: 4
        }
    }

    /**
     * Salva o próximo ID disponível
     * @param nextId Próximo ID a ser usado
     */
    suspend fun saveNextId(nextId: Int) {
        context.reviewDataStore.edit { prefs ->
            prefs[NEXT_ID_KEY] = nextId.toString()
        }
    }

    /**
     * Limpa todas as avaliações salvas (opcional, caso precise)
     */
    suspend fun clearReviews() {
        context.reviewDataStore.edit { prefs ->
            prefs.remove(REVIEWS_KEY)
            prefs.remove(NEXT_ID_KEY)
        }
    }
}