package com.mitchelle.dressphere.ui.screens.intent

import android.content.Intent
import android.provider.MediaStore
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.PhotoCamera

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mitchelle.dressphere.R
import com.mitchelle.dressphere.navigation.ROUT_HOME
import com.mitchelle.dressphere.navigation.ROUT_ITEM
import com.mitchelle.dressphere.navigation.ROUT_PROFILE

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentScreen(navController: NavController) {
    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Stay Connected", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUT_ITEM) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0288D1),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },

        bottomBar = {
            NavigationBar(containerColor = Color(0xFF01579B)) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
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
                    selected = selectedIndex == 1,
                    onClick = {
                        selectedIndex = 1
                        navController.navigate(ROUT_PROFILE) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        },


        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Future action */ },
                containerColor = Color(0xFF4FC3F7)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },

        content = { paddingValues ->
            val mContext = LocalContext.current

            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .paint(
                        painter = painterResource(R.drawable.bg),
                        contentScale = ContentScale.FillBounds
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Connect with Dressphere",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Seamlessly stay in touch, make payments, and share your style inspiration 🌊",
                    fontSize = 16.sp,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 20.dp),
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // STK
                ActionButton(
                    text = "Pay with STK",
                    icon = { Icon(Icons.Default.Payment, contentDescription = null) }
                ) {
                    val simToolKitLaunchIntent =
                        mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                    simToolKitLaunchIntent?.let { mContext.startActivity(it) }
                }

                // SMS
                ActionButton(
                    text = "Message Us",
                    icon = { Icon(Icons.Default.Message, contentDescription = null) }
                ) {
                    val smsIntent = Intent(Intent.ACTION_SENDTO)
                    smsIntent.data = "smsto:0768437742".toUri()
                    smsIntent.putExtra("sms_body", "Hello Mish, how was your day?")
                    mContext.startActivity(smsIntent)
                }

                // CALL
                ActionButton(
                    text = "Call Us Now",
                    icon = { Icon(Icons.Default.Call, contentDescription = null) }
                ) {
                    val callIntent = Intent(Intent.ACTION_DIAL)
                    callIntent.data = "tel:0768437742".toUri()
                    mContext.startActivity(callIntent)
                }

                // EMAIL
                ActionButton(
                    text = "Send Us an Email",
                    icon = { Icon(Icons.Default.Email, contentDescription = null) }
                ) {
                    val shareIntent = Intent(Intent.ACTION_SEND)
                    shareIntent.type = "text/plain"
                    shareIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf("miwambo04@gmail.com"))
                    shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Inquiry from Dressphere")
                    shareIntent.putExtra(Intent.EXTRA_TEXT, "Hello, I’d love to know more about your products!")
                    mContext.startActivity(shareIntent)
                }

                // SHARE
                ActionButton(
                    text = "Share Dressphere",
                    icon = { Icon(Icons.Default.Share, contentDescription = null) }
                ) {
                    val shareIntent = Intent(Intent.ACTION_SEND)
                    shareIntent.type = "text/plain"
                    shareIntent.putExtra(Intent.EXTRA_TEXT, "🌊 Discover beachwear fashion at Dressphere!")
                    mContext.startActivity(Intent.createChooser(shareIntent, "Share"))
                }

                // CAMERA
                ActionButton(
                    text = "Open Camera",
                    icon = { Icon(Icons.Default.PhotoCamera, contentDescription = null) }
                ) {
                    val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    if (cameraIntent.resolveActivity(mContext.packageManager) != null) {
                        mContext.startActivity(cameraIntent)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "💡 Tip: Use these quick actions to stay stylishly connected with Dressphere.",
                    fontSize = 13.sp,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 20.dp),
                    lineHeight = 18.sp
                )
            }
        }
    )
}

@Composable
fun ActionButton(text: String, icon: @Composable (() -> Unit)? = null, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .width(240.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = Color(0xFF0288D1)
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            icon?.invoke()
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview
@Composable
fun IntentScreenPreview() {
    IntentScreen(rememberNavController())
}
