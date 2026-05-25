package com.example.unilinkprototype

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.unilinkprototype.ui.theme.UniLinkPrototypeTheme

enum class Screen(val label: String, val icon: String) {
    Home("Home", "⌂"),
    Links("Link", "∞"),
    Sessions("Sessions", "▣"),
    Spaces("Spaces", "⌖"),
    Profile("Profile", "○")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            UniLinkPrototypeTheme {
                UniLinkApp()
            }
        }
    }
}

@Composable
fun UniLinkApp() {
    var selectedScreen by remember { mutableStateOf(Screen.Home) }

    Scaffold(
        containerColor = Background,
        bottomBar = {
            UniLinkBottomNavigation(
                selectedScreen = selectedScreen,
                onScreenSelected = { selectedScreen = it }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(paddingValues)
        ) {
            when (selectedScreen) {
                Screen.Home -> HomeScreen()
                Screen.Links -> LinksScreen()
                Screen.Sessions -> SessionsScreen()
                Screen.Spaces -> SpacesScreen()
                Screen.Profile -> ProfileScreen()
            }
        }
    }
}