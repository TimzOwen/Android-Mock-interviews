package com.timzowen.sheepify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.timzowen.sheepify.ui.screens.ArticleScreen
import com.timzowen.sheepify.ui.theme.SheepifyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SheepifyTheme {
                ArticleScreen()
            }
        }
    }
}

