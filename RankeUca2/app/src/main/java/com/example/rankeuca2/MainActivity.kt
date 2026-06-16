package com.example.rankeuca2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.rankeuca2.navigation.MainNavigation
import com.example.rankeuca2.ui.theme.RankeUca2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RankeUca2Theme {
                MainNavigation()
            }
        }
    }
}
