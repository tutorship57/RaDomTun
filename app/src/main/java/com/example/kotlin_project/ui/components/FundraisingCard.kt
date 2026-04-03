package com.example.kotlin_project.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.example.kotlin_project.ui.components.StatusBadge

@Composable
fun FundraisingCard(
    title: String,
    owner: String,
    currentAmount: Int,
    targetAmount: Int,
    imageUrl: String, // หรือใช้ Painter
    isFavourite: Boolean,
    onDetailClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)), // สีน้ำเงินเข้มเกือบดำ
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header: Title & Status
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(text = title, color = Color.White, fontWeight = FontWeight.Bold)
                    Text(text = "Owner : $owner", color = Color(0xFF38BDF8), fontSize = 12.sp)
                }
                StatusBadge("Ongoing")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Image
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Progress Bar
            Text(text = "fundraising total", color = Color.Gray, fontSize = 12.sp)
            LinearProgressIndicator(
                progress = currentAmount.toFloat() / targetAmount.toFloat(),
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                color = Color(0xFFD946EF), // สีชมพูอมม่วง
                trackColor = Color.DarkGray
            )
            Text(
                text = "$currentAmount/$targetAmount",
                color = Color.White,
                modifier = Modifier.align(Alignment.End),
                fontSize = 12.sp
            )

            // Actions: Favourite & View Detail
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isFavourite) Icons.Default.Star else Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFF38BDF8)
                )
                Button(
                    onClick = onDetailClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38BDF8)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("view detail", color = Color.White)
                }
            }
        }
    }
}