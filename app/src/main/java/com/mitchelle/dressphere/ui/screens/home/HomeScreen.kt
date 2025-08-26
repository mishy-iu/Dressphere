package com.mitchelle.dressphere.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mitchelle.dressphere.R
import com.mitchelle.dressphere.navigation.ROUT_ABOUT
import com.mitchelle.dressphere.ui.theme.lalag
import com.mitchelle.dressphere.ui.theme.lightlight
import com.mitchelle.dressphere.ui.theme.mishmish

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(lalag, lightlight) // keeps your beachy vibe
                )
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {

        // Hero image
        Image(
            painter = painterResource(R.drawable.homsc),
            contentDescription = "wonder",
            modifier = Modifier
                .size(280.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Dressphere logo with gradient text
        GradientText(
            text = "Dressphere",
            gradient = Brush.linearGradient(
                listOf(Color(0xFFFF8A65), Color(0xFF9575CD)) // coral → lilac gradient
            ),
            fontSize = 42,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Cursive // playful & stylish
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Subtitle tagline
        Text(
            text = "Discover Trends, Embrace the Vibe 🌊",
            fontSize = 20.sp,
            color = Color(0xFF4DB6AC), // pastel teal
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Description
        Text(
            text = "Your ultimate beachwear and fashion companion – explore endless ideas, create your virtual wardrobe, and stay ahead of the latest trends.",
            fontSize = 15.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Call-to-action button (unchanged functionality)
        Button(
            onClick = { navController.navigate(ROUT_ABOUT) },
            colors = ButtonDefaults.buttonColors(containerColor = mishmish),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(55.dp),
            elevation = ButtonDefaults.buttonElevation(8.dp)
        ) {
            Text(
                text = "Get Cracking...!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// ✨ Reusable GradientText composable
@Composable
fun GradientText(
    text: String,
    gradient: Brush,
    fontSize: Int,
    fontWeight: FontWeight,
    fontFamily: FontFamily
) {
    Text(
        text = text,
        style = TextStyle(
            brush = gradient,
            fontSize = fontSize.sp,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            textAlign = TextAlign.Center
        )
    )
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}
