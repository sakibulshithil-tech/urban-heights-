package com.example.data.model

data class Product(
    val id: String,
    val title: String,
    val brand: String,
    val categoryId: String,
    val sellerId: String,
    val sellerName: String,
    val isSellerVerified: Boolean = true,
    val isUrbanHeightsDirect: Boolean = false,
    val priceBdt: Double,
    val priceUsd: Double,
    val originalPriceBdt: Double = priceBdt * 1.25,
    val rating: Float = 4.8f,
    val reviewCount: Int = 124,
    val imageUrl: String,
    val imageGallery: List<String> = listOf(imageUrl),
    val description: String,
    val specifications: Map<String, String> = emptyMap(),
    val availableColors: List<String> = listOf("Royal Gold", "Obsidian Black", "Pure Midnight"),
    val availableSizes: List<String> = listOf("S", "M", "L", "XL"),
    val isFlashSale: Boolean = false,
    val flashDiscountPercent: Int = 0,
    val stockQuantity: Int = 18,
    val isDigital: Boolean = false,
    val tags: List<String> = listOf("Luxury", "Trending")
)

data class Category(
    val id: String,
    val title: String,
    val subtitle: String,
    val productCount: Int,
    val iconName: String,
    val imageUrl: String
)

data class SellerStore(
    val id: String,
    val name: String,
    val logoText: String,
    val isVerified: Boolean = true,
    val isFeatured: Boolean = false,
    val rating: Float = 4.9f,
    val followersCount: Int = 12400,
    val commissionRatePercent: Float = 8.5f,
    val cityLocation: String = "Dhaka, Bangladesh",
    val responseTimeText: String = "< 15 mins",
    val description: String = "Curated luxury artisan fashion and bespoke evening wear."
)

data class Review(
    val id: String,
    val authorName: String,
    val rating: Int,
    val dateText: String,
    val comment: String,
    val isVerifiedBuyer: Boolean = true,
    val authorLocation: String = "Dhaka, BD"
)

data class Coupon(
    val code: String,
    val title: String,
    val discountPercent: Int,
    val maxDiscountBdt: Double,
    val minSpendBdt: Double,
    val expiryText: String = "Valid until Eid Season"
)

enum class PaymentCategory {
    BANGLADESH_MOBILE,
    CARD,
    INTERNATIONAL,
    CASH_ON_DELIVERY
}

data class PaymentOption(
    val id: String,
    val name: String,
    val category: PaymentCategory,
    val subtitle: String,
    val isInstant: Boolean = true
)

data class ShippingOption(
    val id: String,
    val carrierName: String,
    val estimatedDeliveryText: String,
    val costBdt: Double,
    val isExpress: Boolean = false
)
