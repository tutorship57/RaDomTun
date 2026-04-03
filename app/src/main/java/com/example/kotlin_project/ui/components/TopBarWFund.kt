package com.example.kotlin_project.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarWFund() {
    TopAppBar(
        title = {
            Text(
                text = "WE-FUND",
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
//                letterSpacing = 2.sp
            )
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color(0xFF38BDF8)
        )
    )
}