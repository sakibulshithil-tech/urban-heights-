package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary

@Composable
fun ContactFooterComponent(
    modifier: Modifier = Modifier
) {
    GlassCard(
        cornerRadius = 20.dp,
        hasGoldBorder = true,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Brand Title
            Text(
                text = "URBAN HEIGHTS LUXURY MARKETPLACE",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = RoyalBluePrimary,
                letterSpacing = 1.sp
            )
            Text(
                text = "Bespoke Fashion & Global Multi-Vendor Commerce Guild",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            // Contact Emails
            Text(text = "CONTACT & SUPPORT DIRECTORY", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = LuxuryGold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Email, contentDescription = "Email", tint = RoyalBluePrimary, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = "Customer Support: support@urbanheights.com", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "Business Enquiries: business@urbanheights.com", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(text = "Seller Helpdesk: sellers@urbanheights.com", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Phone & WhatsApp
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Call, contentDescription = "Phone", tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = "Hotline: +880 1700 000000", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(text = "WhatsApp VIP Concierge: +880 1700 000000", fontSize = 12.sp, color = EmeraldSuccess, fontWeight = FontWeight.SemiBold)
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            // Manual Bank Details
            Text(text = "MANUAL BANK TRANSFER INFORMATION", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = LuxuryGold)
            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.AccountBalance, contentDescription = "Bank", tint = RoyalBluePrimary, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = "Account Name: Urban Heights Ltd.", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Bank Name: City Bank PLC", fontSize = 12.sp)
                    Text(text = "Account Number: 1102938475601", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "Branch: Gulshan Avenue Branch, Dhaka", fontSize = 12.sp)
                    Text(text = "Routing Number: 225261893", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "© 2026 Urban Heights Bangladesh. All rights reserved. Encrypted 256-bit SSL Gateway.",
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
