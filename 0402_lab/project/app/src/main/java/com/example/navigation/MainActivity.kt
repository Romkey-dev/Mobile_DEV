package com.example.navigation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navigation.navigation.UserNavGraph
import com.example.navigation.ui.theme.NavigationTheme

/** Запускает граф навигации и записывает основные события Activity в Logcat. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("Lab4Activity", "onCreate")
        enableEdgeToEdge()
        setContent { NavigationTheme { UserNavGraph() } }
    }

    override fun onStart() {
        super.onStart()
        Log.d("Lab4Activity", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Lab4Activity", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Lab4Activity", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Lab4Activity", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Lab4Activity", "onDestroy")
    }
}
