package com.anthrasync.sitaafaceliveness.camera

import android.Manifest
import android.net.Uri
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import com.anthrasync.sitaafaceliveness.camera.util.CameraCoordinateMapper
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape



@Composable
fun CameraPreviewScreen(
    navController: NavHostController
) {

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var permissionGranted by remember { mutableStateOf(false) }

    // 🔑 Holds final navigation payload
    // Format: PASS:<imageUri> or FAIL:<imageUri>
    var result by remember { mutableStateOf<String?>(null) }

    // 🔑 Temporary holder for saved image URI (PASS or FAIL)
    var pendingImageUri by remember { mutableStateOf("") }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            permissionGranted = granted
        }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    // 🚀 SAFE NAVIGATION FROM COMPOSE SCOPE
    LaunchedEffect(result) {
        result?.let {
            val parts = it.split(":", limit = 2)
            val status = parts[0]
            val imageUri = parts.getOrNull(1) ?: ""

            navController.navigate(
                "result/$status/${Uri.encode(imageUri)}"
            ) {
                popUpTo("camera") { inclusive = true }
            }
        }
    }

    if (!permissionGranted) return

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->

            val previewView = PreviewView(ctx).apply {
                scaleType = PreviewView.ScaleType.FILL_CENTER
            }

            val overlayView = FaceOverlayView(ctx)

            val container = FrameLayout(ctx).apply {
                addView(previewView)
                addView(overlayView)
            }

            val livenessProcessor = LivenessProcessor(
                context = ctx,

                // ✅ PASS
                onPass = {
                    overlayView.post {
                        overlayView.setLive()
                        Toast.makeText(
                            ctx,
                            "✅ PASS - Live Face Captured",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    result = "PASS:$pendingImageUri"
                },

                // ❌ FAIL
                onFail = {
                    overlayView.post {
                        overlayView.setSpoof()
                        Toast.makeText(
                            ctx,
                            "❌ FAIL - Spoof / Timeout",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    result = "FAIL:$pendingImageUri"
                },

                // 🎯 FACE ROI UPDATE
                onFaceBounds = { rect, image ->
                    val uiRect = CameraCoordinateMapper.mapRectToView(
                        rect,
                        image.width,
                        image.height,
                        overlayView.width,
                        overlayView.height
                    )
                    overlayView.updateRoi(uiRect)
                }
            )

            // 🔗 RECEIVE IMAGE URI FROM LIVENESS PROCESSOR (PASS & FAIL)
            livenessProcessor.setOnImageSaved { imageUri ->
                pendingImageUri = imageUri
            }

            CameraXManager(
                context = ctx,
                lifecycleOwner = lifecycleOwner,
                livenessProcessor = livenessProcessor
            ).start(previewView)

            container
        }
    )

    // ================= TOP INSTRUCTION =================
    if (result == null) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.Black.copy(alpha = 0.55f)
            ) {
                Text(
                    text = "Blink and perform slow head movement",
                    modifier = Modifier.padding(
                        horizontal = 20.dp,
                        vertical = 12.dp
                    ),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )
            }
        }
    }

}
