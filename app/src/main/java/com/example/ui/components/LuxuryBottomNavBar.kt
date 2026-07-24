package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary
import com.example.ui.viewmodel.Screen

@Composable
fun LuxuryBottomNavBar(
    currentScreen: Screen,
    cartCount: Int,
    onNavigate: (Screen) -> Unit
) {
    Box(
        modifier = Modifier
            .shadow(16.dp)
            .background(MaterialTheme.colorScheme.surface)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            NavigationBarItem(
                selected = currentScreen == Screen.HOME,
                onClick = { onNavigate(Screen.HOME) },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                label = { Text("Explore", fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoyalBluePrimary,
                    selectedTextColor = RoyalBluePrimary,
                    indicatorColor = RoyalBluePrimary.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_home")
            )

            NavigationBarItem(
                selected = currentScreen == Screen.CATEGORIES || currentScreen == Screen.PRODUCT_LISTING,
                onClick = { onNavigate(Screen.CATEGORIES) },
                icon = { Icon(Icons.Default.Category, contentDescription = "Categories") },
                label = { Text("Categories", fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoyalBluePrimary,
                    selectedTextColor = RoyalBluePrimary,
                    indicatorColor = RoyalBluePrimary.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_categories")
            )

            NavigationBarItem(
                selected = currentScreen == Screen.CART,
                onClick = { onNavigate(Screen.CART) },
                icon = {
                    BadgedBox(
                        badge = {
                            if (cartCount > 0) {
                                Badge(containerColor = LuxuryGold) {
                                    Text(text = cartCount.toString(), color = Color.Black)
                                }
                            }
                        }
                    ) {
                        Icon(Icons.Default.ShoppingBag, contentDescription = "Cart")
                    }
                },
                label = { Text("Bag", fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoyalBluePrimary,
                    selectedTextColor = RoyalBluePrimary,
                    indicatorColor = RoyalBluePrimary.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_cart")
            )

            NavigationBarItem(
                selected = currentScreen == Screen.BUYER_DASHBOARD,
                onClick = { onNavigate(Screen.BUYER_DASHBOARD) },
                icon = { Icon(Icons.Default.Person, contentDescription = "Account") },
                label = { Text("Account", fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoyalBluePrimary,
                    selectedTextColor = RoyalBluePrimary,
                    indicatorColor = RoyalBluePrimary.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_account")
            )

            NavigationBarItem(
                selected = currentScreen == Screen.SELLER_DASHBOARD,
                onClick = { onNavigate(Screen.SELLER_DASHBOARD) },
                icon = { Icon(Icons.Default.Store, contentDescription = "Seller Hub") },
                label = { Text("Seller Hub", fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoyalBluePrimary,
                    selectedTextColor = RoyalBluePrimary,
                    indicatorColor = RoyalBluePrimary.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_seller")
            )

            NavigationBarItem(
                selected = currentScreen == Screen.ADMIN_DASHBOARD,
                onClick = { onNavigate(Screen.ADMIN_DASHBOARD) },
                icon = { Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin") },
                label = { Text("Admin", fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoyalBluePrimary,
                    selectedTextColor = RoyalBluePrimary,
                    indicatorColor = RoyalBluePrimary.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_admin")
            )
        }
    }
}
