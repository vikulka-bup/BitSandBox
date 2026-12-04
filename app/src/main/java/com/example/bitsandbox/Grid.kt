package com.example.bitsandbox

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitsandbox.ui.theme.BitOff
import com.example.bitsandbox.ui.theme.BitOffText

@Composable
fun Grid(
    v: Int,
    color: Color = MaterialTheme.colorScheme.primary,
    clickable: Boolean = true,
    onClick: (Int) -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        for (row in 0 until 4) {
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                for (col in 0 until 8) {
                    val i = (3 - row) * 8 + (7 - col)
                    val on = BitLogic.bit(v, i) == 1

                    Box(
                        Modifier.weight(1f).aspectRatio(1f).background(
                            if (on) color else BitOff,
                            RoundedCornerShape(6.dp)
                        ).then(if (clickable) Modifier.clickable { onClick(i) } else Modifier),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${BitLogic.bit(v, i)}",
                            color = if (on) Color.White else BitOffText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}