package com.example.lemonade

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.input.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.common.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppTheme { App() } }
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppPreview() = AppTheme { App() }

@Composable
fun App() {
    var step by rememberSaveable { mutableIntStateOf(1) }
    var squeezes by rememberSaveable { mutableIntStateOf(0) }
    val (image, label) = when (step) {
        1 -> R.drawable.tree to "Tap the lemon tree to select a lemon"
        2 -> R.drawable.lemon to "Keep tapping the lemon to squeeze it"
        3 -> R.drawable.glass_full to "Tap the lemonade to drink it"
        else -> R.drawable.glass_empty to "Tap the empty glass to start again"
    }
    Column {
    Box(Modifier.fillMaxWidth().background(Color(0xFFF9E44C)).statusBarsPadding().padding(16.dp), Alignment.Center) {
        Text("Lemonade", color = Color.Black, style = MaterialTheme.typography.titleLarge)
    }
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Button(
            onClick = {
                when (step) {
                    1 -> { squeezes = (2..4).random(); step = 2 }
                    2 -> { squeezes--; if (squeezes == 0) step = 3 }
                    3 -> step = 4
                    else -> step = 1
                }
            },
            shape = RoundedCornerShape(32.dp),
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(Color.Transparent)
        ) {
            Image(painterResource(image), contentDescription = label, Modifier.size(180.dp).clip(RoundedCornerShape(40.dp)))
        }
        Spacer(Modifier.height(16.dp))
        Text(label)
    }
    }
}
