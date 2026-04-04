package com.example.kotlin_project.ui.screens

import android.media.Image
import coil.compose.AsyncImage // อย่าลืม import ตัวนี้
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin_project.ui.components.BottomNavBar
import com.example.kotlin_project.ui.components.StatusTab
import com.example.kotlin_project.ui.components.StatusTabBar
import com.example.kotlin_project.ui.components.TopBarWFund
import com.example.kotlin_project.ui.components.WFundLogo
import com.example.kotlin_project.ui.theme.Background_color
import androidx.compose.material3.R
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kotlin_project.ui.components.CampaignCardMain
import com.example.kotlin_project.ui.navigation.Screen
import com.example.kotlin_project.ui.screen.home.HomeViewModel

@Composable
fun HomePage(navController: NavController, viewModel: HomeViewModel = viewModel()){
    val campaigns by viewModel.campaigns.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val scrollState = rememberScrollState()
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
        ,
        topBar = {
            TopBarWFund()
        },
        bottomBar = {
            BottomNavBar()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Background_color)
                .verticalScroll(scrollState)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            StatusTabBar()
            Spacer(modifier = Modifier.height(20.dp)) // เพิ่มช่องว่างระหว่างกล่อง
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1A1F26)) // กล่องในสีฟ้าอ่อน
                    .padding(16.dp)         // ระยะห่างจากขอบกล่องในถึงตัวหนังสือ
            ) {
            Text(
                text = "FundRaising",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            }
            Spacer(modifier = Modifier.height(20.dp)) // เพิ่มช่องว่างระหว่างกล่อง

            Box(modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF1A1F26)) // สีกล่องแรก
                .padding(16.dp)
            ) {

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp) // เว้นระยะห่างระหว่างบรรทัด
                ) {
                    // --- บรรทัดที่ 1 ---
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Chuai Gu Duay",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        StatusTab(text = "Ongoing", selected = true)
                    }


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Owner : MuKrajok Ngao",
                            color = Color(0xFF3B82F6),
                            fontSize = 14.sp
                        )
                    }


                    AsyncImage(
                                model = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcThlI35IBhSxc9Lwgjw89_81C0cBxb0F7ODdQ&s", // ใส่ URL ของรูปตรงนี้ได้เลย
                                contentDescription = "คำอธิบายรูปภาพ",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop // ตัดรูปให้เต็มกรอบเหมือนเดิม
                    )
                    // fundraising total และ 200/500
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "fundraising total", color = Color.Gray, fontSize = 14.sp)
                        Text(text = "200/500", color = Color.Gray, fontSize = 14.sp)
                    }
                    LinearProgressIndicator(
                        progress = {
                            0.4f // 200/500 = 0.4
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
                            onClick = {  navController.navigate(Screen.Detail.name) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4699C2)),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text(text = "view detail", color = Color.White, fontSize = 18.sp)
                        }
                    }

                    // อยากเพิ่มอะไรต่อข้างล่าง ก็ใส่ Row หรือ Text ต่อลงมาได้เลยใน Column นี้
                }


            }
            Spacer(modifier = Modifier.height(10.dp)) // เพิ่มช่องว่างระหว่างกล่อง
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.padding(20.dp))
            } else {
                campaigns.forEach { campaign ->
                    CampaignCardMain(
                        campaign = campaign,
                        onDetailClick = { navController.navigate("${Screen.Detail.name}/${campaign.id}") }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            if (uiState.errorMessage != null) {
                Text(
                    text = uiState.errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

        }





    }
}

//@Preview(showBackground = true)
//@Composable
//fun HomePagePreview(){
//    HomePage()
//}