package com.example.shopease.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.shopease.ui.theme.Accent
import com.example.shopease.ui.theme.Primary
import com.example.shopease.ui.theme.Success
import com.example.shopease.ui.theme.TextMuted
import com.example.shopease.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: ShopViewModel,
    onBack: () -> Unit,
    onCartClick: () -> Unit
) {
    val product = viewModel.getProductById(productId) ?: return
    var added by remember { mutableStateOf(false) }
    val cartCount = viewModel.cartCount()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .clickable { onCartClick() }
                    ) {
                        Icon(
                            Icons.Filled.ShoppingCart,
                            contentDescription = "Cart",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                        if (cartCount > 0) {
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .align(Alignment.TopEnd)
                                    .clip(RoundedCornerShape(50))
                                    .background(Color(0xFFE53935)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    cartCount.toString(),
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp, color = Color.White) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp)
                        .navigationBarsPadding(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Price", fontSize = 11.sp, color = TextMuted, letterSpacing = 0.5.sp)
                        Text(
                            "$${"%.2f".format(product.price)}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Primary
                        )
                    }
                    Button(
                        onClick = { viewModel.addToCart(product); added = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (added) Success else Primary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.height(52.dp).width(190.dp)
                    ) {
                        Text(
                            if (added) "✓  Added to Bag" else "Add to Bag",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF7F5F2))
        ) {
            // Full-bleed hero image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .background(Color(product.bgColor))
            ) {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Dark gradient at top so back/cart icons are always visible
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Black.copy(alpha = 0.45f), Color.Transparent)
                            )
                        )
                )
            }

            // Content card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(top = 28.dp, bottom = 100.dp)
            ) {
                // Category label
                Text(
                    product.category.uppercase(),
                    fontSize = 11.sp,
                    letterSpacing = 2.sp,
                    color = Accent,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    product.name,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Primary,
                    lineHeight = 32.sp
                )

                Spacer(Modifier.height(12.dp))

                // Rating row
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val full = product.rating.toInt()
                    repeat(5) { i ->
                        Icon(
                            if (i < full) Icons.Filled.Star else Icons.Outlined.StarOutline,
                            null,
                            tint = Color(0xFFBFA46A),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "${product.rating}  ·  ${product.reviewCount} reviews",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }

                Spacer(Modifier.height(28.dp))

                Divider(color = Color(0xFFEAE8E4), thickness = 1.dp)

                Spacer(Modifier.height(24.dp))

                Text(
                    "ABOUT THIS PIECE",
                    fontSize = 11.sp,
                    letterSpacing = 2.sp,
                    color = TextMuted,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    product.description,
                    fontSize = 15.sp,
                    color = Color(0xFF3A3A3A),
                    lineHeight = 24.sp
                )

                Spacer(Modifier.height(28.dp))

                Divider(color = Color(0xFFEAE8E4), thickness = 1.dp)

                Spacer(Modifier.height(24.dp))

                // Details
                Text(
                    "DETAILS",
                    fontSize = 11.sp,
                    letterSpacing = 2.sp,
                    color = TextMuted,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(12.dp))

                listOf(
                    "Free delivery on orders over \$75",
                    "Easy 30-day returns",
                    "Ethically sourced materials"
                ).forEach { detail ->
                    Row(
                        modifier = Modifier.padding(vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Accent)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(detail, fontSize = 14.sp, color = Primary)
                    }
                }
            }
        }
    }
}