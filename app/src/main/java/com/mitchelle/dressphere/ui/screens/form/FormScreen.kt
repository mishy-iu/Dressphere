package com.mitchelle.dressphere.ui.screens.form

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.airbnb.lottie.compose.*
import com.mitchelle.dressphere.R
import com.mitchelle.dressphere.navigation.ROUT_DETAIL
import com.mitchelle.dressphere.navigation.ROUT_LOGIN
import com.mitchelle.dressphere.ui.theme.elegant
import com.mitchelle.dressphere.ui.theme.turqmish

@Composable
fun FormScreen(navController: NavController) {

    // ✨ State variables for inputs
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmpassword by remember { mutableStateOf("") }

    // 🌊 Ocean-inspired gradient background
    val oceanBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF00C9FF), Color(0xFF92FE9D)) // sea blue → seafoam green
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = oceanBrush),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // 🌊 Lottie animation (wave-like floating effect)
        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.mishy))
        val progress by animateLottieCompositionAsState(composition)
        LottieAnimation(
            composition = composition,
            progress = progress,           // <-- pass the Float directly
            modifier = Modifier.size(180.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🐚 Card container (like a seashell opening at the shore)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(700.dp),
            shape = RoundedCornerShape(topStart = 50.dp, topEnd = 50.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp)
            ) {

                Spacer(modifier = Modifier.height(8.dp))

                // 🌴 Title
                Text(
                    text = "Sign Up",
                    fontSize = 38.sp,
                    color = elegant,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Cursive
                )

                Spacer(modifier = Modifier.height(6.dp))

                // ✨ Subtitle
                Text(
                    text = "Dive into Dressphere and ride the wave of style.",
                    fontSize = 20.sp,
                    color = Color.Black,
                )

                Spacer(modifier = Modifier.height(20.dp))

                // 🌊 Username
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Username",
                            tint = turqmish
                        )
                    },
                    label = { Text("Username") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = elegant,
                        focusedBorderColor = Color.Black,
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 🌊 Email
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Email",
                            tint = turqmish
                        )
                    },
                    label = { Text("Email") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = elegant,
                        focusedBorderColor = Color.Black,
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 🌊 Password
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Password",
                            tint = turqmish
                        )
                    },
                    label = { Text("Password") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = elegant,
                        focusedBorderColor = Color.Black,
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 🌊 Confirm Password
                OutlinedTextField(
                    value = confirmpassword,
                    onValueChange = { confirmpassword = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Confirm Password",
                            tint = turqmish
                        )
                    },
                    label = { Text("Confirm Password") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = elegant,
                        focusedBorderColor = Color.Black,
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(20.dp))

                // 🐬 Sign Up Button
                Button(
                    onClick = { navController.navigate(ROUT_DETAIL) },
                    colors = ButtonDefaults.buttonColors(turqmish),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 50.dp)
                ) {
                    Text(text = "Sign Up", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(12.dp))

                // ⚓ Already have account?
                TextButton(onClick = { navController.navigate(ROUT_LOGIN) }) {
                    Text(text = "Already have an account? Login", color = elegant)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormScreenPreview() {
    FormScreen(rememberNavController())
}
