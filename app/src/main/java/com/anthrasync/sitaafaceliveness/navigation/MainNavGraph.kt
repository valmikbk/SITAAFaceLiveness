package com.anthrasync.sitaafaceliveness.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.anthrasync.sitaafaceliveness.camera.CameraPreviewScreen
import com.anthrasync.sitaafaceliveness.result.LivenessResultScreen
import com.anthrasync.sitaafaceliveness.ui.theme.screen.FaceLivenessScreen

@Composable
fun MainNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.FACE_LIVENESS
    ) {

        composable(NavRoutes.FACE_LIVENESS) {
            FaceLivenessScreen(navController = navController)
        }

        composable(NavRoutes.CAMERA) {
            // ✅ PASS navController here
            CameraPreviewScreen(navController = navController)
        }

        composable(
            route = "result/{status}/{imageUri}",
            arguments = listOf(
                navArgument("status") { type = NavType.StringType },
                navArgument("imageUri") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val status = backStackEntry.arguments?.getString("status") ?: "FAIL"
            val imageUri = backStackEntry.arguments?.getString("imageUri") ?: ""

            LivenessResultScreen(
                status = status,
                imageUri = imageUri,
                navController = navController
            )
        }
    }
}
