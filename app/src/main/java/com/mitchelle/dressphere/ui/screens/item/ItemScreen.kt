package com.mitchelle.dressphere.ui.screens.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mitchelle.dressphere.R
import com.mitchelle.dressphere.navigation.ROUT_CART
import com.mitchelle.dressphere.navigation.ROUT_CATEGORY

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemScreen(navController: NavController) {
    var search by remember { mutableStateOf("") }

    OutlinedTextField(
        value = search,
        onValueChange = { search = it },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search"
            )
        },
        placeholder = {
            Text(text = "Search products...", color = Color.Gray)
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.White,
            unfocusedBorderColor = Color.White,
            cursorColor = Color.White,
            focusedContainerColor = Color(0x3300840B),
            unfocusedContainerColor = Color(0x2200840B)
        ),
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                if (search.isNotBlank()) {
                    // Navigate to product screen with query
                    navController.navigate("productList/$search")
                }
            }
        )
    )


    // Background gradient (aquatic vibe)
    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF00B4DB), // aqua blue
            Color(0xFF0083B0)  // deep sea blue
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {
        // TopAppBar
        TopAppBar(
            title = { Text(text = "🌊 Dressphere Products", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF006994), // deep ocean blue
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White
            ),
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "menu")
                }
            },
            actions = {
                IconButton(onClick = {
                    navController.navigate(ROUT_CART)
                }) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "cart")
                }
                IconButton(onClick = {
                    navController.navigate(ROUT_CATEGORY)
                }) {
                    Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "forward")
                }
            }
        )

        // Banner Image
        Image(
            painter = painterResource(R.drawable.swim),
            contentDescription = "swim",
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(10.dp))

        // SearchBar
        var search by remember { mutableStateOf("") }
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "search") },
            placeholder = { Text(text = "Search products...", color = Color.Gray) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.White,
                unfocusedBorderColor = Color.White,
                cursorColor = Color.White,
                focusedContainerColor = Color(0x3300B4DB),
                unfocusedContainerColor = Color(0x2200B4DB)
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "✨ Featured Products ✨",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Scrollable product list
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            ProductCard(
                image = R.drawable.beachy,
                title = "Pearl Necklace",
                price = "Ksh 600",
                rating = 4,
                navController = navController
            )
            ProductCard(
                image = R.drawable.sandals,
                title = "Turq Sandals",
                price = "Now: Ksh 400",
                rating = 4,
                navController = navController
            )
            ProductCard(
                image = R.drawable.beachbag,
                title = "Beach Bag",
                price = "Ksh 650",
                rating = 5,
                navController = navController
            )
            ProductCard(
                image = R.drawable.snorkel,
                title = "Snorkel",
                price = "Ksh 5700",
                rating = 4,
                navController = navController
            )
            ProductCard(
                image = R.drawable.suitkid1,
                title = "Swim Suit for Girls",
                price = "Ksh 500",
                rating = 4,
                navController = navController
            )
            ProductCard(
                image = R.drawable.flipflops,
                title = "Flip Flops",
                price = "Ksh 450",
                rating = 4,
                navController = navController
            )
            ProductCard(
                image = R.drawable.bottle,
                title = "Water Bottle",
                price = "Ksh 300",
                rating = 4,
                navController = navController
            )
            ProductCard(
                image = R.drawable.shell,
                title = "Beach Shell Bracelets",
                price = "Ksh 800",
                rating = 5,
                navController = navController
            )
            ProductCard(
                image = R.drawable.sunglass,
                title = "Sunglasses",
                price = "Ksh 1500",
                rating = 4,
                navController = navController
            )
        }
    }
}

@Composable
fun ProductCard(image: Int, title: String, price: String, rating: Int,navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(15.dp)
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = title,
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(15.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006994))
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = price, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00B4DB))
                Spacer(modifier = Modifier.height(6.dp))
                Row {
                    repeat(rating) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = "star", tint = Color(0xFF00B4DB))
                    }
                    repeat(5 - rating) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = "star", tint = Color.Gray)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = {
                        navController.navigate(ROUT_CART)

                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00B4DB)),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(text = "Buy Now", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ItemScreenPreview() {
    ItemScreen(rememberNavController())
}
