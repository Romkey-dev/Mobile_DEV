package com.example.counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.counter.ui.CounterRoute
import com.example.counter.ui.theme.LabTheme

/** Открывает экран счётчика под управлением ViewModel. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { LabTheme(dynamicColor = false) { CounterRoute() } }
    }
}
