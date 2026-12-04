package com.example.bitsandbox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var tab by remember { mutableIntStateOf(0) }

                Scaffold(topBar = {
                    Column {
                        TopAppBar(title = { Text("BitLab") })
                        TabRow(selectedTabIndex = tab) {
                            Tab(selected = tab == 0, onClick = { tab = 0 }) { Text("Ур 1") }
                            Tab(selected = tab == 1, onClick = { tab = 1 }) { Text("Ур 2") }
                            Tab(selected = tab == 2, onClick = { tab = 2 }) { Text("Ур 3") }
                        }
                    }
                }) { p ->
                    Box(Modifier.padding(p).fillMaxSize()) {
                        when (tab) {
                            0 -> Level1()
                            1 -> Level2()
                            else -> Level3()
                        }
                    }
                }
            }
        }
    }
}