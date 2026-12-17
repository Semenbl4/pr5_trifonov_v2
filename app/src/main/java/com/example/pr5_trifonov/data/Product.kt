package com.example.pr5_trifonov.data

data class Product(
    val id: Int,
    val title: String,
    val category: String,
    val price: Double,
    val weight: String,
    val expiryDate: String,
    val description: String
)