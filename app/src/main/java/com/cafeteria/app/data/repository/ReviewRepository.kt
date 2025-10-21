package com.cafeteria.app.data.repository

import com.cafeteria.app.data.model.Review
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReviewRepository @Inject constructor() {

    private var nextId = 4

    private val _reviews = MutableStateFlow<List<Review>>(getInitialReviews())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    fun createReview(review: Review): Review {
        val newReview = review.copy(
            id = nextId++,
            timestamp = System.currentTimeMillis()
        )
        _reviews.value = (_reviews.value + newReview).sortedByDescending { it.timestamp }
        return newReview
    }

    fun updateReview(review: Review) {
        _reviews.value = _reviews.value.map {
            if (it.id == review.id) review else it
        }.sortedByDescending { it.timestamp }
    }

    fun deleteReview(reviewId: Int) {
        _reviews.value = _reviews.value.filter { it.id != reviewId }
    }

    fun toggleFavorite(reviewId: Int) {
        _reviews.value = _reviews.value.map {
            if (it.id == reviewId) it.copy(favorite = !it.favorite) else it
        }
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