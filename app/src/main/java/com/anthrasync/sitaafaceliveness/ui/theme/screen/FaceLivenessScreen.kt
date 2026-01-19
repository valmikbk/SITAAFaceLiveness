package com.anthrasync.sitaafaceliveness.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CropFree
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anthrasync.sitaafaceliveness.navigation.NavRoutes
import com.anthrasync.sitaafaceliveness.ui.theme.*
import com.anthrasync.sitaafaceliveness.ui.theme.components.*
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.anthrasync.sitaafaceliveness.R


@Composable
fun FaceLivenessScreen(
    navController: NavController
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DarkBackground, Color.Black)
                )
            )
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item { Spacer(Modifier.height(30.dp)) }

            item {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(72.dp)
                )
            }


            item { Spacer(Modifier.height(16.dp)) }

            item {
                Text(
                    text = "Face Liveness",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            item {
                Text(
                    text = "Detection System",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryGreen
                )
            }

            item { Spacer(Modifier.height(10.dp)) }

            item {
                Text(
                    text = "AI-powered authentication to prevent spoofing attacks",
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            }

            item { Spacer(Modifier.height(28.dp)) }

            item {
                FeatureCard(
                    icon = Icons.Filled.CropFree,
                    title = "Passive Detection",
                    description = "AI analyzes face authenticity",
                    iconTint = AccentBlue
                )
            }

            item {
                FeatureCard(
                    icon = Icons.Filled.Visibility,
                    title = "Active Validation",
                    description = "Blink & movement checks",
                    iconTint = AccentOrange
                )
            }

            item {
                FeatureCard(
                    icon = Icons.Filled.Security,
                    title = "Anti-Spoofing",
                    description = "Detects photos",
                    iconTint = PrimaryGreen
                )
            }

            item { Spacer(Modifier.height(28.dp)) }

            item {
                Button(
                    onClick = { navController.navigate(NavRoutes.CAMERA) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
                ) {
                    Icon(Icons.Filled.CameraAlt, contentDescription = null)
                    Spacer(Modifier.width(10.dp))
                    Text("Start Liveness Check")
                }
            }

            item { Spacer(Modifier.height(40.dp)) }
        }
    }
}
