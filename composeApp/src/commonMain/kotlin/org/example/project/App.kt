package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import chatly.ui.navigation.AppNavigator

@Composable
fun App() {
    MaterialTheme {
        AppNavigator()
    }
}
