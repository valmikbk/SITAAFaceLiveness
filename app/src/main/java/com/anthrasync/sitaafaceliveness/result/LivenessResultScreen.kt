package com.anthrasync.sitaafaceliveness.result

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter

@Composable
fun LivenessResultScreen(
    status: String,
    imageUri: String,
    navController: NavHostController
) {
    val isPass = status == "PASS"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0B0F1A),
                        Color(0xFF12172A)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(28.dp))

            // 🔹 TITLE
            Text(
                text = "Liveness Verification",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 📸 FACE IMAGE
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Black
                )
            ) {
                Image(
                    painter = rememberAsyncImagePainter(Uri.parse(imageUri)),
                    contentDescription = "Captured Face",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ✅ STATUS CHIP
            Surface(
                shape = RoundedCornerShape(50),
                color = if (isPass) Color(0xFF1E7F4F) else Color(0xFF8B1E1E)
            ) {
                Text(
                    text = if (isPass) "VERIFICATION PASSED" else "VERIFICATION FAILED",
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 🧾 SUBTEXT
            Text(
                text = if (isPass)
                    "Your identity has been successfully verified."
                else
                    "We could not verify your liveness. Please try again.",
                fontSize = 14.sp,
                color = Color(0xFFB0B4C8),
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            // 🔁 PRIMARY CTA
            Button(
                onClick = {
                    navController.navigate("camera") {
                        popUpTo("camera") { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2A6AF4)
                )
            ) {
                Text(
                    text = "Start Over",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
