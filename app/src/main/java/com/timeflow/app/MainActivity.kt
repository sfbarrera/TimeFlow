package com.timeflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.timeflow.app.navigation.TimeFlowNavHost
import com.timeflow.app.ui.theme.TimeFlowColors
import com.timeflow.app.ui.theme.TimeFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TimeFlowTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = TimeFlowColors.White,
                ) {
                    val navController = rememberNavController()
                    TimeFlowNavHost(navController = navController)
                }
            }
        }
    }
}
