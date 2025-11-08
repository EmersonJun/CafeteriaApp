package com.cafeteria.app.data.repository

import android.util.Log
import com.cafeteria.app.data.local.ReviewDataStore
import com.cafeteria.app.data.model.Review
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReviewRepository @Inject constructor(
    private val reviewDataStore: ReviewDataStore
) {
    private val TAG = "ReviewRepository"
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private var nextId = 4

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    init {
        scope.launch {
            try {
                reviewDataStore.getReviews().collect { saved ->
                    Log.d(TAG, "📦 CARREGOU: ${saved.size} avaliações")
                    if (saved.isNotEmpty()) {
                        _reviews.value = saved.sortedByDescending { it.timestamp }
                    } else {
                        Log.d(TAG, "🆕 Carregando dados iniciais...")
                        _reviews.value = getInitialReviews()
                        persist()
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "❌ Erro ao carregar: ${e.message}")
            }
        }

        scope.launch {
            try {
                nextId = reviewDataStore.getNextId().first()
                Log.d(TAG, "🔢 Próximo ID: $nextId")
            } catch (e: Exception) {
                Log.e(TAG, "❌ Erro ao carregar ID: ${e.message}")
            }
        }
    }

    private fun persist() {
        scope.launch {
            try {
                reviewDataStore.saveReviews(_reviews.value)
                reviewDataStore.saveNextId(nextId)
                Log.d(TAG, "✅ SALVOU: ${_reviews.value.size} avaliações")
            } catch (e: Exception) {
                Log.e(TAG, "❌ ERRO AO SALVAR: ${e.message}")
            }
        }
    }

    fun createReview(review: Review): Review {
        val newReview = review.copy(
            id = nextId++,
            timestamp = System.currentTimeMillis()
        )
        _reviews.value = (_reviews.value + newReview).sortedByDescending { it.timestamp }
        persist()
        Log.d(TAG, "➕ Avaliação criada: ${newReview.productName}")
        return newReview
    }

    fun updateReview(review: Review) {
        _reviews.value = _reviews.value.map {
            if (it.id == review.id) review else it
        }.sortedByDescending { it.timestamp }
        persist()
        Log.d(TAG, "✏️ Avaliação atualizada: ${review.productName}")
    }

    fun deleteReview(reviewId: Int) {
        _reviews.value = _reviews.value.filter { it.id != reviewId }
        persist()
        Log.d(TAG, "🗑️ Avaliação deletada: ID $reviewId")
    }

    fun toggleFavorite(reviewId: Int) {
        _reviews.value = _reviews.value.map {
            if (it.id == reviewId) it.copy(favorite = !it.favorite) else it
        }
        persist()
        Log.d(TAG, "❤️ Favorito alternado: ID $reviewId")
    }

    private fun getInitialReviews(): List<Review> {
        return listOf(
            Review(
                id = 1,
                productId = 1,
                productName = "Café Expresso Italiano",
                userName = "Maria Silva",
                rating = 5f,
                comment = "Simplesmente perfeito! O sabor é intenso e encorpado.",
                brewMethod = "Expresso",
                timestamp = System.currentTimeMillis() - 86400000,
                favorite = true
            ),
            Review(
                id = 2,
                productId = 3,
                productName = "Café Etíope Yirgacheffe",
                userName = "João Santos",
                rating = 4.5f,
                comment = "Café excepcional! As notas florais são bem pronunciadas.",
                brewMethod = "Filtrado (V60)",
                timestamp = System.currentTimeMillis() - 172800000
            ),
            Review(
                id = 3,
                productId = 8,
                productName = "Café Kona Havaiano",
                userName = "Ana Costa",
                rating = 5f,
                comment = "Vale cada centavo! O sabor é único.",
                brewMethod = "French Press",
                timestamp = System.currentTimeMillis() - 259200000,
                favorite = true
            )
        )
    }
}