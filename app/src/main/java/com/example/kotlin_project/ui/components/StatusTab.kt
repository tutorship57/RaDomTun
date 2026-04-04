package com.example.kotlin_project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusTab(
    text: String,
    selected: Boolean,
    onClick: () -> Unit = {}
){
    fun colorSelected(): Color{
        if (selected && (text == "Ongoing")) {
            return Color(0xFF63D3B2)//Green
        }
        if (selected && (text == "Upcoming")) {
            return Color(0xFF60A5FA)//Blue
        }
        if (selected && (text == "Finished")) {
            return Color(0xFFEB4335)//Red
        }
        return Color(0xFF9CA3AF)
    }
    val backgroundColor = if (selected) Color(0xFF334155) else Color.Transparent
    val contentColor = if (selected) Color.White else Color.Gray
    val borderColor = if (selected) Color.Transparent else Color.Gray
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp)) // ทำขอบนอกให้มนเป็นทรง Capsule
            .background(Color(0xFF1A1F26))    // สีพื้นหลังเข้มๆ ตามรูป
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp), // เว้นระยะข้างในกล่อง
        verticalAlignment = Alignment.CenterVertically, // จัดให้จุดกับตัวหนังสือตรงกันในแนวระนาบ
        horizontalArrangement = Arrangement.spacedBy(8.dp) // ระยะห่างระหว่างจุดกับตัวหนังสือ

    ) {

        // 🟢 ส่วนที่เป็นจุดวงกลม
        Box(
            modifier = Modifier
                .size(12.dp)                // กำหนดขนาดจุด
                .clip(CircleShape)          // ตัดให้เป็นวงกลม
                .background(colorSelected()) // สีเขียวมิ้นต์ตามรูป
        )

        // 📝 ส่วนที่เป็นข้อความ
        Text(
            text = text,
            color = colorSelected(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }

}