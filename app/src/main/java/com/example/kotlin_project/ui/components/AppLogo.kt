package com.example.kotlin_project.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.kotlin_project.R // อย่าลืม import R ของโปรเจกต์ตัวเอง

@Composable
fun WFundLogo(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.ic_w_fund_logo),
        contentDescription = "W-Fund Logo",
        modifier = modifier.size(150.dp),
        colorFilter = ColorFilter.tint(Color.White)
    )
}