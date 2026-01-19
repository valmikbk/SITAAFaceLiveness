package com.anthrasync.sitaafaceliveness.ui.theme

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.anthrasync.sitaafaceliveness.navigation.NavRoutes

@Composable
fun FaceLivenessPermissionScreen(
    navController: NavController
) {
    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            navController.navigate(NavRoutes.CAMERA) {
                popUpTo(0)
            }
        }
    }

    LaunchedEffect(Unit) {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        if (granted) {
            navController.navigate(NavRoutes.CAMERA) {
                popUpTo(0)
            }
        } else {
            launcher.launch(Manifest.permission.CAMERA)
        }
    }
}
