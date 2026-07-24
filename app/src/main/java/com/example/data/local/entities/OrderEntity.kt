package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val orderId: String,
    val itemsSummary: String,
    val totalBdt: Double,
    val paymentMethod: String,
    val paymentStatus: String,
    val orderStatus: String,
    val trackingCarrier: String,
    val trackingNumber: String,
    val deliveryAddress: String,
    val orderDateTimestamp: Long = System.currentTimeMillis()
)
