package com.example.ui.screens.support

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HelpCenter
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PhoneCallback
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShieldCheck
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.data.model.FaqItem
import com.example.ui.components.ContactFooterComponent
import com.example.ui.components.GlassCard
import com.example.ui.theme.BkashPink
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun HelpCenterScreen(
    faqList: List<FaqItem>,
    announcement: String?,
    supportLanguage: String,
    onOpenLiveChat: () -> Unit,
    onOpenSupportTickets: () -> Unit,
    onOpenContactPage: () -> Unit,
    onRequestCallback: (name: String, phone: String, time: String, category: String) -> Unit,
    onToggleLanguage: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryFilter by remember { mutableStateOf("All") }
    var expandedFaqId by remember { mutableStateOf<String?>(null) }
    var showCallbackDialog by remember { mutableStateOf(false) }

    val categories = listOf("All", "Order & Delivery", "Payment Issues", "Refund & Return", "Seller Support", "Product Warranty", "Account & Login")

    val communityThreads = listOf(
        Triple("Best way to track Steadfast Courier across Sylhet?", "18 replies • 142 views", "Posted by Tanvir H."),
        Triple("bKash 10% Cashback offer validation timeframe", "24 replies • 310 views", "Posted by Rehana S."),
        Triple("Crown Horology Warranty claims process guide", "9 replies • 95 views", "Posted by Agent Shuvo")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Broadcast Announcement Ticker
        if (!announcement.isNull_or_blank()) {
            item {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = LuxuryGold.copy(alpha = 0.15f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Campaign, contentDescription = "Announcement", tint = LuxuryGold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = announcement,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Hero Header & Search Bar
        item {
            GlassCard(
                cornerRadius = 20.dp,
                hasGoldBorder = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "URBAN HEIGHTS HELP CENTER",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBluePrimary
                            )
                            Text(
                                text = "24/7 World-Class Customer Support & Self-Service",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        OutlinedButton(
                            onClick = onToggleLanguage,
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = RoyalBluePrimary),
                            modifier = Modifier.testTag("help_center_lang_toggle")
                        ) {
                            Icon(Icons.Default.Language, contentDescription = "Language", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(supportLanguage, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text(if (supportLanguage == "BN") "কীভাবে সাহায্য করতে পারি? (উদা: ডেলিভারি, বিকাশ...)" else "Search FAQs, Order issues, bKash payments...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = RoyalBluePrimary) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("faq_search_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            }
        }

        // Quick Helpline & Direct Action Bar
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("24/7 CUSTOMER CARE HELPLINES", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = RoyalBluePrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Call, contentDescription = "Phone", tint = RoyalBluePrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("+880 1700 000000", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Chat, contentDescription = "WhatsApp", tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("WhatsApp 24/7", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = EmeraldSuccess)
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Email, contentDescription = "Email", tint = BkashPink, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("support@urbanheights.com", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        // Quick Portal Grid Buttons
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlassCard(
                    cornerRadius = 14.dp,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenSupportTickets() }
                        .testTag("open_tickets_portal_btn")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.ConfirmationNumber, contentDescription = "Tickets", tint = RoyalBluePrimary, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Support Tickets", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Text("Track & Reply", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                GlassCard(
                    cornerRadius = 14.dp,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenLiveChat() }
                        .testTag("open_live_chat_portal_btn")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.SupportAgent, contentDescription = "Live Chat", tint = LuxuryGold, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("24/7 Live Chat", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Text("< 2 Min Response", fontSize = 10.sp, color = EmeraldSuccess)
                    }
                }

                GlassCard(
                    cornerRadius = 14.dp,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { showCallbackDialog = true }
                        .testTag("request_callback_portal_btn")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.PhoneCallback, contentDescription = "Callback", tint = EmeraldSuccess, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Request Callback", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Text("Agent Calls You", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // Category Filter Chips
        item {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text("FREQUENTLY ASKED QUESTIONS (FAQ)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategoryFilter == cat,
                            onClick = { selectedCategoryFilter = cat },
                            label = { Text(cat, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = RoyalBluePrimary,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }
        }

        // FAQ Items List
        val filteredFaqs = faqList.filter { item ->
            val matchCategory = selectedCategoryFilter == "All" || item.category.equals(selectedCategoryFilter, ignoreCase = true)
            val matchSearch = searchQuery.isBlank() ||
                    item.questionEn.contains(searchQuery, ignoreCase = true) ||
                    item.questionBn.contains(searchQuery, ignoreCase = true) ||
                    item.answerEn.contains(searchQuery, ignoreCase = true)
            matchCategory && matchSearch
        }

        items(filteredFaqs) { faq ->
            val isExpanded = expandedFaqId == faq.id
            GlassCard(
                cornerRadius = 14.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable {
                        expandedFaqId = if (isExpanded) null else faq.id
                    }
                    .testTag("faq_item_${faq.id}")
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (supportLanguage == "BN") faq.questionBn else faq.questionEn,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = "Expand",
                            tint = RoyalBluePrimary
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(modifier = Modifier.padding(top = 10.dp)) {
                            HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp))
                            Text(
                                text = if (supportLanguage == "BN") faq.answerBn else faq.answerEn,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Category: ${faq.category}",
                                fontSize = 10.sp,
                                color = LuxuryGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Community Forum Section
        item {
            GlassCard(
                cornerRadius = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Forum, contentDescription = "Forum", tint = RoyalBluePrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("COMMUNITY FORUM & DISCUSSIONS", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }

                        TextButton(onClick = onOpenContactPage) {
                            Text("Full Contact Page", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    communityThreads.forEach { (title, meta, author) ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(meta, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(author, fontSize = 11.sp, color = LuxuryGold, fontWeight = FontWeight.Bold)
                            }
                            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))
                        }
                    }
                }
            }
        }

        // Footer Contact Section
        item {
            ContactFooterComponent()
        }
    }

    // Modal Dialog: Request Call-Back
    if (showCallbackDialog) {
        var cbName by remember { mutableStateOf("") }
        var cbPhone by remember { mutableStateOf("") }
        var cbTime by remember { mutableStateOf("10:00 AM - 12:00 PM") }
        var cbCategory by remember { mutableStateOf("Order Issue") }

        AlertDialog(
            onDismissRequest = { showCallbackDialog = false },
            title = { Text("Request Immediate Call-Back", fontWeight = FontWeight.Bold, color = RoyalBluePrimary) },
            text = {
                Column {
                    Text("Enter your contact details and a Senior VIP Support Agent will call you back within 15 minutes.", fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(value = cbName, onValueChange = { cbName = it }, label = { Text("Your Full Name") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = cbPhone, onValueChange = { cbPhone = it }, label = { Text("Phone Number (+8801...)") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = cbTime, onValueChange = { cbTime = it }, label = { Text("Preferred Time Window") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (cbPhone.isNotBlank()) {
                            onRequestCallback(cbName.ifBlank { "Valued Customer" }, cbPhone, cbTime, cbCategory)
                        }
                        showCallbackDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess)
                ) {
                    Text("SUBMIT CALL REQUEST", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCallbackDialog = false }) { Text("Cancel") }
            }
        )
    }
}
