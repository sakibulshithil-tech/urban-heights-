package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.local.entities.CartItemEntity
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.RecentSearchEntity
import com.example.data.local.entities.UserProfileEntity
import com.example.data.local.entities.WishlistItemEntity
import com.example.data.model.Category
import com.example.data.model.Coupon
import com.example.data.model.PaymentCategory
import com.example.data.model.PaymentOption
import com.example.data.model.Product
import com.example.data.model.Review
import com.example.data.model.SellerStore
import com.example.data.model.ShippingOption
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow

class MarketplaceRepository(private val db: AppDatabase) {

    // Room DAOs
    val cartItems: Flow<List<CartItemEntity>> = db.cartDao().getAllCartItems()
    val wishlistItems: Flow<List<WishlistItemEntity>> = db.wishlistDao().getAllWishlistItems()
    val ordersHistory: Flow<List<OrderEntity>> = db.orderDao().getAllOrders()
    val userProfile: Flow<UserProfileEntity?> = db.userDao().getUserProfile()
    val recentSearches: Flow<List<RecentSearchEntity>> = db.searchDao().getRecentSearches()

    // Mock Data Collections
    val categories = listOf(
        Category("cat_1", "High Fashion", "Bespoke & Runway Couture", 320, "checkroom", "img_hero_banner"),
        Category("cat_2", "Watches & Jewelry", "Swiss Horology & Fine Gold", 145, "watch", "img_flash_sale"),
        Category("cat_3", "Designer Footwear", "Italian Leather & Sneakers", 210, "steps", "img_luxury_boutique"),
        Category("cat_4", "Handbags & Bags", "Totes, Clutches & Satchels", 185, "shopping_bag", "img_flash_sale"),
        Category("cat_5", "Perfumes & Beauty", "Niche Fragrances & Skincare", 98, "face", "img_hero_banner"),
        Category("cat_6", "Artisanal Silk", "Handcrafted Jamdani & Silk", 160, "palette", "img_luxury_boutique")
    )

    val sellerStores = listOf(
        SellerStore("seller_uh", "Urban Heights Flagship", "UH", isVerified = true, isFeatured = true, rating = 4.98f, followersCount = 48500, cityLocation = "Gulshan, Dhaka"),
        SellerStore("seller_crown", "Crown Horology BD", "CH", isVerified = true, isFeatured = true, rating = 4.92f, followersCount = 18200, cityLocation = "Banani, Dhaka"),
        SellerStore("seller_velvet", "Velvet Atelier Paris", "VA", isVerified = true, isFeatured = false, rating = 4.88f, followersCount = 9400, cityLocation = "Sylhet & Paris"),
        SellerStore("seller_jamdani", "Aarong Luxury Guild", "AG", isVerified = true, isFeatured = true, rating = 4.95f, followersCount = 31000, cityLocation = "Dhanmondi, Dhaka")
    )

    val productsList = listOf(
        Product(
            id = "p_101",
            title = "Royal Sapphire Silk Sherwani with Gold Thread Embroidery",
            brand = "Urban Heights Atelier",
            categoryId = "cat_1",
            sellerId = "seller_uh",
            sellerName = "Urban Heights Flagship",
            isUrbanHeightsDirect = true,
            priceBdt = 48500.0,
            priceUsd = 420.0,
            originalPriceBdt = 58000.0,
            rating = 4.95f,
            reviewCount = 88,
            imageUrl = "img_hero_banner",
            description = "Masterfully handcrafted using 100% pure Mulberry Silk in Dhaka. Features intricate metallic Zari work along the Mandarin collar and cuffs. Ideal for luxury weddings and high-profile galas.",
            specifications = mapOf("Material" to "Pure Mulberry Silk", "Embroidery" to "Hand Zari & Moti", "Fit" to "Tailored Slim Fit", "Origin" to "Dhaka, Bangladesh"),
            isFlashSale = true,
            flashDiscountPercent = 16,
            tags = listOf("Sherwani", "Wedding", "Luxury Silk")
        ),
        Product(
            id = "p_102",
            title = "Chronograph Gold Horology Watch 18K Bezel",
            brand = "Crown Horology",
            categoryId = "cat_2",
            sellerId = "seller_crown",
            sellerName = "Crown Horology BD",
            priceBdt = 125000.0,
            priceUsd = 1080.0,
            originalPriceBdt = 145000.0,
            rating = 4.99f,
            reviewCount = 142,
            imageUrl = "img_flash_sale",
            description = "Precision automatic movement with 42-hour power reserve, sapphire crystal, and 18K solid gold fluted bezel. Water resistant up to 100m.",
            specifications = mapOf("Movement" to "Automatic Caliber UH-90", "Case Size" to "41mm", "Water Resistance" to "100m / 10 ATM", "Warranty" to "5 Years International"),
            isFlashSale = true,
            flashDiscountPercent = 14,
            tags = listOf("Watch", "18K Gold", "Swiss Movement")
        ),
        Product(
            id = "p_103",
            title = "Osprey Midnight Leather Tote Bag with Brass Hardware",
            brand = "Velvet Atelier",
            categoryId = "cat_4",
            sellerId = "seller_velvet",
            sellerName = "Velvet Atelier Paris",
            priceBdt = 32000.0,
            priceUsd = 280.0,
            originalPriceBdt = 39000.0,
            rating = 4.87f,
            reviewCount = 64,
            imageUrl = "img_luxury_boutique",
            description = "Structured full-grain Italian calfskin leather tote bag featuring custom antiqued gold hardware and suede interior lining.",
            specifications = mapOf("Leather" to "Italian Full Grain", "Dimensions" to "38 x 28 x 14 cm", "Closure" to "Magnetic Clasp & Key Lock"),
            tags = listOf("Leather Bag", "Italian Leather")
        ),
        Product(
            id = "p_104",
            title = "Heritage Jamdani Gold Saree (800 Count Thread)",
            brand = "Aarong Guild",
            categoryId = "cat_6",
            sellerId = "seller_jamdani",
            sellerName = "Aarong Luxury Guild",
            priceBdt = 68000.0,
            priceUsd = 590.0,
            originalPriceBdt = 82000.0,
            rating = 4.98f,
            reviewCount = 210,
            imageUrl = "img_hero_banner",
            description = "Woven by master weavers in Narayanganj taking over 3 months. Genuine 800 thread count muslin jamdani with pure silver and gold tested zari motif.",
            specifications = mapOf("Thread Count" to "800 Count Muslin", "Weave Time" to "90 Days Handloom", "Certified" to "GI Certified Jamdani"),
            tags = listOf("Jamdani", "Heritage", "Saree")
        ),
        Product(
            id = "p_105",
            title = "Imperial Oud & Rose EDP Niche Fragrance 100ml",
            brand = "Urban Heights Atelier",
            categoryId = "cat_5",
            sellerId = "seller_uh",
            sellerName = "Urban Heights Flagship",
            isUrbanHeightsDirect = true,
            priceBdt = 18500.0,
            priceUsd = 160.0,
            originalPriceBdt = 22000.0,
            rating = 4.90f,
            reviewCount = 95,
            imageUrl = "img_flash_sale",
            description = "Extrait de Parfum containing rare Sylheti Aged Agarwood (Oud) distilled with Taif Rose and Creamy Sandalwood.",
            specifications = mapOf("Concentration" to "Extrait de Parfum (30%)", "Oud Origin" to "Sylhet, Bangladesh", "Volume" to "100 ml / 3.4 fl oz"),
            tags = listOf("Niche Perfume", "Sylhet Oud")
        ),
        Product(
            id = "p_106",
            title = "Handmade Italian Calfskin Leather Oxford Shoes",
            brand = "Velvet Atelier",
            categoryId = "cat_3",
            sellerId = "seller_velvet",
            sellerName = "Velvet Atelier Paris",
            priceBdt = 28500.0,
            priceUsd = 245.0,
            originalPriceBdt = 35000.0,
            rating = 4.85f,
            reviewCount = 49,
            imageUrl = "img_luxury_boutique",
            description = "Goodyear welted oxford dress shoes with hand-burnished patina finish and ergonomic leather sole cushion.",
            specifications = mapOf("Construction" to "Goodyear Welted", "Upper" to "French Calfskin", "Sole" to "Genuine Leather"),
            tags = listOf("Footwear", "Oxbridge")
        )
    )

    val sampleReviews = listOf(
        Review("r1", "Nusrat Jahan", 5, "2 days ago", "The Royal Sapphire Sherwani is breathtaking! Wore it for my brother's wedding in Dhaka and received countless compliments. Ultra fast delivery by Pathao Courier!"),
        Review("r2", "Tariqul Islam", 5, "1 week ago", "Authentic 18K Gold Chronograph watch. Verified seller Crown Horology provided certificate of authenticity. 10/10 service."),
        Review("r3", "Dr. Alim Chowdhury", 5, "3 weeks ago", "Jamdani saree reached London within 4 business days via DHL Express. Truly world class Bangladeshi craftsmanship!")
    )

    val availableCoupons = listOf(
        Coupon("LUXURY20", "20% Off Season Pass", 20, 10000.0, 25000.0),
        Coupon("EIDGIFT1000", "৳1,000 Flat Bonus", 10, 1000.0, 8000.0),
        Coupon("URBANFIRST", "15% Welcome Discount", 15, 5000.0, 10000.0)
    )

    val paymentOptions = listOf(
        PaymentOption("bkash", "bKash Mobile Banking", PaymentCategory.BANGLADESH_MOBILE, "Instant Payment via 017XXXXXXX"),
        PaymentOption("nagad", "Nagad Digital Healthcare & Pay", PaymentCategory.BANGLADESH_MOBILE, "Instant Mobile Money"),
        PaymentOption("rocket", "DBBL Rocket", PaymentCategory.BANGLADESH_MOBILE, "Dutch-Bangla Mobile Pay"),
        PaymentOption("upay", "Upay Digital", PaymentCategory.BANGLADESH_MOBILE, "UCB Digital Wallet"),
        PaymentOption("card_local", "Visa / MasterCard / AMEX", PaymentCategory.CARD, "City Bank / EBL / Standard Chartered"),
        PaymentOption("stripe_int", "Stripe International", PaymentCategory.INTERNATIONAL, "Credit / Debit Cards Worldwide"),
        PaymentOption("paypal", "PayPal Express", PaymentCategory.INTERNATIONAL, "USD / EUR Global Checkout"),
        PaymentOption("cod", "Cash on Delivery (COD)", PaymentCategory.CASH_ON_DELIVERY, "Pay when package arrives in Bangladesh")
    )

    val shippingCarriers = listOf(
        ShippingOption("steadfast", "Steadfast Courier Express", "1 - 2 Business Days in BD", 120.0, isExpress = true),
        ShippingOption("pathao", "Pathao Courier VIP", "Same Day in Dhaka Metro", 150.0, isExpress = true),
        ShippingOption("redx", "RedX Logistics", "2 - 3 Business Days", 100.0),
        ShippingOption("paperfly", "Paperfly Nationwide", "2 - 4 Business Days", 90.0),
        ShippingOption("dhl_int", "DHL Global Express", "3 - 5 Days Worldwide", 2500.0, isExpress = true)
    )

    // Room DB Mutations
    suspend fun addToCart(product: Product, color: String, size: String, qty: Int = 1) {
        val cartItem = CartItemEntity(
            productId = product.id,
            title = product.title,
            brand = product.brand,
            sellerName = product.sellerName,
            priceBdt = product.priceBdt,
            priceUsd = product.priceUsd,
            originalPriceBdt = product.originalPriceBdt,
            imageUrl = product.imageUrl,
            selectedColor = color,
            selectedSize = size,
            quantity = qty
        )
        db.cartDao().insertOrUpdateItem(cartItem)
    }

    suspend fun deleteCartItem(productId: String) {
        db.cartDao().deleteCartItem(productId)
    }

    suspend fun clearCart() {
        db.cartDao().clearCart()
    }

    suspend fun toggleWishlist(product: Product) {
        val isItemWishlisted = db.wishlistDao().isWishlisted(product.id).firstOrNull() ?: false
        if (isItemWishlisted) {
            db.wishlistDao().removeFromWishlist(product.id)
        } else {
            db.wishlistDao().addToWishlist(
                WishlistItemEntity(
                    productId = product.id,
                    title = product.title,
                    brand = product.brand,
                    priceBdt = product.priceBdt,
                    priceUsd = product.priceUsd,
                    rating = product.rating,
                    imageUrl = product.imageUrl
                )
            )
        }
    }

    suspend fun placeOrder(
        cartList: List<CartItemEntity>,
        totalBdt: Double,
        paymentMethodName: String,
        carrierName: String,
        address: String
    ): OrderEntity {
        val orderId = "UH-" + (100000..999999).random()
        val itemsSummary = cartList.joinToString(", ") { "${it.title} (x${it.quantity})" }
        val order = OrderEntity(
            orderId = orderId,
            itemsSummary = itemsSummary,
            totalBdt = totalBdt,
            paymentMethod = paymentMethodName,
            paymentStatus = if (paymentMethodName.contains("COD")) "Pending on Delivery" else "Paid & Verified",
            orderStatus = "Processing in Gulshan Fulfillment Center",
            trackingCarrier = carrierName,
            trackingNumber = "BD-" + (10000..99999).random(),
            deliveryAddress = address
        )
        db.orderDao().insertOrder(order)
        db.cartDao().clearCart()
        return order
    }

    suspend fun addRecentSearch(query: String) {
        if (query.isNotBlank()) {
            db.searchDao().addSearch(RecentSearchEntity(query = query.trim()))
        }
    }

    suspend fun initDefaultProfileIfNeeded() {
        val profile = db.userDao().getUserProfile().firstOrNull()
        if (profile == null) {
            db.userDao().saveUserProfile(
                UserProfileEntity(
                    userId = "user_main",
                    fullName = "Tahmidur Rahman",
                    email = "tahmid.luxury@urbanheights.com",
                    phone = "+880 1711 987654",
                    walletBalanceBdt = 12500.0,
                    loyaltyPoints = 1480,
                    preferredCurrency = "BDT",
                    preferredLanguage = "EN",
                    defaultAddress = "House 42, Road 11, Block D, Banani, Dhaka - 1213, Bangladesh"
                )
            )
        }
    }
}
