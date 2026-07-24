package com.example.ui.screens.seller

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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.example.data.model.SellerKycData
import com.example.data.model.SellerPaymentRecord
import com.example.data.model.SellerPlanType
import com.example.data.model.SellerStatus
import com.example.ui.components.ContactFooterComponent
import com.example.ui.components.GlassCard
import com.example.ui.theme.BkashPink
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun SellerDashboardScreen(
    sellerStatus: SellerStatus,
    sellerPlanType: SellerPlanType,
    productLimit: Int,
    productsUploaded: Int,
    kycData: SellerKycData,
    paymentHistory: List<SellerPaymentRecord>,
    alertMessage: String?,
    onUpgradePlan: (paymentMethod: String) -> Unit,
    onAddProduct: (title: String, priceBdt: Double) -> Boolean,
    onSubmitKyc: (SellerKycData) -> Unit,
    onClearAlert: () -> Unit
) {
    var isVacationMode by remember { mutableStateOf(false) }
    var showKycDialog by remember { mutableStateOf(false) }
    var showUpgradeDialog by remember { mutableStateOf(false) }

    // New Product form state
    var newProductTitle by remember { mutableStateOf("") }
    var newProductPriceBdt by remember { mutableStateOf("") }

    // Withdrawal state
    var withdrawalBdt by remember { mutableStateOf("") }
    var withdrawalMessage by remember { mutableStateOf<String?>(null) }

    val remainingListings = maxOf(0, productLimit - productsUploaded)
    val isLimitReached = productsUploaded >= productLimit && sellerPlanType == SellerPlanType.FREE

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Alert Notification Banner if any
        if (alertMessage != null) {
            item {
                GlassCard(
                    cornerRadius = 16.dp,
                    hasGoldBorder = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = "Alert", tint = LuxuryGold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = alertMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        TextButton(onClick = onClearAlert) {
                            Text("DISMISS", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Store Header Card with Verified & Status Badge
        item {
            GlassCard(
                cornerRadius = 20.dp,
                hasGoldBorder = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(RoyalBluePrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Store, contentDescription = "Store", tint = Color.White, modifier = Modifier.size(30.dp))
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(kycData.businessName, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                                Spacer(modifier = Modifier.width(6.dp))
                                if (sellerStatus == SellerStatus.APPROVED) {
                                    Icon(Icons.Default.Verified, contentDescription = "Verified", tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                                }
                            }

                            Spacer(modifier = Modifier.height(2.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                val statusColor = when (sellerStatus) {
                                    SellerStatus.APPROVED -> EmeraldSuccess
                                    SellerStatus.PENDING -> LuxuryGold
                                    SellerStatus.REJECTED -> Color.Red
                                    SellerStatus.SUSPENDED -> Color.DarkGray
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(statusColor.copy(alpha = 0.2f))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text("KYC Status: $sellerStatus", color = statusColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                if (sellerPlanType == SellerPlanType.PREMIUM) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(LuxuryGold)
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text("PREMIUM SELLER ★", color = Color.Black, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    }
                                } else {
                                    Text("Free Seller Plan", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text("Vacation Mode", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Switch(
                                checked = isVacationMode,
                                onCheckedChange = { isVacationMode = it },
                                colors = SwitchDefaults.colors(checkedThumbColor = LuxuryGold)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { showKycDialog = true },
                            modifier = Modifier.testTag("seller_kyc_verification_btn")
                        ) {
                            Icon(Icons.Default.Shield, contentDescription = "KYC", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Edit KYC & Bank Info", fontSize = 12.sp)
                        }

                        if (sellerPlanType == SellerPlanType.FREE) {
                            Button(
                                onClick = { showUpgradeDialog = true },
                                colors = ButtonDefaults.buttonColors(containerColor = LuxuryGold),
                                modifier = Modifier.testTag("seller_upgrade_plan_btn")
                            ) {
                                Text("UPGRADE PLAN (৳200)", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // Current Plan & Product Limit Status Card
        item {
            GlassCard(
                cornerRadius = 16.dp,
                hasGoldBorder = sellerPlanType == SellerPlanType.PREMIUM,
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
                        Column {
                            Text("CURRENT SELLER PLAN", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                if (sellerPlanType == SellerPlanType.PREMIUM) "Premium Seller Plan (৳200)" else "Free Seller Plan",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBluePrimary
                            )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text("LISTINGS USED", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("$productsUploaded / $productLimit Products", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (isLimitReached) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.Red.copy(alpha = 0.12f))
                                .padding(12.dp)
                        ) {
                            Column {
                                Text(
                                    "You have reached your free listing limit. Upgrade your seller plan to continue adding more products.",
                                    color = Color.Red,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Button(
                                    onClick = { showUpgradeDialog = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = BkashPink),
                                    modifier = Modifier.align(Alignment.End)
                                ) {
                                    Text("Upgrade Now for ৳200", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }
                    } else {
                        Text(
                            "Remaining Listings: $remainingListings product(s) available under your current $sellerPlanType plan.",
                            fontSize = 12.sp,
                            color = EmeraldSuccess,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        // Sales & Financial Overview Metrics
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlassCard(cornerRadius = 14.dp, modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("TOTAL REVENUE", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Text("৳4,85,000", style = MaterialTheme.typography.titleMedium, color = RoyalBluePrimary, fontWeight = FontWeight.Bold)
                    }
                }

                GlassCard(cornerRadius = 14.dp, modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("PENDING ORDERS", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Text("3 Pending", style = MaterialTheme.typography.titleMedium, color = LuxuryGold, fontWeight = FontWeight.Bold)
                    }
                }

                GlassCard(cornerRadius = 14.dp, modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("WALLET BALANCE", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Text("৳1,42,800", style = MaterialTheme.typography.titleMedium, color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Upload Product Form Section
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Add, contentDescription = "Add", tint = RoyalBluePrimary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("CREATE NEW PRODUCT LISTING", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = newProductTitle,
                        onValueChange = { newProductTitle = it },
                        label = { Text("Product Title / Model") },
                        enabled = !isLimitReached,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("seller_product_title_input")
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = newProductPriceBdt,
                        onValueChange = { newProductPriceBdt = it },
                        label = { Text("Price in BDT (৳)") },
                        enabled = !isLimitReached,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("seller_product_price_input")
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            val price = newProductPriceBdt.toDoubleOrNull() ?: 0.0
                            if (newProductTitle.isNotBlank() && price > 0) {
                                val success = onAddProduct(newProductTitle, price)
                                if (success) {
                                    newProductTitle = ""
                                    newProductPriceBdt = ""
                                }
                            }
                        },
                        enabled = !isLimitReached,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("seller_submit_product_btn")
                    ) {
                        Text(
                            if (isLimitReached) "ADD PRODUCT DISABLED (LIMIT REACHED)" else "PUBLISH TO MARKETPLACE",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Seller Withdrawal & Payout Section
        item {
            GlassCard(
                cornerRadius = 16.dp,
                hasGoldBorder = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MonetizationOn, contentDescription = "Payout", tint = LuxuryGold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("WITHDRAW EARNINGS (bKash / Nagad / Bank)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Cleared Available Balance: ৳1,42,800", color = EmeraldSuccess, fontWeight = FontWeight.Bold)

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = withdrawalBdt,
                        onValueChange = { withdrawalBdt = it },
                        label = { Text("Enter Amount in BDT (৳)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            withdrawalMessage = "Payout request for ৳${withdrawalBdt.ifBlank { "50,000" }} submitted to bKash / Bank pipeline."
                            withdrawalBdt = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BkashPink),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("REQUEST INSTANT PAYOUT", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    if (withdrawalMessage != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(withdrawalMessage!!, color = EmeraldSuccess, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Payment History & Invoices
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Text("SELLER PAYMENT & PLAN INVOICE HISTORY", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))

                if (paymentHistory.isEmpty()) {
                    GlassCard(cornerRadius = 12.dp, modifier = Modifier.fillMaxWidth()) {
                        Text("No payment transactions recorded yet.", modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    paymentHistory.forEach { record ->
                        GlassCard(
                            cornerRadius = 12.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(record.planName, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text("Invoice: ${record.invoiceNumber} • Date: ${record.date}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("Paid via ${record.paymentMethod}", fontSize = 11.sp, color = RoyalBluePrimary)
                                }
                                Text("৳${record.amountBdt.toInt()}", fontWeight = FontWeight.Bold, color = EmeraldSuccess, fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
        }

        // Contact Information Footer
        item {
            ContactFooterComponent()
        }
    }

    // Modal Dialog 1: Seller Verification (KYC) Form
    if (showKycDialog) {
        var fullName by remember { mutableStateOf(kycData.fullName) }
        var businessName by remember { mutableStateOf(kycData.businessName) }
        var email by remember { mutableStateOf(kycData.email) }
        var mobileNumber by remember { mutableStateOf(kycData.mobileNumber) }
        var nationalId by remember { mutableStateOf(kycData.nationalId) }
        var bankAccountName by remember { mutableStateOf(kycData.bankAccountName) }
        var bankAccountNumber by remember { mutableStateOf(kycData.bankAccountNumber) }
        var bankName by remember { mutableStateOf(kycData.bankName) }
        var branchName by remember { mutableStateOf(kycData.branchName) }
        var routingNumber by remember { mutableStateOf(kycData.routingNumber) }
        var mobileBankingNumber by remember { mutableStateOf(kycData.mobileBankingNumber) }
        var storeAddress by remember { mutableStateOf(kycData.storeAddress) }

        AlertDialog(
            onDismissRequest = { showKycDialog = false },
            title = { Text("Seller Verification & KYC Form", fontWeight = FontWeight.Bold, color = RoyalBluePrimary) },
            text = {
                LazyColumn(modifier = Modifier.height(380.dp)) {
                    item {
                        Text("Fill in your seller details to submit for Admin review.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(value = fullName, onValueChange = { fullName = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = businessName, onValueChange = { businessName = it }, label = { Text("Business Name (Optional)") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email Address") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = mobileNumber, onValueChange = { mobileNumber = it }, label = { Text("Mobile Number") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = nationalId, onValueChange = { nationalId = it }, label = { Text("National ID (NID)") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = bankAccountName, onValueChange = { bankAccountName = it }, label = { Text("Bank Account Name") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = bankAccountNumber, onValueChange = { bankAccountNumber = it }, label = { Text("Bank Account Number") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = bankName, onValueChange = { bankName = it }, label = { Text("Bank Name") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = branchName, onValueChange = { branchName = it }, label = { Text("Branch Name") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = routingNumber, onValueChange = { routingNumber = it }, label = { Text("Routing Number") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = mobileBankingNumber, onValueChange = { mobileBankingNumber = it }, label = { Text("Mobile Banking Number (bKash/Nagad)") }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(value = storeAddress, onValueChange = { storeAddress = it }, label = { Text("Store Address") }, modifier = Modifier.fillMaxWidth())
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val updated = SellerKycData(
                            fullName = fullName,
                            businessName = businessName,
                            email = email,
                            mobileNumber = mobileNumber,
                            nationalId = nationalId,
                            bankAccountName = bankAccountName,
                            bankAccountNumber = bankAccountNumber,
                            bankName = bankName,
                            branchName = branchName,
                            routingNumber = routingNumber,
                            mobileBankingNumber = mobileBankingNumber,
                            storeAddress = storeAddress
                        )
                        onSubmitKyc(updated)
                        showKycDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary)
                ) {
                    Text("SUBMIT FOR ADMIN APPROVAL")
                }
            },
            dismissButton = {
                TextButton(onClick = { showKycDialog = false }) { Text("Cancel") }
            }
        )
    }

    // Modal Dialog 2: Premium Plan Upgrade Payment Modal (৳200)
    if (showUpgradeDialog) {
        var selectedPaymentMethod by remember { mutableStateOf("bKash Mobile Banking") }

        AlertDialog(
            onDismissRequest = { showUpgradeDialog = false },
            title = {
                Column {
                    Text("Upgrade to Premium Seller Plan", fontWeight = FontWeight.Bold, color = LuxuryGold, fontSize = 18.sp)
                    Text("One-Time Subscription Fee: ৳200", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = EmeraldSuccess)
                }
            },
            text = {
                Column {
                    Text("Includes Premium Benefits:", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Text("• Upload up to 100 Products (vs 5 Free limit)", fontSize = 12.sp)
                    Text("• Priority Search Ranking & Premium Badge", fontSize = 12.sp)
                    Text("• Featured Store Eligibility & Sales Analytics", fontSize = 12.sp)
                    Text("• Promotional Campaign Access & Priority Support", fontSize = 12.sp)

                    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                    Text("Select Payment Method (৳200):", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    val methods = listOf("bKash Mobile Banking", "Nagad Digital Pay", "DBBL Rocket", "Visa / MasterCard", "American Express")
                    methods.forEach { method ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedPaymentMethod = method }
                                .padding(vertical = 2.dp)
                        ) {
                            RadioButton(
                                selected = selectedPaymentMethod == method,
                                onClick = { selectedPaymentMethod = method },
                                colors = RadioButtonDefaults.colors(selectedColor = BkashPink)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(method, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpgradePlan(selectedPaymentMethod)
                        showUpgradeDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BkashPink)
                ) {
                    Text("PAY ৳200 & UPGRADE INSTANTLY", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showUpgradeDialog = false }) { Text("Cancel") }
            }
        )
    }
}
