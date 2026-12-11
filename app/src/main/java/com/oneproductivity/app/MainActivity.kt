package com.oneproductivity.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.oneproductivity.app.ui.screens.AppScaffold
import com.oneproductivity.app.ui.theme.AppTheme
import com.oneproductivity.app.ui.theme.OneProductivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            var theme by rememberSaveable { mutableStateOf(AppTheme.SYSTEM) }
            OneProductivityTheme(theme = theme) {
                AppScaffold(
                    currentTheme = theme,
                    onThemeChange = { theme = it }
                )
            }
        }
    }
}
