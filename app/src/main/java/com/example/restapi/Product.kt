package com.example.restapi

data class Product(
    val images: List<String>,
    val title: String,
    val price: Double,
)