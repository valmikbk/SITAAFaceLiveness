package com.anthrasync.sitaafaceliveness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.anthrasync.sitaafaceliveness.navigation.MainNavGraph
import com.anthrasync.sitaafaceliveness.ui.theme.FaceLivenessTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FaceLivenessTheme {
                val navController = rememberNavController()
                MainNavGraph(navController)
            }
        }
    }
}
