package com.example.kotlin_project.ui.screen.splash


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin_project.R
import kotlinx.coroutines.delay
import com.example.kotlin_project.ui.components.WFundLogo
import com.example.kotlin_project.ui.screens.HomePage
import com.example.kotlin_project.ui.theme.Background_color

@Composable
fun SplashScreen(
    onTimeout: () -> Unit
) {
    // หน่วงเวลา 2 วินาทีแล้วค่อยเปลี่ยนหน้า (เช่น ไปหน้า Login)
    LaunchedEffect(Unit) {
        delay(2000)
        onTimeout()
    }
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Background_color)
                .padding(innerPadding), // สีน้ำเงินเข้มตามรูป (Deep Navy)
            contentAlignment = Alignment.Center
        ) {
            SplashContent()
        }
    }

}

@Composable
private fun SplashContent() {
    // ส่วนแสดง Logo และชื่อแอป W-FUND
    // สมมติว่าคุณเซฟรูปโลโก้ไว้ใน res/drawable/ic_w_fund_logo
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        WFundLogo() // เรียกใช้ Component ที่แยกออกมา
    }
}

@Preview(showBackground = true)
@Composable
fun HomePagePreview(){
    SplashScreen({})
}