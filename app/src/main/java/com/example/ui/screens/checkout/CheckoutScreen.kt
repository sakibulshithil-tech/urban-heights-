package com.example.ui.screens.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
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
import com.example.data.local.entities.CartItemEntity
import com.example.data.model.Coupon
import com.example.data.model.PaymentCategory
import com.example.data.model.PaymentOption
import com.example.data.model.ShippingOption
import com.example.ui.components.GlassCard
import com.example.ui.theme.BkashPink
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.NagadOrange
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun CheckoutScreen(
    currency: String,
    cartItems: List<CartItemEntity>,
    appliedCoupon: Coupon?,
    shippingAddress: String,
    shippingOptions: List<ShippingOption>,
    selectedShipping: ShippingOption,
    paymentOptions: List<PaymentOption>,
    selectedPayment: PaymentOption,
    onAddressChange: (String) -> Unit,
    onSelectShipping: (ShippingOption) -> Unit,
    onSelectPayment: (PaymentOption) -> Unit,
    onPlaceOrder: () -> Unit
) {
    var isEditingAddress by remember { mutableStateOf(false) }

    val subtotalBdt = cartItems.sumOf { it.priceBdt * it.quantity }
    val couponDiscountBdt = appliedCoupon?.let {
        (subtotalBdt * (it.discountPercent / 100.0)).coerceAtMost(it.maxDiscountBdt)
    } ?: 0.0
    val shippingCostBdt = selectedShipping.costBdt
    val grandTotalBdt = (subtotalBdt - couponDiscountBdt + shippingCostBdt).coerceAtLeast(0.0)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        item {
            Text(
                text = "LUXURY CHECKOUT",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }

        // 1. Delivery Address Section
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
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
                            Text("DELIVERY ADDRESS", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }

                        IconButton(onClick = { isEditingAddress = !isEditingAddress }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit Address", tint = LuxuryGold)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (isEditingAddress) {
                        OutlinedTextField(
                            value = shippingAddress,
                            onValueChange = onAddressChange,
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        Text(text = shippingAddress, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }

        // 2. Delivery Courier Selection
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Text(text = "SELECT COURIER SERVICE", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))

                shippingOptions.forEach { option ->
                    val isSelected = option.id == selectedShipping.id
                    GlassCard(
                        cornerRadius = 12.dp,
                        hasGoldBorder = isSelected,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onSelectShipping(option) }
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { onSelectShipping(option) },
                                colors = RadioButtonDefaults.colors(selectedColor = RoyalBluePrimary)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = option.carrierName, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = option.estimatedDeliveryText, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
                            }

                            Text(
                                text = "৳${option.costBdt.toInt()}",
                                fontWeight = FontWeight.Bold,
                                color = RoyalBluePrimary
                            )
                        }
                    }
                }
            }
        }

        // 3. Payment Gateway Selection (bKash, Nagad, Visa, Stripe, COD)
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lock, contentDescription = "Secure", tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "SELECT PAYMENT GATEWAY", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                paymentOptions.forEach { option ->
                    val isSelected = option.id == selectedPayment.id
                    val badgeBg = when (option.id) {
                        "bkash" -> BkashPink
                        "nagad" -> NagadOrange
                        else -> RoyalBluePrimary
                    }

                    GlassCard(
                        cornerRadius = 12.dp,
                        hasGoldBorder = isSelected,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onSelectPayment(option) }
                            .testTag("payment_option_${option.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { onSelectPayment(option) },
                                colors = RadioButtonDefaults.colors(selectedColor = RoyalBluePrimary)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(badgeBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Payment, contentDescription = "Pay", tint = Color.White, modifier = Modifier.size(16.dp))
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = option.name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = option.subtitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
                            }

                            if (option.category == PaymentCategory.BANGLADESH_MOBILE) {
                                Text("INSTANT BD", color = EmeraldSuccess, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
        }

        // 4. Final Grand Total Breakdown & Place Order Button
        item {
            GlassCard(
                cornerRadius = 16.dp,
                hasGoldBorder = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "PAYMENT BREAKDOWN", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Subtotal")
                        Text("৳${subtotalBdt.toInt()}")
                    }

                    if (couponDiscountBdt > 0) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Discount", color = EmeraldSuccess)
                            Text("-৳${couponDiscountBdt.toInt()}", color = EmeraldSuccess)
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Courier Delivery Fee")
                        Text("৳${shippingCostBdt.toInt()}")
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("TOTAL PAYABLE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("৳${grandTotalBdt.toInt()}", style = MaterialTheme.typography.titleLarge, color = RoyalBluePrimary, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onPlaceOrder,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("confirm_place_order_btn")
                    ) {
                        Icon(Icons.Default.Lock, contentDescription = "Lock", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("CONFIRM & PLACE ORDER", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
