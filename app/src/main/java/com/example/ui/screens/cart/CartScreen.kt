package com.example.ui.screens.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Discount
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.entities.CartItemEntity
import com.example.data.model.Coupon
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun CartScreen(
    currency: String,
    cartItems: List<CartItemEntity>,
    couponInput: String,
    appliedCoupon: Coupon?,
    onCouponInputChange: (String) -> Unit,
    onApplyCoupon: () -> Unit,
    onRemoveCoupon: () -> Unit,
    onDeleteCartItem: (String) -> Unit,
    onProceedToCheckout: () -> Unit,
    onExploreProducts: () -> Unit
) {
    val subtotalBdt = cartItems.sumOf { it.priceBdt * it.quantity }
    val couponDiscountBdt = appliedCoupon?.let {
        (subtotalBdt * (it.discountPercent / 100.0)).coerceAtMost(it.maxDiscountBdt)
    } ?: 0.0
    val totalBdt = (subtotalBdt - couponDiscountBdt).coerceAtLeast(0.0)

    if (cartItems.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.ShoppingBag,
                    contentDescription = "Empty Bag",
                    tint = RoyalBluePrimary,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "YOUR LUXURY BAG IS EMPTY",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Explore our haute couture, horology watches, and artisan silk collections.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = onExploreProducts,
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary)
                ) {
                    Text("EXPLORE CATALOG", color = Color.White)
                }
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                Text(
                    text = "SHOPPING BAG (${cartItems.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
            }

            // Cart Items List
            items(cartItems) { item ->
                GlassCard(
                    cornerRadius = 16.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_banner),
                            contentDescription = item.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = item.brand, style = MaterialTheme.typography.labelMedium, color = LuxuryGold, fontWeight = FontWeight.Bold)
                            Text(text = item.title, style = MaterialTheme.typography.titleMedium, fontSize = 13.sp, maxLines = 1)
                            Text(text = "Color: ${item.selectedColor} • Size: ${item.selectedSize}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = if (currency == "BDT") "৳${(item.priceBdt * item.quantity).toInt()}" else "$${(item.priceUsd * item.quantity).toInt()}",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBluePrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        IconButton(
                            onClick = { onDeleteCartItem(item.productId) },
                            modifier = Modifier.testTag("delete_item_${item.productId}")
                        ) {
                            Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }

            // Coupon Code Voucher Bar
            item {
                Column(modifier = Modifier.padding(vertical = 16.dp)) {
                    Text(text = "APPLY PROMO / VOUCHER CODE", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = couponInput,
                            onValueChange = onCouponInputChange,
                            placeholder = { Text("e.g. LUXURY20, EIDGIFT1000") },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("coupon_input")
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = onApplyCoupon,
                            colors = ButtonDefaults.buttonColors(containerColor = LuxuryGold),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.testTag("apply_coupon_btn")
                        ) {
                            Text("APPLY", color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (appliedCoupon != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(EmeraldSuccess.copy(alpha = 0.15f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Icon(Icons.Default.Discount, contentDescription = "Discount", tint = EmeraldSuccess, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Coupon '${appliedCoupon.code}' Applied (${appliedCoupon.discountPercent}% Off)", color = EmeraldSuccess, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Remove", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.clickable { onRemoveCoupon() })
                        }
                    }
                }
            }

            // Summary Breakdown Card
            item {
                GlassCard(
                    cornerRadius = 16.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "ORDER SUMMARY", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Bag Subtotal", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(if (currency == "BDT") "৳${subtotalBdt.toInt()}" else "$${(subtotalBdt / 115).toInt()}", fontWeight = FontWeight.Bold)
                        }

                        if (couponDiscountBdt > 0) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Voucher Discount", color = EmeraldSuccess)
                                Text("-৳${couponDiscountBdt.toInt()}", color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Delivery Courier Fee", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Calculated at Checkout", fontSize = 12.sp, color = RoyalBluePrimary)
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("TOTAL AMOUNT", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                text = if (currency == "BDT") "৳${totalBdt.toInt()}" else "$${(totalBdt / 115).toInt()}",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBluePrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = onProceedToCheckout,
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("checkout_btn")
                        ) {
                            Text("PROCEED TO CHECKOUT", color = Color.White, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(Icons.Default.ArrowForward, contentDescription = "Next")
                        }
                    }
                }
            }
        }
    }
}
