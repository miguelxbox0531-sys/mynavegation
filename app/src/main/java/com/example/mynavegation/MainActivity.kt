package com.example.mynavegation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mynavegation.ui.theme.MynavegationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MynavegationTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf<Any>(Home) }

    when (val screen = currentScreen) {
        is Home -> {
            Home { id, name ->
                currentScreen = Profile(userId = id, userName = name)
            }
        }
        is Profile -> {
            ProfileScreen(
                userId = screen.userId,
                userName = screen.userName,
                onBack = {
                    currentScreen = Home
                },
            )
        }
    }
}
