package com.example.kotlin_project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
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
import com.example.kotlin_project.data.model.CampaignWithOwner

@Composable
fun CampaignCardMain(
    campaign: CampaignWithOwner,
    onDetailClick: () -> Unit
){
    val status = campaign.status.label
    val buttonText = when (status) {
        "Ongoing" -> "view detail"
        "Upcoming" -> "view detail"
        "Finished" -> "view detail"
        else -> ""
    }

    val fundingText  = when (status) {
        "Finished" -> "Max"
        else -> "${campaign.current_raised.toInt()} / ${campaign.goal_amount.toInt()}"
    }
    val fundingTextColor = when (status){
        "Finished" -> Color(0xFF9D174D)
        else -> Color.Gray
    }
    Box(modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(12.dp))
        .background(Color(0xFF1A1F26)) // สีกล่องแรก
        .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp) // เว้นระยะห่างระหว่างบรรทัด
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = campaign.title,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                StatusTab(campaign.status.label, selected = true)
            }


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Owner : ${campaign.profiles.username}",
                    color = Color(0xFF3B82F6),
                    fontSize = 14.sp
                )
            }


            AsyncImage(
                model = campaign.image_url, // ใส่ URL ของรูปตรงนี้ได้เลย
                contentDescription = "คำอธิบายรูปภาพ",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop // ตัดรูปให้เต็มกรอบเหมือนเดิม
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "fundraising total", color = Color.Gray, fontSize = 14.sp)
                Text(
                    text = fundingText,
                    color = fundingTextColor,
                    fontSize = 14.sp
                )
            }
            LinearProgressIndicator(
                progress = {

                    if (campaign.goal_amount > 0) {
                        (campaign.current_raised / campaign.goal_amount).toFloat()
                    }
                    else {
                        0f
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .height(12.dp)
                    .clip(RoundedCornerShape(50.dp)),
                color = Color(0xFF9D174D), // สีชมพูเข้มตามรูป
                trackColor = Color(0xFF1F2937), // สีรางของ progress
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // ปุ่มดาว (Icon)
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFF67E8F9), // สีฟ้าสว่าง
                    modifier = Modifier.size(32.dp)
                )


                // ปุ่ม View Detail
                Button(
                    onClick = { onDetailClick() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4699C2)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text(buttonText, color = Color.White, fontSize = 18.sp)
                }
            }

        }


    }
}