package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey val productId: String,
    val title: String,
    val brand: String,
    val sellerName: String,
    val priceBdt: Double,
    val priceUsd: Double,
    val originalPriceBdt: Double,
    val imageUrl: String,
    val selectedColor: String,
    val selectedSize: String,
    val quantity: Int
)
