package com.example.kotlin_project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit = {}
) {
    val backgroundColor = if (selected) Color(0xFF334155) else Color.Transparent
    val contentColor = if (selected) Color.White else Color.Gray
    val borderColor = if (selected) Color.Transparent else Color.Gray

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(CircleShape)
            .background(backgroundColor)
            .border(1.dp, borderColor, CircleShape)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        // วงกลมเล็กๆ ข้างหน้าชื่อสถานะ
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(if (text == "Ongoing") Color(0xFF2DD4BF) else Color.Gray)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, color = contentColor, fontSize = 14.sp)
    }
}