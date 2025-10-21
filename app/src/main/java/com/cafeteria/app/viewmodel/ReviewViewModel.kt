package com.cafeteria.app.viewmodel

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cafeteria.app.data.model.Review
import com.cafeteria.app.data.repository.ReviewRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val reviewRepository: ReviewRepository
) : ViewModel() {

    val reviews: StateFlow<List<Review>> = reviewRepository.reviews

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _selectedReview = MutableStateFlow<Review?>(null)
    val selectedReview: StateFlow<Review?> = _selectedReview.asStateFlow()

    fun createReview(review: Review) {
        viewModelScope.launch {
            try {
                reviewRepository.createReview(review)
                _snackbarMessage.value = "Avaliação criada com sucesso! ⭐"
            } catch (e: Exception) {
                _snackbarMessage.value = "Erro ao criar avaliação: ${e.message}"
            }
        }
    }

    fun updateReview(review: Review) {
        viewModelScope.launch {
            try {
                reviewRepository.updateReview(review)
                _snackbarMessage.value = "Avaliação atualizada!"
                _selectedReview.value = null
            } catch (e: Exception) {
                _snackbarMessage.value = "Erro ao atualizar avaliação: ${e.message}"
            }
        }
    }

    fun deleteReview(reviewId: Int) {
        viewModelScope.launch {
            try {
                reviewRepository.deleteReview(reviewId)
                _snackbarMessage.value = "Avaliação deletada"
            } catch (e: Exception) {
                _snackbarMessage.value = "Erro ao deletar avaliação: ${e.message}"
            }
        }
    }

    fun toggleFavorite(reviewId: Int) {
        viewModelScope.launch {
            reviewRepository.toggleFavorite(reviewId)
        }
    }

    fun selectReview(review: Review?) {
        _selectedReview.value = review
    }

    fun clearSnackbarMessage() {
        _snackbarMessage.value = null
    }

    fun shareReview(context: Context, review: Review) {
        try {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Avaliação de Café - ${review.productName}")
                putExtra(Intent.EXTRA_TEXT, review.toShareText())
            }

            val chooserIntent = Intent.createChooser(shareIntent, "Compartilhar avaliação via")
            chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooserIntent)

            _snackbarMessage.value = "Compartilhando avaliação..."
        } catch (e: Exception) {
            _snackbarMessage.value = "Erro ao compartilhar: ${e.message}"
        }
    }

    fun shareMultipleReviews(context: Context, reviews: List<Review>) {
        try {
            val reviewsText = reviews.joinToString("\n\n---\n\n") { it.toShareText() }

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Minhas Avaliações de Café ☕")
                putExtra(Intent.EXTRA_TEXT, reviewsText)
            }

            val chooserIntent = Intent.createChooser(shareIntent, "Compartilhar avaliações via")
            chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooserIntent)

            _snackbarMessage.value = "Compartilhando ${reviews.size} avaliações..."
        } catch (e: Exception) {
            _snackbarMessage.value = "Erro ao compartilhar: ${e.message}"
        }
    }
}