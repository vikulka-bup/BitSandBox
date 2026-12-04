package com.example.bitsandbox

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Display(
    v: Int,
    label: String = "",
    color: Color = MaterialTheme.colorScheme.primary
) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            if (label.isNotEmpty()) Text(label, color = Color.White.copy(0.7f), fontSize = 12.sp)
            Row(verticalAlignment = Alignment.Bottom) {
                Text("DEC ", color = Color.White.copy(0.6f), fontFamily = FontFamily.Monospace)
                Text(v.toUInt().toString(), color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                Spacer(Modifier.weight(1f))
                Text(BitLogic.hex(v), color = Color.White.copy(0.9f), fontFamily = FontFamily.Monospace)
            }
            Text(BitLogic.bin(v), color = Color.White.copy(0.85f), fontSize = 12.sp, fontFamily = FontFamily.Monospace)
        }
    }
}