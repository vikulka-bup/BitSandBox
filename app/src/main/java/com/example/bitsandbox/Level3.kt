package com.example.bitsandbox

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.bitsandbox.ui.theme.GreenDark

@Composable
fun Level3() {
    var a by remember { mutableIntStateOf(0) }
    var b by remember { mutableIntStateOf(0) }
    var op by remember { mutableStateOf("AND") }
    val res = when (op) { "AND" -> a and b; "OR" -> a or b; else -> a xor b }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Display(a, "A", MaterialTheme.colorScheme.primary)
        Grid(a) { a = BitLogic.toggle(a, it) }


        Display(b, "B", GreenDark)
        Grid(b, GreenDark) { b = BitLogic.toggle(b, it) }

        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            listOf("AND", "OR", "XOR").forEachIndexed { i, o ->
                SegmentedButton(op == o, { op = o }, shape = SegmentedButtonDefaults.itemShape(i, 3)) { Text(o) }
            }
        }

        Display(res, "A $op B", MaterialTheme.colorScheme.secondary)
        Grid(res, MaterialTheme.colorScheme.secondary, clickable = false)
    }
}