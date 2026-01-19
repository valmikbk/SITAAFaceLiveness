package com.anthrasync.sitaafaceliveness.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anthrasync.sitaafaceliveness.ui.theme.*

@Composable
fun HowItWorksCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            Text(
                "How It Works",
                color = TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            StepItem(1, "Position your face in the camera frame")
            StepItem(2, "AI analyzes facial features and authenticity")
            StepItem(3, "Get instant verification results")
        }
    }
}

@Composable
private fun StepItem(step: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .background(PrimaryGreen, RoundedCornerShape(50)),
            contentAlignment = Alignment.Center
        ) {
            Text(step.toString(), color = TextPrimary)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(text, color = TextSecondary)
    }
}