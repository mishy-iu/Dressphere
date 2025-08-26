package com.mitchelle.dressphere.ui.screens.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mitchelle.dressphere.R
import com.mitchelle.dressphere.navigation.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavController) {

    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(
        // 🌊 TopBar
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Discover Oceanic Styles",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUT_ABOUT) }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0288D1), // deep ocean blue
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = { navController.navigate(ROUT_CART) }) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Cart",
                            tint = Color(0xFFFFD700) // golden cart
                        )
                    }
                }
            )
        },

        // 🌊 Bottom Bar
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            NavigationBar(containerColor = Color(0xFF0288D1)) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = currentRoute == ROUT_HOME,
                    onClick = {
                        navController.navigate(ROUT_HOME) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = currentRoute == ROUT_PROFILE,
                    onClick = {
                        navController.navigate(ROUT_PROFILE) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        },


                // 🌊 Floating Action
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(ROUT_CATEGORY) },
                containerColor = Color(0xFF4DD0E1) // aqua blue
            ) {
                Icon(Icons.Default.ArrowForward, contentDescription = "Explore", tint = Color.White)
            }
        },

        // 🌊 Content
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFB3E5FC), // light sky blue
                                Color(0xFFE0F7FA)  // soft aqua
                            )
                        )
                    )
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // 🔍 Search
                var search by remember { mutableStateOf("") }
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search", tint = Color(0xFF0288D1))
                    },
                    placeholder = { Text("Search....") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color(0xFF4DD0E1),
                        focusedBorderColor = Color(0xFF0288D1)
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                // 🏝 Categories
                Text(
                    text = "Shop by Categories",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF01579B),
                    modifier = Modifier.padding(start = 20.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.padding(start = 20.dp)) {
                    CategoryButton("Swimwear")
                    Spacer(modifier = Modifier.width(8.dp))
                    CategoryButton("Footwear")
                    Spacer(modifier = Modifier.width(8.dp))
                    CategoryButton("Accessories")
                }

                Spacer(modifier = Modifier.height(20.dp))

                // 🌊 Product Row
                Text(
                    text = "Trending Beach Vibes",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF01579B),
                    modifier = Modifier.padding(start = 20.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .horizontalScroll(rememberScrollState())
                ) {
                    ProductCard("Oceanic Jeweleries", "KES.700", R.drawable.beachjewel, navController)
                    Spacer(modifier = Modifier.width(16.dp))
                    ProductCard("Beach Hats", "KES.999", R.drawable.hats, navController)
                    Spacer(modifier = Modifier.width(16.dp))
                    ProductCard("Suit for Kids", "KES.1200", R.drawable.suitkid3, navController)
                }
            }
        }
    )
}

@Composable
fun CategoryButton(name: String) {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF4DD0E1), // aqua
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Text(text = name)
    }
}

@Composable
fun ProductCard(title: String, price: String, imageRes: Int, navController: NavController) {
    Card(
        onClick = {
            navController.navigate(ROUT_ITEM)
        },
        modifier = Modifier
            .width(200.dp)
            .height(250.dp),
        elevation = CardDefaults.elevatedCardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        )
    ) {
        Column {
            Image(
                painter = painterResource(imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 12.dp),
                color = Color(0xFF0288D1)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = price,
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 12.dp),
                color = Color(0xFF00796B)
            )
        }
    }
}

@Preview
@Composable
fun DetailScreenPreview() {
    DetailScreen(rememberNavController())
}
