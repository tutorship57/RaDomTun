package com.example.kotlin_project.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin_project.data.model.Campaign

@Composable
fun CampaignCard(
    campaign: Campaign,
    onDetailClick: () -> Unit
){
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Status Tag
            Badge { Text(campaign.status.label) }

            Spacer(modifier = Modifier.height(8.dp))

            // Image Placeholder (ในใช้งานจริงใช้ Coil หรือ Glide)
            Surface(
                modifier = Modifier.fillMaxWidth().height(150.dp),
                color = MaterialTheme.colorScheme.secondaryContainer
            ) { /* Image implementation here */ }

            Spacer(modifier = Modifier.height(12.dp))

            // Progress Bar
            LinearProgressIndicator(
            progress = { campaign.progress },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = ProgressIndicatorDefaults.linearTrackColor,
            strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )

            // Raised / Goal Info
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Raised: $${campaign.current_raised}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Goal: $${campaign.goal_amount}", style = MaterialTheme.typography.bodyMedium)
            }

            // Detail Button
            Button(
                onClick = onDetailClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Detail")
            }
        }
    }
}