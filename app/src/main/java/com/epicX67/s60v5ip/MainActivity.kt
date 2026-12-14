package com.epicX67.s60v5ip

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.epicX67.s60v5ip.ui.MainScreen
import com.epicX67.s60v5ip.ui.theme.S605thEdtionIconPackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            S605thEdtionIconPackTheme {
                MainScreen()
            }
        }
    }
}
