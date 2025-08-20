package com.mitchelle.dressphere.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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
fun HomeScreen(navController: NavController){

    Column(
        modifier = Modifier.fillMaxSize().background(lalag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.homsc),
            contentDescription = "wonder",
            modifier = Modifier.size(350.dp).clip(shape = CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(10.dp))



        Text(
            text = "Aloha!!",
            fontSize = 40.sp,
            color = mishmish,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.ExtraBold

        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Find more Trends!!!",
            fontSize = 20.sp,
            color = Color.Black,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.ExtraBold

        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Dressphere is your ultimate fashion companion-explore endless ideas,create your virtual wardrobe,and stay ahead of the latest trends.",
            fontSize = 15.sp,
            color = Color.Black,
            textAlign = TextAlign.Center

        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                navController.navigate(ROUT_ABOUT)
            },
            colors = ButtonDefaults.buttonColors(mishmish),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)



        ) {
            Text(text = "Get Cracking....!")
        }

















    }





}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(rememberNavController())
}