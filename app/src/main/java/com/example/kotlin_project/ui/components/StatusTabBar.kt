package com.example.kotlin_project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StatusTabBar(
){
    Row(
        modifier = Modifier.fillMaxWidth()
        ,
        verticalAlignment = Alignment.CenterVertically
        ,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Column ที่ 1
        Column(
            modifier = Modifier.weight(1f)
        ) {
            StatusTab("Ongoing",selected = true, onClick = {})

        }
        // Column ที่ 2
        Column(
            modifier = Modifier.weight(1f)
        ) {
            StatusTab("Upcoming",selected = true, onClick = {})
        }
        // Column ที่ 3
        Column(
            modifier = Modifier.weight(1f)
        ) {
            StatusTab("Finished",selected = true, onClick = {})
        }
    }



}