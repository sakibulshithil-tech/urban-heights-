package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.entities.CartItemEntity
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.RecentSearchEntity
import com.example.data.local.entities.UserProfileEntity
import com.example.data.local.entities.WishlistItemEntity
import com.example.data.model.Category
import com.example.data.model.Coupon
import com.example.data.model.PaymentOption
import com.example.data.model.Product
import com.example.data.model.SellerKycData
import com.example.data.model.SellerPaymentRecord
import com.example.data.model.SellerPlanType
import com.example.data.model.SellerStatus
import com.example.data.model.SellerStore
import com.example.data.model.ShippingOption
import com.example.data.model.SubscriptionPlan
import com.example.data.repository.MarketplaceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class Screen {
    HOME,
    CATEGORIES,
    PRODUCT_LISTING,
    PRODUCT_DETAIL,
    CART,
    CHECKOUT,
    ORDER_CONFIRMATION,
    BUYER_DASHBOARD,
    SELLER_DASHBOARD,
    ADMIN_DASHBOARD,
    SELLER_STORE_DETAIL,
    AI_STYLIST,
    HELP_CENTER,
    CONTACT_US,
    SUPPORT_TICKETS
}

class MarketplaceViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    val repository = MarketplaceRepository(db)

    // Navigation State
    private val _currentScreen = MutableStateFlow(Screen.HOME)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Selected Items for Details
    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    private val _selectedSeller = MutableStateFlow<SellerStore?>(null)
    val selectedSeller: StateFlow<SellerStore?> = _selectedSeller.asStateFlow()

    private val _lastPlacedOrder = MutableStateFlow<OrderEntity?>(null)
    val lastPlacedOrder: StateFlow<OrderEntity?> = _lastPlacedOrder.asStateFlow()

    // Search & Filters
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategoryId = MutableStateFlow<String?>(null)
    val selectedCategoryId: StateFlow<String?> = _selectedCategoryId.asStateFlow()

    private val _maxPriceFilterBdt = MutableStateFlow(150000.0)
    val maxPriceFilterBdt: StateFlow<Double> = _maxPriceFilterBdt.asStateFlow()

    private val _selectedBrandFilter = MutableStateFlow<String?>(null)
    val selectedBrandFilter: StateFlow<String?> = _selectedBrandFilter.asStateFlow()

    // App Preferences
    private val _selectedCurrency = MutableStateFlow("BDT") // BDT or USD
    val selectedCurrency: StateFlow<String> = _selectedCurrency.asStateFlow()

    private val _selectedLanguage = MutableStateFlow("EN") // EN or BN
    val selectedLanguage: StateFlow<String> = _selectedLanguage.asStateFlow()

    // Coupon & Checkout
    private val _appliedCoupon = MutableStateFlow<Coupon?>(null)
    val appliedCoupon: StateFlow<Coupon?> = _appliedCoupon.asStateFlow()

    private val _couponInput = MutableStateFlow("")
    val couponInput: StateFlow<String> = _couponInput.asStateFlow()

    private val _selectedPayment = MutableStateFlow(repository.paymentOptions.first())
    val selectedPayment: StateFlow<PaymentOption> = _selectedPayment.asStateFlow()

    private val _selectedShipping = MutableStateFlow(repository.shippingCarriers.first())
    val selectedShipping: StateFlow<ShippingOption> = _selectedShipping.asStateFlow()

    private val _shippingAddress = MutableStateFlow("House 42, Road 11, Block D, Banani, Dhaka - 1213, Bangladesh")
    val shippingAddress: StateFlow<String> = _shippingAddress.asStateFlow()

    // Seller & Admin System State
    private val _sellerStatus = MutableStateFlow(SellerStatus.APPROVED)
    val sellerStatus: StateFlow<SellerStatus> = _sellerStatus.asStateFlow()

    private val _sellerPlanType = MutableStateFlow(SellerPlanType.FREE)
    val sellerPlanType: StateFlow<SellerPlanType> = _sellerPlanType.asStateFlow()

    private val _sellerProductLimit = MutableStateFlow(5)
    val sellerProductLimit: StateFlow<Int> = _sellerProductLimit.asStateFlow()

    private val _sellerProductsCount = MutableStateFlow(5) // Default 5 items to trigger free limit notice
    val sellerProductsCount: StateFlow<Int> = _sellerProductsCount.asStateFlow()

    private val _sellerKycData = MutableStateFlow(SellerKycData())
    val sellerKycData: StateFlow<SellerKycData> = _sellerKycData.asStateFlow()

    private val _premiumPlanPriceBdt = MutableStateFlow(200.0)
    val premiumPlanPriceBdt: StateFlow<Double> = _premiumPlanPriceBdt.asStateFlow()

    private val _sellerPaymentHistory = MutableStateFlow<List<SellerPaymentRecord>>(emptyList())
    val sellerPaymentHistory: StateFlow<List<SellerPaymentRecord>> = _sellerPaymentHistory.asStateFlow()

    private val _subscriptionPlans = MutableStateFlow(
        listOf(
            SubscriptionPlan(
                id = "free_plan",
                name = "Free Seller Plan",
                priceBdt = 0.0,
                productLimit = 5,
                features = listOf("5 Product Listings", "Store Dashboard", "Basic Analytics", "Chat with Buyers", "Order Management")
            ),
            SubscriptionPlan(
                id = "premium_plan",
                name = "Premium Seller Plan",
                priceBdt = 200.0,
                productLimit = 100,
                features = listOf("Upload up to 100 Products", "Priority Search Ranking", "Premium Seller Badge", "Featured Store Eligibility", "Advanced Sales Analytics", "Promotional Campaign Access", "Faster Seller Support")
            )
        )
    )
    val subscriptionPlans: StateFlow<List<SubscriptionPlan>> = _subscriptionPlans.asStateFlow()

    private val _sellerAlertMessage = MutableStateFlow<String?>(null)
    val sellerAlertMessage: StateFlow<String?> = _sellerAlertMessage.asStateFlow()

    // ==========================================
    // CUSTOMER HELP CENTER & LIVE CHAT SYSTEM STATE
    // ==========================================
    private val _isLiveChatOpen = MutableStateFlow(false)
    val isLiveChatOpen: StateFlow<Boolean> = _isLiveChatOpen.asStateFlow()

    private val _isHumanAgentTransferred = MutableStateFlow(false)
    val isHumanAgentTransferred: StateFlow<Boolean> = _isHumanAgentTransferred.asStateFlow()

    private val _isAiSupportEnabled = MutableStateFlow(true)
    val isAiSupportEnabled: StateFlow<Boolean> = _isAiSupportEnabled.asStateFlow()

    private val _isVideoCallSupportEnabled = MutableStateFlow(true)
    val isVideoCallSupportEnabled: StateFlow<Boolean> = _isVideoCallSupportEnabled.asStateFlow()

    private val _supportLanguage = MutableStateFlow("EN") // "EN" or "BN"
    val supportLanguage: StateFlow<String> = _supportLanguage.asStateFlow()

    private val _csatSubmitted = MutableStateFlow(false)
    val csatSubmitted: StateFlow<Boolean> = _csatSubmitted.asStateFlow()

    private val _broadcastAnnouncement = MutableStateFlow<String?>(
        "⚡ EID SURPRISE: Free Home Express Courier Delivery on all luxury orders above ৳15,000! 24/7 Helpline Open."
    )
    val broadcastAnnouncement: StateFlow<String?> = _broadcastAnnouncement.asStateFlow()

    private val _activeSupportAgent = MutableStateFlow(
        SupportAgent(
            id = "agent_shuvo_01",
            name = "Shuvo Rahman",
            role = "Senior VIP Concierge & Escalations Specialist",
            avatarUrl = "img_luxury_boutique",
            isOnline = true,
            rating = 4.95,
            responseTimeMinutes = 2
        )
    )
    val activeSupportAgent: StateFlow<SupportAgent> = _activeSupportAgent.asStateFlow()

    private val _supportChatMessages = MutableStateFlow<List<SupportChatMessage>>(
        listOf(
            SupportChatMessage(
                id = "chat_welcome_01",
                sender = ChatSender.AI_BOT,
                text = "Welcome to Urban Heights VIP Help Desk! I am your 24/7 AI Concierge powered by Google Gemini. How may I assist you with your orders, bKash payments, or returns today?\n\nস্বাগতম! আপনি কি বাংলায় সাহায্য চান?",
                timestamp = "10:00 AM",
                isRead = true
            )
        )
    )
    val supportChatMessages: StateFlow<List<SupportChatMessage>> = _supportChatMessages.asStateFlow()

    private val _supportTickets = MutableStateFlow<List<SupportTicket>>(
        listOf(
            SupportTicket(
                id = "TCK-88201",
                category = TicketCategory.ORDER_ISSUE,
                subject = "Order #UH-982103 SteadFast Courier Delivery Status",
                description = "I placed an order for the Crown Horology Chronograph 3 days ago. Requesting expedited courier dispatch.",
                status = TicketStatus.IN_PROGRESS,
                priority = "High",
                createdAt = "2026-07-22 14:30",
                updatedAt = "2026-07-23 09:15",
                replies = listOf(
                    TicketReply(
                        id = "r_1",
                        senderName = "Shuvo Rahman (Agent)",
                        senderType = "SUPPORT AGENT",
                        message = "Hello Tahmidur! Your parcel is currently in transit with Steadfast Express (Tracking ID: SF-8839201). Delivery expected within 24 hours.",
                        timestamp = "2026-07-23 09:15"
                    )
                ),
                attachments = listOf("https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500")
            ),
            SupportTicket(
                id = "TCK-88104",
                category = TicketCategory.REFUND_REQUEST,
                subject = "bKash Double Cashback Offer Verification",
                description = "Inquired about bKash 10% instant cashback credit for order #UH-982100.",
                status = TicketStatus.RESOLVED,
                priority = "Normal",
                createdAt = "2026-07-20 11:00",
                updatedAt = "2026-07-20 16:20",
                replies = listOf(
                    TicketReply(
                        id = "r_2",
                        senderName = "Nusrat Jahan (Finance Support)",
                        senderType = "SUPPORT AGENT",
                        message = "Cashback of ৳1,200 has been successfully credited directly to your bKash wallet account.",
                        timestamp = "2026-07-20 16:20"
                    )
                )
            )
        )
    )
    val supportTickets: StateFlow<List<SupportTicket>> = _supportTickets.asStateFlow()

    private val _faqList = MutableStateFlow<List<FaqItem>>(
        listOf(
            FaqItem(
                id = "faq_01",
                category = "Order & Delivery",
                questionEn = "How long does courier shipping take across Bangladesh?",
                questionBn = "বাংলাদেশজুড়ে ডেলিভারি হতে কত সময় লাগে?",
                answerEn = "Dhaka City inside metro areas takes 24 hours (Home Express). Outside Dhaka and divisional districts take 48-72 hours via SteadFast or Pathao Courier.",
                answerBn = "ঢাকা সিটির ভেতরে ২৪ ঘন্টার মধ্যে হোম ডেলিভারি করা হয়। ঢাকার বাইরে ৪৮-৭২ ঘন্টার মধ্যে ডেলিভারি সম্পন্ন হয়।",
                isFeatured = true
            ),
            FaqItem(
                id = "faq_02",
                category = "Payment Issues",
                questionEn = "What payment options are supported on Urban Heights?",
                questionBn = "আর্বান হাইটসে কি কি পেমেন্ট মাধ্যম সমর্থিত?",
                answerEn = "We support bKash Direct Gateway, Nagad, DBBL Rocket, Visa, MasterCard, American Express, and Cash on Delivery (COD with open-box verification).",
                answerBn = "বিকাশ, নগদ, রকেট, ভিসা, মাস্টারকার্ড, আমেরিকান এক্সপ্রেস এবং ক্যাশ অন ডেলিভারি সুবিধা রয়েছে।",
                isFeatured = true
            ),
            FaqItem(
                id = "faq_03",
                category = "Refund & Return",
                questionEn = "What is the 7-day Hassel-Free Return Policy?",
                questionBn = "৭ দিনের রিটার্ন নীতি কীভাবে কাজ করে?",
                answerEn = "If a product is damaged, incorrect, or defective, initiate a return ticket within 7 days. Our courier will pick up from your doorstep and process a 100% full refund.",
                answerBn = "পণ্য নষ্ট, ভুল বা ত্রুটিপূর্ণ হলে ৭ দিনের মধ্যে রিটার্ন টিকিট খুলুন। আমাদের কুরিয়ার টিম আপনার বাসা থেকে পণ্য সংগ্রহ করবে এবং ১০০% রিফান্ড দেওয়া হবে।",
                isFeatured = true
            ),
            FaqItem(
                id = "faq_04",
                category = "Seller Support",
                questionEn = "How do I upgrade from Free Seller Plan (5 items) to Premium Plan (100 items)?",
                questionBn = "ফ্রি সেলার প্ল্যান থেকে প্রিমিয়াম প্ল্যানে কীভাবে আপগ্রেড করব?",
                answerEn = "Go to your Seller Hub dashboard and tap 'Upgrade Plan (৳200)'. Complete payment via bKash, Nagad or Card to instantly expand your product limit to 100 listings.",
                answerBn = "সেলার হাবে গিয়ে 'Upgrade Plan (৳200)' চাপুন এবং বিকাশ/নগদে পেমেন্ট সম্পন্ন করলেই ১০০টি প্রোডাক্ট আপলোডের লিমিট চালু হয়ে যাবে।",
                isFeatured = true
            ),
            FaqItem(
                id = "faq_05",
                category = "Product Warranty",
                questionEn = "Are luxury timepieces and electronics covered under official warranty?",
                questionBn = "ঘড়ি ও ইলেকট্রনিক্সে কি অফিশিয়াল ওয়ারেন্টি আছে?",
                answerEn = "Yes! All authentic luxury timepieces carry a 2-Year Official Brand International Warranty serviced directly by Urban Heights Authorized Service Guild.",
                answerBn = "হ্যাঁ, সমস্ত ব্র্যান্ডেড ওয়াচে ২ বছরের অফিশিয়াল ইন্টারন্যাশনাল ওয়ারেন্টি প্রদান করা হয়।",
                isFeatured = false
            ),
            FaqItem(
                id = "faq_06",
                category = "Account & Login",
                questionEn = "How can I update my shipping addresses or phone number?",
                questionBn = "আমার ডেলিভারি ঠিকানা বা মোবাইল নম্বর কীভাবে পরিবর্তন করব?",
                answerEn = "Navigate to Account Dashboard > Saved Delivery Addresses to add or edit multiple addresses for Banani, Gulshan, Chittagong, Sylhet, etc.",
                answerBn = "অ্যাকাউন্ট ড্যাশবোর্ড থেকে সহজেই আপনার ঠিকানা যুক্ত বা পরিবর্তন করতে পারবেন।",
                isFeatured = false
            )
        )
    )
    val faqList: StateFlow<List<FaqItem>> = _faqList.asStateFlow()

    private val _callbackRequests = MutableStateFlow<List<CallbackRequest>>(emptyList())
    val callbackRequests: StateFlow<List<CallbackRequest>> = _callbackRequests.asStateFlow()

    // Room Flows
    val cartItems: StateFlow<List<CartItemEntity>> = repository.cartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val wishlistItems: StateFlow<List<WishlistItemEntity>> = repository.wishlistItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val ordersHistory: StateFlow<List<OrderEntity>> = repository.ordersHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userProfile: StateFlow<UserProfileEntity?> = repository.userProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val recentSearches: StateFlow<List<RecentSearchEntity>> = repository.recentSearches
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // AI Stylist Chat
    private val _aiMessages = MutableStateFlow<List<Pair<String, Boolean>>>(
        listOf(
            "Hello! I am your Urban Heights AI Fashion Stylist. How can I assist with your luxury shopping today in Bangladesh or worldwide?" to false
        )
    )
    val aiMessages: StateFlow<List<Pair<String, Boolean>>> = _aiMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    // Filtered Products
    val filteredProducts: StateFlow<List<Product>> = combine(
        _searchQuery,
        _selectedCategoryId,
        _maxPriceFilterBdt,
        _selectedBrandFilter
    ) { query, categoryId, maxPrice, brand ->
        repository.productsList.filter { product ->
            val matchesQuery = query.isBlank() ||
                    product.title.contains(query, ignoreCase = true) ||
                    product.brand.contains(query, ignoreCase = true) ||
                    product.tags.any { it.contains(query, ignoreCase = true) }
            val matchesCategory = categoryId == null || product.categoryId == categoryId
            val matchesPrice = product.priceBdt <= maxPrice
            val matchesBrand = brand == null || product.brand.equals(brand, ignoreCase = true)

            matchesQuery && matchesCategory && matchesPrice && matchesBrand
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), repository.productsList)

    init {
        viewModelScope.launch {
            repository.initDefaultProfileIfNeeded()
            _selectedProduct.value = repository.productsList.first()
        }
    }

    // Navigation Actions
    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
    }

    fun openProductDetail(product: Product) {
        _selectedProduct.value = product
        _currentScreen.value = Screen.PRODUCT_DETAIL
    }

    fun openSellerStore(seller: SellerStore) {
        _selectedSeller.value = seller
        _currentScreen.value = Screen.SELLER_STORE_DETAIL
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.length > 2) {
            viewModelScope.launch { repository.addRecentSearch(query) }
        }
    }

    fun selectCategory(categoryId: String?) {
        _selectedCategoryId.value = categoryId
        _currentScreen.value = Screen.PRODUCT_LISTING
    }

    fun setCurrency(curr: String) {
        _selectedCurrency.value = curr
    }

    fun setMaxPriceFilterBdt(price: Double) {
        _maxPriceFilterBdt.value = price
    }

    fun setLanguage(lang: String) {
        _selectedLanguage.value = lang
    }

    // Cart Actions
    fun addToCart(product: Product, color: String = "Royal Gold", size: String = "L", qty: Int = 1) {
        viewModelScope.launch {
            repository.addToCart(product, color, size, qty)
        }
    }

    fun deleteCartItem(productId: String) {
        viewModelScope.launch {
            repository.deleteCartItem(productId)
        }
    }

    fun toggleWishlist(product: Product) {
        viewModelScope.launch {
            repository.toggleWishlist(product)
        }
    }

    // Coupon Action
    fun setCouponInput(text: String) {
        _couponInput.value = text
    }

    fun applyCoupon() {
        val code = _couponInput.value.trim().uppercase()
        val coupon = repository.availableCoupons.find { it.code.equals(code, ignoreCase = true) }
        _appliedCoupon.value = coupon
    }

    fun removeCoupon() {
        _appliedCoupon.value = null
        _couponInput.value = ""
    }

    // Shipping & Payment selection
    fun selectPayment(payment: PaymentOption) {
        _selectedPayment.value = payment
    }

    fun selectShipping(shipping: ShippingOption) {
        _selectedShipping.value = shipping
    }

    fun updateAddress(address: String) {
        _shippingAddress.value = address
    }

    // Checkout
    fun placeOrder() {
        viewModelScope.launch {
            val currentCart = cartItems.value
            if (currentCart.isNotEmpty()) {
                val cartSubtotal = currentCart.sumOf { it.priceBdt * it.quantity }
                val discount = _appliedCoupon.value?.let {
                    (cartSubtotal * (it.discountPercent / 100.0)).coerceAtMost(it.maxDiscountBdt)
                } ?: 0.0
                val shippingCost = _selectedShipping.value.costBdt
                val grandTotal = (cartSubtotal - discount + shippingCost).coerceAtLeast(0.0)

                val order = repository.placeOrder(
                    cartList = currentCart,
                    totalBdt = grandTotal,
                    paymentMethodName = _selectedPayment.value.name,
                    carrierName = _selectedShipping.value.carrierName,
                    address = _shippingAddress.value
                )
                _lastPlacedOrder.value = order
                _appliedCoupon.value = null
                _currentScreen.value = Screen.ORDER_CONFIRMATION
            }
        }
    }

    // AI Stylist Prompt
    fun sendAiMessage(userPrompt: String) {
        if (userPrompt.isBlank()) return
        val currentList = _aiMessages.value.toMutableList()
        currentList.add(userPrompt to true) // user message
        _aiMessages.value = currentList
        _isAiLoading.value = true

        viewModelScope.launch {
            kotlinx.coroutines.delay(1200) // realistic AI response delay
            val aiResponse = generateAiResponseForQuery(userPrompt)
            val updatedList = _aiMessages.value.toMutableList()
            updatedList.add(aiResponse to false) // AI message
            _aiMessages.value = updatedList
            _isAiLoading.value = false
        }
    }

    private fun generateAiResponseForQuery(prompt: String): String {
        val p = prompt.lowercase()
        return when {
            p.contains("sherwani") || p.contains("wedding") || p.contains("eid") ->
                "For luxury weddings and Eid galas in Dhaka, I highly recommend our flagship Royal Sapphire Silk Sherwani with Gold Zari embroidery (৳48,500). Pair it with handcrafted Italian leather footwear and a luxury horology watch from Crown Horology."
            p.contains("saree") || p.contains("jamdani") ->
                "Our 800 Thread Count Heritage Jamdani Saree (৳68,000) from Aarong Luxury Guild is woven by master artisans in Narayanganj. It features GI-certified pure silver and tested gold zari work!"
            p.contains("watch") || p.contains("gold") ->
                "Explore the Chronograph Gold Horology Watch (৳125,000) by Crown Horology. Features a Swiss automatic caliber, 18K solid gold bezel, and 5-year international warranty."
            p.contains("payment") || p.contains("bkash") || p.contains("nagad") ->
                "Urban Heights supports instant bKash, Nagad, Rocket, Upay, Visa/Mastercard/Amex, Cash on Delivery across all 64 districts in Bangladesh, as well as Stripe and PayPal internationally!"
            else ->
                "Urban Heights curates top tier ultra-luxury products from verified multi-vendor stores across Bangladesh & Paris. Let me know if you need sizing advice, courier tracking, or personalized gift styling!"
        }
    }

    // Seller & Admin Business Logic Actions
    fun submitSellerRegistration(kyc: SellerKycData) {
        _sellerKycData.value = kyc
        _sellerStatus.value = SellerStatus.PENDING
        _sellerAlertMessage.value = "Your seller account application has been submitted and is pending Admin verification."
    }

    fun upgradeSellerPlan(paymentMethod: String) {
        val price = _premiumPlanPriceBdt.value
        _sellerPlanType.value = SellerPlanType.PREMIUM
        _sellerProductLimit.value = 100
        
        val inv = "INV-" + (10000..99999).random()
        val record = SellerPaymentRecord(
            id = "pay_" + (1000..9999).random(),
            date = "2026-07-24",
            amountBdt = price,
            paymentMethod = paymentMethod,
            planName = "Premium Seller Plan (100 Products)",
            invoiceNumber = inv,
            status = "SUCCESS"
        )
        val currentHistory = _sellerPaymentHistory.value.toMutableList()
        currentHistory.add(0, record)
        _sellerPaymentHistory.value = currentHistory
        _sellerAlertMessage.value = "Seller Account upgraded to Premium! Limit increased to 100 products. Invoice $inv generated."
    }

    fun addNewSellerProduct(title: String, priceBdt: Double): Boolean {
        if (_sellerProductsCount.value >= _sellerProductLimit.value) {
            _sellerAlertMessage.value = "You have reached your free listing limit. Upgrade your seller plan to continue adding more products."
            return false
        }
        _sellerProductsCount.value += 1
        _sellerAlertMessage.value = "Product '$title' successfully listed on Urban Heights!"
        return true
    }

    fun clearSellerAlertMessage() {
        _sellerAlertMessage.value = null
    }

    // Admin Control Actions
    fun adminApproveSeller() {
        _sellerStatus.value = SellerStatus.APPROVED
    }

    fun adminRejectSeller() {
        _sellerStatus.value = SellerStatus.REJECTED
    }

    fun adminSuspendSeller() {
        _sellerStatus.value = SellerStatus.SUSPENDED
    }

    fun adminRestoreSeller() {
        _sellerStatus.value = SellerStatus.APPROVED
    }

    fun adminChangeSellerPlan(planType: SellerPlanType, limit: Int) {
        _sellerPlanType.value = planType
        _sellerProductLimit.value = limit
    }

    fun adminUpdatePremiumPrice(newPrice: Double) {
        _premiumPlanPriceBdt.value = newPrice
    }

    fun adminCreateSubscriptionPlan(name: String, priceBdt: Double, productLimit: Int, features: List<String>) {
        val newPlan = SubscriptionPlan(
            id = "plan_" + System.currentTimeMillis(),
            name = name,
            priceBdt = priceBdt,
            productLimit = productLimit,
            features = features
        )
        val list = _subscriptionPlans.value.toMutableList()
        list.add(newPlan)
        _subscriptionPlans.value = list
    }

    // ==========================================
    // SUPPORT & LIVE CHAT ACTION METHODS
    // ==========================================
    fun openLiveChat() {
        _isLiveChatOpen.value = true
    }

    fun closeLiveChat() {
        _isLiveChatOpen.value = false
    }

    fun toggleSupportLanguage() {
        _supportLanguage.value = if (_supportLanguage.value == "EN") "BN" else "EN"
    }

    fun sendSupportChatMessage(text: String, attachmentUrl: String? = null, isVoice: Boolean = false) {
        val userMsg = SupportChatMessage(
            id = "msg_" + System.currentTimeMillis(),
            sender = ChatSender.USER,
            text = text,
            timestamp = "10:05 AM",
            attachmentUrl = attachmentUrl,
            isVoiceMessage = isVoice,
            isRead = true,
            language = _supportLanguage.value
        )

        val updated = _supportChatMessages.value.toMutableList()
        updated.add(userMsg)
        _supportChatMessages.value = updated

        // Generate response (AI or Agent)
        viewModelScope.launch {
            kotlinx.coroutines.delay(1000)
            val replyText = if (_isHumanAgentTransferred.value) {
                if (_supportLanguage.value == "BN") {
                    "ধন্যবাদ যোগাযোগ করার জন্য। আপনার সার্ভিস টিকিটের তথ্য যাচাই করা হয়েছে, আমি এখনই বিষয়টির ব্যবস্থা নিচ্ছি।"
                } else {
                    "Thank you for contacting Urban Heights VIP Concierge! Agent Shuvo Rahman here. I am reviewing your order details and resolving this immediately."
                }
            } else {
                if (text.contains("bKash", ignoreCase = true) || text.contains("payment", ignoreCase = true)) {
                    "For bKash payments, use 'bKash Direct Gateway' at checkout or scan our merchant QR. Need manual verification? Reply with your bKash TxnID!"
                } else if (text.contains("return", ignoreCase = true) || text.contains("refund", ignoreCase = true)) {
                    "Our 7-Day Free Doorstep Return Policy applies to all items. You can tap 'Create Support Ticket' to request instant courier pickup!"
                } else {
                    "I am analyzing your inquiry with Google Gemini. Our agent Shuvo is also on standby if you wish to transfer to live human support."
                }
            }

            val replyMsg = SupportChatMessage(
                id = "reply_" + System.currentTimeMillis(),
                sender = if (_isHumanAgentTransferred.value) ChatSender.HUMAN_AGENT else ChatSender.AI_BOT,
                text = replyText,
                timestamp = "10:06 AM",
                isRead = true,
                language = _supportLanguage.value
            )
            val listWithReply = _supportChatMessages.value.toMutableList()
            listWithReply.add(replyMsg)
            _supportChatMessages.value = listWithReply
        }
    }

    fun transferChatToHumanAgent() {
        _isHumanAgentTransferred.value = true
        val notificationMsg = SupportChatMessage(
            id = "msg_transferred_" + System.currentTimeMillis(),
            sender = ChatSender.HUMAN_AGENT,
            text = "⚡ CONCIERGE CONNECTED: You are now connected directly with Senior Agent Shuvo Rahman (+8801700000000). Average response time: < 2 minutes.",
            timestamp = "10:06 AM",
            isRead = true
        )
        val updated = _supportChatMessages.value.toMutableList()
        updated.add(notificationMsg)
        _supportChatMessages.value = updated
    }

    fun submitCsatRating(rating: Int, comment: String) {
        _csatSubmitted.value = true
        val thankYouMsg = SupportChatMessage(
            id = "msg_csat_" + System.currentTimeMillis(),
            sender = ChatSender.HUMAN_AGENT,
            text = "🌟 Thank you for rating our support $rating/5 Stars! Your feedback helps us maintain world-class service standards.",
            timestamp = "10:07 AM",
            isRead = true
        )
        val updated = _supportChatMessages.value.toMutableList()
        updated.add(thankYouMsg)
        _supportChatMessages.value = updated
    }

    fun createSupportTicket(
        category: TicketCategory,
        subject: String,
        description: String,
        priority: String = "Normal",
        attachmentUrl: String? = null
    ) {
        val newId = "TCK-" + (88000 + (100..999).random())
        val now = "2026-07-24 10:08"
        val newTicket = SupportTicket(
            id = newId,
            category = category,
            subject = subject,
            description = description,
            status = TicketStatus.OPEN,
            priority = priority,
            createdAt = now,
            updatedAt = now,
            replies = listOf(
                TicketReply(
                    id = "reply_init",
                    senderName = "Urban Heights Auto-Dispatcher",
                    senderType = "SYSTEM",
                    message = "Ticket #$newId received and assigned to Tier-1 VIP Escalations Team. You will receive email & SMS updates shortly.",
                    timestamp = now
                )
            ),
            attachments = if (attachmentUrl != null) listOf(attachmentUrl) else emptyList()
        )

        val updated = _supportTickets.value.toMutableList()
        updated.add(0, newTicket)
        _supportTickets.value = updated
    }

    fun replyToSupportTicket(ticketId: String, messageText: String) {
        val tickets = _supportTickets.value.toMutableList()
        val index = tickets.indexOfFirst { it.id == ticketId }
        if (index != -1) {
            val t = tickets[index]
            val now = "2026-07-24 10:10"
            val newReply = TicketReply(
                id = "r_" + System.currentTimeMillis(),
                senderName = "Tahmidur Rahman (Customer)",
                senderType = "USER",
                message = messageText,
                timestamp = now
            )
            val updatedReplies = t.replies.toMutableList()
            updatedReplies.add(newReply)

            val updatedTicket = t.copy(
                replies = updatedReplies,
                updatedAt = now,
                status = TicketStatus.PENDING
            )
            tickets[index] = updatedTicket
            _supportTickets.value = tickets
        }
    }

    fun requestCallback(name: String, phone: String, preferredTime: String, category: String) {
        val newReq = CallbackRequest(
            id = "CB-" + System.currentTimeMillis(),
            customerName = name,
            phone = phone,
            preferredTime = preferredTime,
            issueCategory = category
        )
        val updated = _callbackRequests.value.toMutableList()
        updated.add(0, newReq)
        _callbackRequests.value = updated
    }

    fun adminToggleAiSupport() {
        _isAiSupportEnabled.value = !_isAiSupportEnabled.value
    }

    fun adminToggleVideoCallSupport() {
        _isVideoCallSupportEnabled.value = !_isVideoCallSupportEnabled.value
    }

    fun adminUpdateTicketStatus(ticketId: String, status: TicketStatus) {
        val list = _supportTickets.value.toMutableList()
        val index = list.indexOfFirst { it.id == ticketId }
        if (index != -1) {
            list[index] = list[index].copy(status = status, updatedAt = "2026-07-24 10:12")
            _supportTickets.value = list
        }
    }

    fun adminAddFaq(category: String, qEn: String, qBn: String, aEn: String, aBn: String) {
        val newFaq = FaqItem(
            id = "faq_" + System.currentTimeMillis(),
            category = category,
            questionEn = qEn,
            questionBn = qBn,
            answerEn = aEn,
            answerBn = aBn,
            isFeatured = true
        )
        val list = _faqList.value.toMutableList()
        list.add(0, newFaq)
        _faqList.value = list
    }

    fun adminSendBroadcastMessage(msg: String) {
        _broadcastAnnouncement.value = msg
    }
}
