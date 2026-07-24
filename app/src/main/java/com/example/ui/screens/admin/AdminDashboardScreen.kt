package com.example.ui.screens.admin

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
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Store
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
import com.example.data.model.SellerKycData
import com.example.data.model.SellerPaymentRecord
import com.example.data.model.SellerPlanType
import com.example.data.model.SellerStatus
import com.example.data.model.SubscriptionPlan
import com.example.ui.components.ContactFooterComponent
import com.example.ui.components.GlassCard
import com.example.ui.theme.BkashPink
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun AdminDashboardScreen(
    sellerStatus: SellerStatus,
    sellerPlanType: SellerPlanType,
    sellerProductLimit: Int,
    sellerKycData: SellerKycData,
    premiumPriceBdt: Double,
    paymentHistory: List<SellerPaymentRecord>,
    subscriptionPlans: List<SubscriptionPlan>,
    onApproveSeller: () -> Unit,
    onRejectSeller: () -> Unit,
    onSuspendSeller: () -> Unit,
    onRestoreSeller: () -> Unit,
    onChangePlan: (SellerPlanType, Int) -> Unit,
    onUpdatePremiumPrice: (Double) -> Unit,
    onCreatePlan: (name: String, price: Double, limit: Int, features: List<String>) -> Unit
) {
    var showCreatePlanDialog by remember { mutableStateOf(false) }
    var priceInput by remember { mutableStateOf(premiumPriceBdt.toInt().toString()) }
    var showBankDetailsDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Admin Header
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
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(RoyalBluePrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin", tint = LuxuryGold, modifier = Modifier.size(32.dp))
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text("SUPER ADMIN & VENDOR MANAGEMENT", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Urban Heights Global Commerce Governance", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
                    }
                }
            }
        }

        // Platform KPI Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlassCard(cornerRadius = 14.dp, modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("PLATFORM GMV", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Text("৳1.48 CR", style = MaterialTheme.typography.titleMedium, color = RoyalBluePrimary, fontWeight = FontWeight.Bold)
                    }
                }

                GlassCard(cornerRadius = 14.dp, modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("COMMISSION SHARE", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Text("৳12.62 LAKH", style = MaterialTheme.typography.titleMedium, color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                    }
                }

                GlassCard(cornerRadius = 14.dp, modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("VERIFIED SELLERS", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Text("142 Stores", style = MaterialTheme.typography.titleMedium, color = LuxuryGold, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Active Store Governance Section (Crown Horology BD)
        item {
            GlassCard(
                cornerRadius = 16.dp,
                hasGoldBorder = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("ACTIVE SELLER GOVERNANCE & CONTROLS", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = RoyalBluePrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Store: ${sellerKycData.businessName} (${sellerKycData.fullName})", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("Current Status: $sellerStatus | Plan: $sellerPlanType ($sellerProductLimit Products)", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Spacer(modifier = Modifier.height(10.dp))

                    // Row of Action Buttons
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (sellerStatus == SellerStatus.PENDING) {
                            Button(
                                onClick = onApproveSeller,
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                                modifier = Modifier.weight(1f).testTag("admin_approve_seller_btn")
                            ) {
                                Text("APPROVE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                            Button(
                                onClick = onRejectSeller,
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                modifier = Modifier.weight(1f).testTag("admin_reject_seller_btn")
                            ) {
                                Text("REJECT", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        } else if (sellerStatus == SellerStatus.APPROVED) {
                            Button(
                                onClick = onSuspendSeller,
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                modifier = Modifier.weight(1f).testTag("admin_suspend_seller_btn")
                            ) {
                                Text("SUSPEND SELLER", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        } else {
                            Button(
                                onClick = onRestoreSeller,
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                                modifier = Modifier.weight(1f).testTag("admin_restore_seller_btn")
                            ) {
                                Text("RESTORE SELLER", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        }

                        OutlinedButton(
                            onClick = { showBankDetailsDialog = true },
                            modifier = Modifier.weight(1f).testTag("admin_verify_bank_btn")
                        ) {
                            Text("VERIFY BANK", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Plan Toggle Buttons
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { onChangePlan(SellerPlanType.FREE, 5) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Set Free (5)", fontSize = 11.sp)
                        }
                        OutlinedButton(
                            onClick = { onChangePlan(SellerPlanType.PREMIUM, 100) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Set Premium (100)", fontSize = 11.sp)
                        }
                        OutlinedButton(
                            onClick = { onChangePlan(SellerPlanType.PREMIUM, 500) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Set Custom (500)", fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // Modify Subscription Pricing & Plans
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("SUBSCRIPTION PLANS & PRICING CONFIGURATION", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = priceInput,
                            onValueChange = { priceInput = it },
                            label = { Text("Premium Plan Price (৳)") },
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = {
                                val newPrice = priceInput.toDoubleOrNull() ?: 200.0
                                onUpdatePremiumPrice(newPrice)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary)
                        ) {
                            Text("UPDATE PRICE", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { showCreatePlanDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = LuxuryGold),
                        modifier = Modifier.fillMaxWidth().testTag("admin_create_plan_btn")
                    ) {
                        Text("+ CREATE NEW SUBSCRIPTION PLAN", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // View Payment History & Invoices
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Text("SELLER UPGRADE PAYMENTS & AUDIT LOGS", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))

                if (paymentHistory.isEmpty()) {
                    GlassCard(cornerRadius = 12.dp, modifier = Modifier.fillMaxWidth()) {
                        Text("No seller payment records captured yet.", modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                                    Text("Store Payment: ${record.planName}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text("Invoice: ${record.invoiceNumber} • Paid via ${record.paymentMethod}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text("৳${record.amountBdt.toInt()}", fontWeight = FontWeight.Bold, color = EmeraldSuccess, fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
        }

        // Audit & Security Logs
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Shield, contentDescription = "Security", tint = RoyalBluePrimary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("PLATFORM SECURITY & FRAUD ENGINE", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("• [10:02] Admin audit cleared ৳200 plan upgrade invoice.", fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• [09:42] AI Fraud Engine verified bKash payment routing #225261893.", fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• [08:15] SteadFast Courier API Webhook synced 28 package deliveries.", fontSize = 12.sp)
                }
            }
        }

        // Contact Information Footer
        item {
            ContactFooterComponent()
        }
    }

    // Modal Dialog 1: Bank Information Verification
    if (showBankDetailsDialog) {
        AlertDialog(
            onDismissRequest = { showBankDetailsDialog = false },
            title = { Text("Seller Bank & Mobile Banking Audit", fontWeight = FontWeight.Bold, color = RoyalBluePrimary) },
            text = {
                Column {
                    Text("Account Name: ${sellerKycData.bankAccountName}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("Bank Name: ${sellerKycData.bankName}", fontSize = 12.sp)
                    Text("Account Number: ${sellerKycData.bankAccountNumber}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Text("Branch: ${sellerKycData.branchName}", fontSize = 12.sp)
                    Text("Routing Number: ${sellerKycData.routingNumber}", fontSize = 12.sp)
                    Text("bKash / Nagad Number: ${sellerKycData.mobileBankingNumber}", fontSize = 12.sp, color = BkashPink, fontWeight = FontWeight.Bold)
                    Text("NID: ${sellerKycData.nationalId}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            confirmButton = {
                Button(
                    onClick = { showBankDetailsDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess)
                ) {
                    Text("MARK VERIFIED", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showBankDetailsDialog = false }) { Text("Close") }
            }
        )
    }

    // Modal Dialog 2: Create New Subscription Plan
    if (showCreatePlanDialog) {
        var planName by remember { mutableStateOf("") }
        var planPrice by remember { mutableStateOf("") }
        var planLimit by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showCreatePlanDialog = false },
            title = { Text("Create Custom Subscription Plan", fontWeight = FontWeight.Bold, color = RoyalBluePrimary) },
            text = {
                Column {
                    OutlinedTextField(value = planName, onValueChange = { planName = it }, label = { Text("Plan Name (e.g. VIP Enterprise)") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = planPrice, onValueChange = { planPrice = it }, label = { Text("Price in BDT (৳)") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = planLimit, onValueChange = { planLimit = it }, label = { Text("Product Listing Limit (e.g. 500)") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val price = planPrice.toDoubleOrNull() ?: 500.0
                        val limit = planLimit.toIntOrNull() ?: 200
                        if (planName.isNotBlank()) {
                            onCreatePlan(
                                planName,
                                price,
                                limit,
                                listOf("Custom Product Limit: $limit", "Dedicated Account Manager", "Custom Commission Rate")
                            )
                        }
                        showCreatePlanDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary)
                ) {
                    Text("SAVE PLAN")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreatePlanDialog = false }) { Text("Cancel") }
            }
        )
    }
}
