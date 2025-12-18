package com.example.healthimcapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.healthimcapp.ui.navigation.AppNav
import com.example.healthimcapp.ui.theme.HealthIMCAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HealthIMCAppTheme {
                AppNav()
            }
        }

    }
}
