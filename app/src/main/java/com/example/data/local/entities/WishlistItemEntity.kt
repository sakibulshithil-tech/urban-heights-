package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wishlist_items")
data class WishlistItemEntity(
    @PrimaryKey val productId: String,
    val title: String,
    val brand: String,
    val priceBdt: Double,
    val priceUsd: Double,
    val rating: Float,
    val imageUrl: String,
    val addedAt: Long = System.currentTimeMillis()
)
