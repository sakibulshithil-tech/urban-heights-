package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.AiAssistantDialog
import com.example.ui.components.LuxuryBottomNavBar
import com.example.ui.components.LuxuryHeader
import com.example.ui.screens.admin.AdminDashboardScreen
import com.example.ui.screens.buyer.BuyerDashboardScreen
import com.example.ui.screens.cart.CartScreen
import com.example.ui.screens.categories.CategoryScreen
import com.example.ui.screens.checkout.CheckoutScreen
import com.example.ui.screens.checkout.OrderConfirmationScreen
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.product.ProductDetailScreen
import com.example.ui.screens.product.ProductListingScreen
import com.example.ui.screens.seller.SellerDashboardScreen
import com.example.ui.screens.store.SellerStoreScreen
import com.example.ui.theme.UrbanHeightsTheme
import com.example.ui.viewmodel.MarketplaceViewModel
import com.example.ui.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UrbanHeightsTheme {
                UrbanHeightsApp()
            }
        }
    }
}

@Composable
fun UrbanHeightsApp(viewModel: MarketplaceViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCurrency by viewModel.selectedCurrency.collectAsStateWithLifecycle()
    val selectedLanguage by viewModel.selectedLanguage.collectAsStateWithLifecycle()

    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val wishlistItems by viewModel.wishlistItems.collectAsStateWithLifecycle()
    val ordersHistory by viewModel.ordersHistory.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()

    val selectedProduct by viewModel.selectedProduct.collectAsStateWithLifecycle()
    val selectedSeller by viewModel.selectedSeller.collectAsStateWithLifecycle()
    val lastPlacedOrder by viewModel.lastPlacedOrder.collectAsStateWithLifecycle()

    val filteredProducts by viewModel.filteredProducts.collectAsStateWithLifecycle()
    val maxPriceFilterBdt by viewModel.maxPriceFilterBdt.collectAsStateWithLifecycle()

    val couponInput by viewModel.couponInput.collectAsStateWithLifecycle()
    val appliedCoupon by viewModel.appliedCoupon.collectAsStateWithLifecycle()
    val selectedPayment by viewModel.selectedPayment.collectAsStateWithLifecycle()
    val selectedShipping by viewModel.selectedShipping.collectAsStateWithLifecycle()
    val shippingAddress by viewModel.shippingAddress.collectAsStateWithLifecycle()

    val aiMessages by viewModel.aiMessages.collectAsStateWithLifecycle()
    val isAiLoading by viewModel.isAiLoading.collectAsStateWithLifecycle()

    val sellerStatus by viewModel.sellerStatus.collectAsStateWithLifecycle()
    val sellerPlanType by viewModel.sellerPlanType.collectAsStateWithLifecycle()
    val sellerProductLimit by viewModel.sellerProductLimit.collectAsStateWithLifecycle()
    val sellerProductsCount by viewModel.sellerProductsCount.collectAsStateWithLifecycle()
    val sellerKycData by viewModel.sellerKycData.collectAsStateWithLifecycle()
    val premiumPlanPriceBdt by viewModel.premiumPlanPriceBdt.collectAsStateWithLifecycle()
    val sellerPaymentHistory by viewModel.sellerPaymentHistory.collectAsStateWithLifecycle()
    val subscriptionPlans by viewModel.subscriptionPlans.collectAsStateWithLifecycle()
    val sellerAlertMessage by viewModel.sellerAlertMessage.collectAsStateWithLifecycle()

    var isAiDialogOpen by remember { mutableStateOf(false) }

    val wishlistIds = remember(wishlistItems) {
        wishlistItems.map { it.productId }.toSet()
    }

    Scaffold(
        topBar = {
            LuxuryHeader(
                searchQuery = searchQuery,
                onSearchQueryChange = { viewModel.setSearchQuery(it) },
                selectedCurrency = selectedCurrency,
                onCurrencyChange = { viewModel.setCurrency(it) },
                selectedLanguage = selectedLanguage,
                onLanguageChange = { viewModel.setLanguage(it) },
                cartItemCount = cartItems.sumOf { it.quantity },
                wishlistItemCount = wishlistItems.size,
                onCartClick = { viewModel.navigateTo(Screen.CART) },
                onWishlistClick = { viewModel.navigateTo(Screen.BUYER_DASHBOARD) },
                onAiAssistantClick = { isAiDialogOpen = true },
                onLogoClick = { viewModel.navigateTo(Screen.HOME) }
            )
        },
        bottomBar = {
            LuxuryBottomNavBar(
                currentScreen = currentScreen,
                cartCount = cartItems.sumOf { it.quantity },
                onNavigate = { viewModel.navigateTo(it) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                Screen.HOME -> {
                    HomeScreen(
                        currency = selectedCurrency,
                        categories = viewModel.repository.categories,
                        sellerStores = viewModel.repository.sellerStores,
                        flashSaleProducts = viewModel.repository.productsList.filter { it.isFlashSale },
                        recommendedProducts = filteredProducts,
                        reviews = viewModel.repository.sampleReviews,
                        wishlistIds = wishlistIds,
                        onCategoryClick = { viewModel.selectCategory(it) },
                        onProductClick = { viewModel.openProductDetail(it) },
                        onSellerClick = { viewModel.openSellerStore(it) },
                        onWishlistToggle = { viewModel.toggleWishlist(it) },
                        onAddToCart = { viewModel.addToCart(it) },
                        onViewAllProducts = { viewModel.navigateTo(Screen.PRODUCT_LISTING) }
                    )
                }

                Screen.CATEGORIES -> {
                    CategoryScreen(
                        categories = viewModel.repository.categories,
                        onSelectCategory = { viewModel.selectCategory(it) }
                    )
                }

                Screen.PRODUCT_LISTING -> {
                    ProductListingScreen(
                        currency = selectedCurrency,
                        products = filteredProducts,
                        searchQuery = searchQuery,
                        maxPriceFilterBdt = maxPriceFilterBdt,
                        wishlistIds = wishlistIds,
                        onMaxPriceChange = { viewModel.setMaxPriceFilterBdt(it) },
                        onProductClick = { viewModel.openProductDetail(it) },
                        onWishlistToggle = { viewModel.toggleWishlist(it) },
                        onAddToCart = { viewModel.addToCart(it) },
                        onClearFilters = { viewModel.setSearchQuery("") }
                    )
                }

                Screen.PRODUCT_DETAIL -> {
                    selectedProduct?.let { prod ->
                        ProductDetailScreen(
                            product = prod,
                            currency = selectedCurrency,
                            isWishlisted = wishlistIds.contains(prod.id),
                            onBackClick = { viewModel.navigateTo(Screen.HOME) },
                            onWishlistToggle = { viewModel.toggleWishlist(prod) },
                            onAddToCart = { col, sz, qty ->
                                viewModel.addToCart(prod, col, sz, qty)
                            },
                            onBuyNow = { col, sz, qty ->
                                viewModel.addToCart(prod, col, sz, qty)
                                viewModel.navigateTo(Screen.CART)
                            },
                            onVisitSeller = {
                                val seller = viewModel.repository.sellerStores.find { s -> s.id == prod.sellerId }
                                    ?: viewModel.repository.sellerStores.first()
                                viewModel.openSellerStore(seller)
                            }
                        )
                    }
                }

                Screen.CART -> {
                    CartScreen(
                        currency = selectedCurrency,
                        cartItems = cartItems,
                        couponInput = couponInput,
                        appliedCoupon = appliedCoupon,
                        onCouponInputChange = { viewModel.setCouponInput(it) },
                        onApplyCoupon = { viewModel.applyCoupon() },
                        onRemoveCoupon = { viewModel.removeCoupon() },
                        onDeleteCartItem = { viewModel.deleteCartItem(it) },
                        onProceedToCheckout = { viewModel.navigateTo(Screen.CHECKOUT) },
                        onExploreProducts = { viewModel.navigateTo(Screen.PRODUCT_LISTING) }
                    )
                }

                Screen.CHECKOUT -> {
                    CheckoutScreen(
                        currency = selectedCurrency,
                        cartItems = cartItems,
                        appliedCoupon = appliedCoupon,
                        shippingAddress = shippingAddress,
                        shippingOptions = viewModel.repository.shippingCarriers,
                        selectedShipping = selectedShipping,
                        paymentOptions = viewModel.repository.paymentOptions,
                        selectedPayment = selectedPayment,
                        onAddressChange = { viewModel.updateAddress(it) },
                        onSelectShipping = { viewModel.selectShipping(it) },
                        onSelectPayment = { viewModel.selectPayment(it) },
                        onPlaceOrder = { viewModel.placeOrder() }
                    )
                }

                Screen.ORDER_CONFIRMATION -> {
                    OrderConfirmationScreen(
                        order = lastPlacedOrder,
                        onTrackOrderClick = { viewModel.navigateTo(Screen.BUYER_DASHBOARD) },
                        onContinueShoppingClick = { viewModel.navigateTo(Screen.HOME) }
                    )
                }

                Screen.BUYER_DASHBOARD -> {
                    BuyerDashboardScreen(
                        profile = userProfile,
                        orders = ordersHistory,
                        onExploreProducts = { viewModel.navigateTo(Screen.PRODUCT_LISTING) },
                        onOpenAiStylist = { isAiDialogOpen = true }
                    )
                }

                Screen.SELLER_DASHBOARD -> {
                    SellerDashboardScreen(
                        sellerStatus = sellerStatus,
                        sellerPlanType = sellerPlanType,
                        productLimit = sellerProductLimit,
                        productsUploaded = sellerProductsCount,
                        kycData = sellerKycData,
                        paymentHistory = sellerPaymentHistory,
                        alertMessage = sellerAlertMessage,
                        onUpgradePlan = { viewModel.upgradeSellerPlan(it) },
                        onAddProduct = { title, price -> viewModel.addNewSellerProduct(title, price) },
                        onSubmitKyc = { viewModel.submitSellerRegistration(it) },
                        onClearAlert = { viewModel.clearSellerAlertMessage() }
                    )
                }

                Screen.ADMIN_DASHBOARD -> {
                    AdminDashboardScreen(
                        sellerStatus = sellerStatus,
                        sellerPlanType = sellerPlanType,
                        sellerProductLimit = sellerProductLimit,
                        sellerKycData = sellerKycData,
                        premiumPriceBdt = premiumPlanPriceBdt,
                        paymentHistory = sellerPaymentHistory,
                        subscriptionPlans = subscriptionPlans,
                        onApproveSeller = { viewModel.adminApproveSeller() },
                        onRejectSeller = { viewModel.adminRejectSeller() },
                        onSuspendSeller = { viewModel.adminSuspendSeller() },
                        onRestoreSeller = { viewModel.adminRestoreSeller() },
                        onChangePlan = { planType, limit -> viewModel.adminChangeSellerPlan(planType, limit) },
                        onUpdatePremiumPrice = { viewModel.adminUpdatePremiumPrice(it) },
                        onCreatePlan = { name, price, limit, features -> viewModel.adminCreateSubscriptionPlan(name, price, limit, features) }
                    )
                }

                Screen.SELLER_STORE_DETAIL -> {
                    SellerStoreScreen(
                        seller = selectedSeller,
                        currency = selectedCurrency,
                        storeProducts = filteredProducts.filter { it.sellerId == selectedSeller?.id || it.isUrbanHeightsDirect },
                        wishlistIds = wishlistIds,
                        onBackClick = { viewModel.navigateTo(Screen.HOME) },
                        onProductClick = { viewModel.openProductDetail(it) },
                        onWishlistToggle = { viewModel.toggleWishlist(it) },
                        onAddToCart = { viewModel.addToCart(it) }
                    )
                }

                Screen.AI_STYLIST -> {
                    isAiDialogOpen = true
                    HomeScreen(
                        currency = selectedCurrency,
                        categories = viewModel.repository.categories,
                        sellerStores = viewModel.repository.sellerStores,
                        flashSaleProducts = viewModel.repository.productsList.filter { it.isFlashSale },
                        recommendedProducts = filteredProducts,
                        reviews = viewModel.repository.sampleReviews,
                        wishlistIds = wishlistIds,
                        onCategoryClick = { viewModel.selectCategory(it) },
                        onProductClick = { viewModel.openProductDetail(it) },
                        onSellerClick = { viewModel.openSellerStore(it) },
                        onWishlistToggle = { viewModel.toggleWishlist(it) },
                        onAddToCart = { viewModel.addToCart(it) },
                        onViewAllProducts = { viewModel.navigateTo(Screen.PRODUCT_LISTING) }
                    )
                }
            }
        }
    }

    if (isAiDialogOpen) {
        AiAssistantDialog(
            messages = aiMessages,
            isLoading = isAiLoading,
            onSendMessage = { viewModel.sendAiMessage(it) },
            onDismiss = { isAiDialogOpen = false }
        )
    }
}
