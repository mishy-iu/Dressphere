package com.mitchelle.dressphere.ui.screens.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mitchelle.dressphere.ui.screens.cart.CartViewModel
import kotlinx.coroutines.flow.MutableStateFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(viewModel: CartViewModel? = null, navController: NavController) {
    val totalPrice by (viewModel?.totalPrice ?: MutableStateFlow(0.0)).collectAsState()
    var fullName by remember { mutableStateOf("") }
    OutlinedTextField(
        value = fullName,
        onValueChange = { newText ->
            fullName = newText
        },
        label = { Text("Full Name") },
        // Add other modifiers and styling as needed
    )
    var address by remember { mutableStateOf("") }
    OutlinedTextField(
        value = address,
        onValueChange = { newText ->
            address = newText
        },
        label = { Text("Address") },
        // Add other modifiers and styling as needed
    )
    var phoneNumber by remember { mutableStateOf("") }
    OutlinedTextField(
        value = phoneNumber,
        onValueChange = { newText ->
            phoneNumber = newText
        },
        label = { Text("Phone Number") },
        // Add other modifiers and styling as needed
    )
    var email by remember { mutableStateOf("") }
    OutlinedTextField(
        value = email,
        onValueChange = { newText ->
            email = newText
        },
        label = { Text("Email") },
        // Add other modifiers and styling as needed
    )



    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Checkout",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack(route = "cart", inclusive = false) }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF40E0D0), // turquoise
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF40E0D0), Color(0xFFAFEEEE)) // turquoise to pale aqua
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // --- Shipping details form ---
            Column {
                Text(
                    "🌊 Shipping Details",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Cursive,
                        color = Color(0xFF004D40) // deep sea green
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = "", onValueChange = {}, label = { Text("Full Name") })
                OutlinedTextField(value = "", onValueChange = {}, label = { Text("Address") })
                OutlinedTextField(value = "", onValueChange = {}, label = { Text("Phone Number") })
            }

            // --- Bottom section with total + button ---
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "💎 Total: KES ${String.format("%,.2f", totalPrice)}",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF006064), // aquatic teal
                    fontFamily = FontFamily.Serif
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        navController.popBackStack("intent", inclusive = false)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF008080), // teal
                        contentColor = Color.White
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("🌴 Place Order & Ride the Wave 🌊")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CheckOutScreenPreview() {
    CheckoutScreen(navController = rememberNavController())
}
