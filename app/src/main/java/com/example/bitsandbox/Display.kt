package com.example.bitsandbox

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.bitsandbox.BitLogic
import com.example.bitsandbox.ui.theme.BitSmallTextStyle
import com.example.bitsandbox.ui.theme.BitTextStyle

@Composable
fun Display(
    v: Int,
    label: String = "",
    color: Color = MaterialTheme.colorScheme.primary
) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            if (label.isNotEmpty()) {
                Text(label, color = Color.White.copy(0.7f), style = BitSmallTextStyle)
            }
            Row(verticalAlignment = Alignment.Bottom) {
                Text("DEC ", color = Color.White.copy(0.6f), style = BitSmallTextStyle)

                Text(v.toUInt().toString(), color = Color.White, style = BitTextStyle)

                Spacer(Modifier.weight(1f))
                Text(BitLogic.hex(v), color = Color.White.copy(0.9f), style = BitSmallTextStyle)
            }
            Text(BitLogic.bin(v), color = Color.White.copy(0.85f), style = BitSmallTextStyle)
        }
    }
}