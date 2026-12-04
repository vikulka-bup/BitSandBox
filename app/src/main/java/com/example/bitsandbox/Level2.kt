package com.example.bitsandbox

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.random.Random

@Composable
fun Level2() {
    var v by remember { mutableStateOf(0) }
    var input by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Display(v)
        Grid(v) { v = BitLogic.toggle(v, it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton({ v = v shl 1 }, Modifier.weight(1f)) { Text("<<") }
            OutlinedButton({ v = v shr 1 }, Modifier.weight(1f)) { Text(">>") }
            OutlinedButton({ v = v ushr 1 }, Modifier.weight(1f)) { Text(">>>") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton({ v = 0 }, Modifier.weight(1f)) { Text("Сброс") }
            OutlinedButton({ v = Random.nextInt() }, Modifier.weight(1f)) { Text("Random") }
            Button({ v = v.inv() }, Modifier.weight(1f)) { Text("NOT") }
        }
        OutlinedTextField(input, { input = it.filter(Char::isDigit).take(10) }, label = { Text("Число (DEC)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), singleLine = true)
        Button({ input.toUIntOrNull()?.let { v = it.toInt() } }, Modifier.fillMaxWidth()) { Text("Показать биты") }
    }
}