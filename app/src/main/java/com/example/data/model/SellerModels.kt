package com.example.data.model

enum class SellerStatus {
    PENDING, APPROVED, REJECTED, SUSPENDED
}

enum class SellerPlanType {
    FREE, PREMIUM
}

data class SellerKycData(
    val fullName: String = "Sultana Razia",
    val businessName: String = "Crown Horology & Gems",
    val email: String = "sellers@crownhorology.bd",
    val mobileNumber: String = "+880 1819 123456",
    val nationalId: String = "19922691234567891",
    val bankAccountName: String = "Crown Horology BD Limited",
    val bankAccountNumber: String = "1102938475601",
    val bankName: String = "City Bank PLC",
    val branchName: String = "Gulshan Avenue Branch",
    val routingNumber: String = "225261893",
    val mobileBankingNumber: String = "01819123456",
    val storeAddress: String = "Level 4, Pink City Shopping Complex, Gulshan-2, Dhaka",
    val profilePhotoUrl: String = "img_luxury_boutique",
    val storeLogoUrl: String = "img_flash_sale",
    val storeBannerUrl: String = "img_hero_banner"
)

data class SellerPaymentRecord(
    val id: String,
    val date: String,
    val amountBdt: Double,
    val paymentMethod: String,
    val planName: String,
    val invoiceNumber: String,
    val status: String = "SUCCESS"
)

data class SubscriptionPlan(
    val id: String,
    val name: String,
    val priceBdt: Double,
    val productLimit: Int,
    val features: List<String>
)
