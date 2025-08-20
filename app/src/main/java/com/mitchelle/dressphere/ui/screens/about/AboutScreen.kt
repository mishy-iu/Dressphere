package com.mitchelle.dressphere.ui.screens.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

import com.mitchelle.dressphere.ui.theme.lightlight
import com.mitchelle.dressphere.ui.theme.mishmish


@Composable
fun AboutScreen(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize().background(Color.Cyan),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){


        Image(
            painter = painterResource(R.drawable.abouts),
            contentDescription = "",
            modifier = Modifier.size(350.dp)

        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "The Dressphere Vibe",
            fontSize = 40.sp,
            color = Color.Black,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.ExtraBold

        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(

            text = "From breezy swimsuits and flowy cover-ups to bold accessories, every piece is crafted to keep you feeling confident, comfortable, and trendy. Whether you’re surfing, sunbathing, or simply chasing sunsets, Dressphere is here to bring you the perfect blend of coastal cool and youthful energy.",
            fontSize = 15.sp,
            color = Color.Black,
            textAlign = TextAlign.Center


        )

        Spacer(modifier = Modifier.height(30.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {

            Image(
                painter = painterResource(R.drawable.shop3),
                contentDescription = "",
                modifier = Modifier.size(70.dp)

            )



            Button(
                onClick = {
                    navController.navigate(ROUT_DETAIL)
                },
                colors = ButtonDefaults.buttonColors(androidx.compose.ui.graphics.Color.LightGray),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(text = "Skip")
            }
        }


    }





}

@Preview
@Composable
fun AboutScreenPreview(){
    AboutScreen(rememberNavController())
}