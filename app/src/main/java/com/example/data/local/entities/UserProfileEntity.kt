package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val userId: String = "user_main",
    val fullName: String,
    val email: String,
    val phone: String,
    val walletBalanceBdt: Double,
    val loyaltyPoints: Int,
    val preferredCurrency: String = "BDT", // BDT or USD
    val preferredLanguage: String = "EN", // EN or BN
    val defaultAddress: String
)
