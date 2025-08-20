package com.mitchelle.dressphere.ui.screens.category

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mitchelle.dressphere.R
import com.mitchelle.dressphere.navigation.ROUT_DETAIL
import com.mitchelle.dressphere.navigation.ROUT_INTENT
import com.mitchelle.dressphere.navigation.ROUT_ITEM
import com.mitchelle.dressphere.ui.theme.mishmish

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient( // oceanic gradient 🌊
                    colors = listOf(
                        Color(0xFF1A2980), // deep ocean blue
                        Color(0xFF26D0CE)  // aqua turquoise
                    )
                )
            )
    ) {
        //TopAppBar
        TopAppBar(
            title = { Text(text = "Ocean of Categories") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF006994), // ocean teal
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White
            ),
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "fave"
                    )
                }
            },
            actions = {
                IconButton(onClick = {
                    navController.navigate(ROUT_INTENT)
                }) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "share"
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "info"
                    )
                }
            }
        )
        //End of TopAppBar

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "🌊 Drift Into Style!",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Where waves meet fashion – explore timeless beachwear that carries the spirit of the ocean.",
            fontSize = 16.sp,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 20.dp),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🌴 Shop by Category",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp),
            color = Color(0xFFE0FFFF)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Card - Swimsuits
        CategoryCard(
            title = "Swim Suits",
            imageRes = R.drawable.swimsuits,
            caption = "Ride the waves in style 🌊"
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Card - Beach Shoes
        CategoryCard(
            title = "Beach Shoes",
            imageRes = R.drawable.beachshoes,
            caption = "Walk the sands in comfort 🐚"
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "⚓ More categories dropping soon...",
            fontSize = 16.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate(ROUT_ITEM) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF20B2AA)), // sea green
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 50.dp)
        ) {
            Text(text = "🌺 Explore All Products", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🌐 Follow us on Instagram @dressphere_ke",
            fontSize = 15.sp,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 20.dp),
            textAlign = TextAlign.Center
        )

        Text(
            text = "📩 Need help? Contact us at dressphere.co.ke",
            fontSize = 15.sp,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 20.dp),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Dress like the tide – Fresh. Free. Flowing.",
            fontSize = 20.sp,
            color = Color(0xFFE0FFFF),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive
        )
    }
}

@Composable
fun CategoryCard(title: String, imageRes: Int, caption: String) {
    Card(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomStart
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0x88000000)) // soft dark overlay for readability
                    .padding(12.dp)
            ) {
                Column {
                    Text(
                        text = title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = caption,
                        fontSize = 14.sp,
                        color = Color(0xFFD1FFFF)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryScreenPreview() {
    CategoryScreen(rememberNavController())
}
