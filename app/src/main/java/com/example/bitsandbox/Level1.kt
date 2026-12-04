package com.example.bitsandbox

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

@Composable
fun Level1() {
    var v by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Display(v)
        Grid(v) { v = BitLogic.toggle(v, it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton({ v = 0 }, Modifier.weight(1f)) { Text("Сброс") }
            OutlinedButton({ v = Random.nextInt() }, Modifier.weight(1f)) { Text("Случайное") }
            Button({ v = v.inv() }, Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)) { Text("NOT") }
        }
    }
}