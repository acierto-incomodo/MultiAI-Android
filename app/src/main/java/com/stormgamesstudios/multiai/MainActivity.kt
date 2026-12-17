package com.stormgamesstudios.multiai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.stormgamesstudios.multiai.ui.screens.HomeScreen
import com.stormgamesstudios.multiai.ui.theme.*

private val MultiAIColorScheme = darkColorScheme(
    primary = Color(0xFFFFD54F),
    onPrimary = Color(0xFF000000),
    primaryContainer = Color(0xFF332900),
    secondary = Color(0xFFCCC2DC),
    background = Color(0xFF121212),
    surface = Color(0xFF1C1C1E),
    surfaceVariant = Color(0xFF2C2C2E),
    onBackground = Color(0xFFE6E1E5),
    onSurface = Color(0xFFE6E1E5),
    onSurfaceVariant = Color(0xFFCAC4D0),
    error = Color(0xFFFFB4AB)
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MultiAITheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun MultiAITheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MultiAIColorScheme,
        content = content
    )
}