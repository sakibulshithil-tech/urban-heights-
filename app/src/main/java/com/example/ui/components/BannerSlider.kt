package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.RoyalBluePrimary
import kotlinx.coroutines.delay

data class BannerSlide(
    val title: String,
    val subtitle: String,
    val tagText: String,
    val drawableRes: Int
)

@Composable
fun BannerSlider(
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val slides = listOf(
        BannerSlide(
            title = "THE ROYAL SILK COLLECTION 2026",
            subtitle = "Mastercrafted Zari Sherwanis & Pure Muslin Jamdanis",
            tagText = "AUTUMN GALAS & EID DROPS",
            drawableRes = R.drawable.img_hero_banner
        ),
        BannerSlide(
            title = "SWISS HOROLOGY & FINE GOLD",
            subtitle = "18K Gold Chronographs with Verified Authenticity",
            tagText = "CROWN HOROLOGY BD EXCLUSIVE",
            drawableRes = R.drawable.img_flash_sale
        ),
        BannerSlide(
            title = "FLAGSHIP LUXURY BOUTIQUES",
            subtitle = "Verified Multi-Vendor Artisans Across Dhaka & Paris",
            tagText = "HYBRID MARKETPLACE PREMIERE",
            drawableRes = R.drawable.img_luxury_boutique
        )
    )

    var currentSlideIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(4500)
            currentSlideIndex = (currentSlideIndex + 1) % slides.size
        }
    }

    val activeSlide = slides[currentSlideIndex]

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(id = activeSlide.drawableRes),
            contentDescription = activeSlide.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Dark Luxury Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.85f),
                            Color.Black.copy(alpha = 0.4f),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center
        ) {
            // Tag Pill
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(LuxuryGold)
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(
                    text = activeSlide.tagText,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = activeSlide.title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = activeSlide.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 12.sp,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onExploreClick,
                colors = ButtonDefaults.buttonColors(containerColor = RoyalBluePrimary),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Text("EXPLORE NOW", style = MaterialTheme.typography.labelMedium, color = Color.White)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.Default.ArrowForward, contentDescription = "Explore", modifier = Modifier.size(14.dp))
            }
        }

        // Indicator Dots
        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            slides.indices.forEach { index ->
                Box(
                    modifier = Modifier
                        .size(if (index == currentSlideIndex) 10.dp else 6.dp)
                        .clip(CircleShape)
                        .background(if (index == currentSlideIndex) LuxuryGold else Color.White.copy(alpha = 0.5f))
                        .clickable { currentSlideIndex = index }
                )
            }
        }
    }
}
