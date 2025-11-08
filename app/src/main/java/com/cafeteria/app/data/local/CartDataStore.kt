package com.cafeteria.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.cafeteria.app.data.model.CartItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * DataStore para persistência do carrinho
 * CRIAR EM: app/src/main/java/com/cafeteria/app/data/local/CartDataStore.kt
 */
private val Context.dataStore by preferencesDataStore(name = "cart_prefs")

class CartDataStore(private val context: Context) {

    private val CART_KEY = stringPreferencesKey("cart_items")
    private val gson = Gson()

    /**
     * Recupera os itens do carrinho salvos
     */
    fun getCart(): Flow<List<CartItem>> {
        return context.dataStore.data.map { prefs ->
            val json = prefs[CART_KEY] ?: return@map emptyList()
            try {
                val type = object : TypeToken<List<CartItem>>() {}.type
                gson.fromJson<List<CartItem>>(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    /**
     * Salva os itens do carrinho
     */
    suspend fun saveCart(items: List<CartItem>) {
        val json = gson.toJson(items)
        context.dataStore.edit { prefs ->
            prefs[CART_KEY] = json
        }
    }

    /**
     * Limpa o carrinho
     */
    suspend fun clearCart() {
        context.dataStore.edit { prefs ->
            prefs.remove(CART_KEY)
        }
    }
}