package com.example.ui.screens.buyer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Loyalty
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.UserProfileEntity
import com.example.ui.components.ContactFooterComponent
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun BuyerDashboardScreen(
    profile: UserProfileEntity?,
    orders: List<OrderEntity>,
    onExploreProducts: () -> Unit,
    onOpenAiStylist: () -> Unit
) {
    var savedAddresses by remember {
        mutableStateOf(
            listOf(
                "House 42, Road 11, Block D, Banani, Dhaka - 1213",
                "Apartment 8B, Plot 14, Gulshan-2, Dhaka - 1212",
                "Level 3, Zindabazar, Sylhet - 3100"
            )
        )
    }
    var showAddAddressDialog by remember { mutableStateOf(false) }
    var newAddressInput by remember { mutableStateOf("") }

    val notifications = listOf(
        "Order #${orders.firstOrNull()?.orderId ?: "UH-982103"} dispatched via Steadfast Express Courier!",
        "Exclusive 20% Eid Coupon LUXURY20 added to your wallet.",
        "Your review for 'Royal Sapphire Silk Sherwani' received 12 helpful votes."
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // User Profile Header
        item {
            GlassCard(
                cornerRadius = 20.dp,
                hasGoldBorder = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(RoyalBluePrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = "User", tint = Color.White, modifier = Modifier.size(32.dp))
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = profile?.fullName ?: "Tahmidur Rahman",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = profile?.email ?: "tahmid.luxury@urbanheights.com",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "VIP Black Diamond Buyer",
                            style = MaterialTheme.typography.labelMedium,
                            color = LuxuryGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        // Wallet & Loyalty Points Stats Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GlassCard(
                    cornerRadius = 16.dp,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Wallet", tint = RoyalBluePrimary)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("UH WALLET", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "৳${(profile?.walletBalanceBdt ?: 12500.0).toInt()}",
                            style = MaterialTheme.typography.titleMedium,
                            color = RoyalBluePrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                GlassCard(
                    cornerRadius = 16.dp,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Loyalty, contentDescription = "Loyalty", tint = LuxuryGold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("LOYALTY PTS", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${profile?.loyaltyPoints ?: 1480} PTS",
                            style = MaterialTheme.typography.titleMedium,
                            color = LuxuryGold,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Live Order Tracking Section
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Text(
                    text = "MY ORDERS & COURIER TRACKING",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (orders.isEmpty()) {
                    GlassCard(
                        cornerRadius = 14.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(20.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("No recent order history.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(onClick = onExploreProducts, colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary)) {
                                Text("START SHOPPING", color = Color.White)
                            }
                        }
                    }
                } else {
                    orders.forEach { order ->
                        GlassCard(
                            cornerRadius = 16.dp,
                            hasGoldBorder = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .testTag("buyer_order_card_${order.orderId}")
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Order #${order.orderId}", fontWeight = FontWeight.Bold, color = RoyalBluePrimary)
                                    Text(order.paymentStatus, color = EmeraldSuccess, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                Text(order.itemsSummary, style = MaterialTheme.typography.bodyMedium, fontSize = 13.sp)

                                HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocalShipping, contentDescription = "Courier", tint = RoyalBluePrimary, modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${order.trackingCarrier} Courier Express", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Tracking ID: ${order.trackingNumber}", color = LuxuryGold, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                    }
                                    Text("৳${order.totalBdt.toInt()}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Saved Delivery Addresses Section
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, contentDescription = "Address", tint = RoyalBluePrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("SAVED DELIVERY ADDRESSES", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }

                        TextButton(onClick = { showAddAddressDialog = true }) {
                            Icon(Icons.Default.Add, contentDescription = "Add", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Address", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    savedAddresses.forEachIndexed { idx, addr ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Icon(Icons.Default.Home, contentDescription = "Home", tint = LuxuryGold, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${if (idx == 0) "[PRIMARY] " else ""}$addr",
                                fontSize = 12.sp,
                                fontWeight = if (idx == 0) FontWeight.Bold else FontWeight.Normal,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Notifications & AI Stylist Chat CTA
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = LuxuryGold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("BUYER NOTIFICATIONS & REWARDS", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    notifications.forEach { notif ->
                        Text("• $notif", fontSize = 12.sp, modifier = Modifier.padding(vertical = 2.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = onOpenAiStylist,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().testTag("buyer_open_ai_stylist_btn")
                    ) {
                        Icon(Icons.Default.Chat, contentDescription = "AI Stylist", tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("CHAT WITH AI LUXURY FASHION STYLIST", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Contact Footer
        item {
            ContactFooterComponent()
        }
    }

    // Modal Dialog: Add New Saved Address
    if (showAddAddressDialog) {
        AlertDialog(
            onDismissRequest = { showAddAddressDialog = false },
            title = { Text("Add Saved Delivery Address", fontWeight = FontWeight.Bold, color = RoyalBluePrimary) },
            text = {
                OutlinedTextField(
                    value = newAddressInput,
                    onValueChange = { newAddressInput = it },
                    label = { Text("Full Address (House, Road, Area, City, Postcode)") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newAddressInput.isNotBlank()) {
                            savedAddresses = savedAddresses + newAddressInput.trim()
                            newAddressInput = ""
                        }
                        showAddAddressDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary)
                ) {
                    Text("SAVE ADDRESS")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddAddressDialog = false }) { Text("Cancel") }
            }
        )
    }
}
