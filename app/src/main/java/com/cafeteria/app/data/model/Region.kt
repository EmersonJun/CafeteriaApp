package com.cafeteria.app.data.model

/**
 * Modelo de dados para representar uma região/origem de café
 */
data class Region(
    val id: Int,
    val name: String,
    val country: String,
    val description: String,
    val altitude: String,
    val climate: String,
    val harvestSeason: String,
    val characteristics: List<String>
)