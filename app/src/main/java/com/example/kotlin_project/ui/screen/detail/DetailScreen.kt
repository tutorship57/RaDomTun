package com.example.kotlin_project.ui.screen.detail
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue // ต้องมีตัวนี้เพื่อให้ใช้ keyword 'by' ได้
import androidx.compose.runtime.setValue // ต้องมีตัวนี้ถ้าคุณใช้ var และมีการเปลี่ยนค่า
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.kotlin_project.data.model.CampaignWithOwner
import com.example.kotlin_project.ui.components.BottomNavBar
import com.example.kotlin_project.ui.components.CampaignCardMain
import com.example.kotlin_project.ui.components.StatusTab
import com.example.kotlin_project.ui.components.StatusTabBar
import com.example.kotlin_project.ui.components.TopBarWFund
import com.example.kotlin_project.ui.navigation.Screen
import com.example.kotlin_project.ui.theme.Background_color

@Composable
fun DetailScreen(navController: NavController){
    val scrollState = rememberScrollState()
    val dataInput by remember { mutableStateOf(0) }
    val displayName by remember { mutableStateOf("") }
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .clickable {
                            navController.popBackStack()
                        },
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowLeft,
                        contentDescription = "back to home page",
                        tint = Color(0xFF67E8F9), // สีฟ้าสว่าง
                        modifier = Modifier.size(32.dp)
                    )
                    Text(
                        text = "Chuai Gu Duay",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

            }
            Spacer(modifier = Modifier.height(10.dp)) // เพิ่มช่องว่างระหว่างกล่อง




            AsyncImage(
                model = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcThlI35IBhSxc9Lwgjw89_81C0cBxb0F7ODdQ&s", // ใส่ URL ของรูปตรงนี้ได้เลย
                contentDescription = "คำอธิบายรูปภาพ",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop // ตัดรูปให้เต็มกรอบเหมือนเดิม
            )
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
                Button(
                    onClick = { navController.navigate(Screen.Payment.name) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3FC54D)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "donate now", color = Color.White, fontSize = 18.sp)
                }
            }

        }

    }
}


@Composable
fun DetailScreen(navController: NavController, viewModel: DetailViewModel) {
    val scrollState = rememberScrollState()
    // 1. ดึงข้อมูลจาก ViewModel
    val campaign by viewModel.campaign.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopBarWFund() },
        bottomBar = { BottomNavBar() }
    ) { innerPadding ->
        // 2. เช็คสถานะการโหลด
        if (campaign == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF67E8F9))
            }
        } else {
            // 3. ข้อมูลมาแล้ว (Smart Cast เป็น CampaignWithOwner เรียบร้อย)
            val item = campaign!! // ใช้ชื่อ item สั้นๆ จะได้ไม่งง

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(Background_color)
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // ส่วนของปุ่ม Back และ Title
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.popBackStack() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowLeft,
                        contentDescription = "back",
                        tint = Color(0xFF67E8F9),
                        modifier = Modifier.size(32.dp)
                    )
                    Text(
                        text = item.title, // ใช้ข้อมูลจาก DB
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // รูปภาพแคมเปญ
                AsyncImage(
                    model = item.image_url, // ใช้ข้อมูลจาก DB
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                // บรรทัด Title และ Status
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.title,
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    StatusTab(text = item.status.label, selected = true)
                }

                // เจ้าของแคมเปญ
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Owner : ${item.profiles.username}", // ใช้ข้อมูลจาก DB
                        color = Color(0xFF3B82F6),
                        fontSize = 14.sp
                    )
                }

                // ตัวเลขยอดเงิน
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "fundraising total", color = Color.Gray, fontSize = 14.sp)
                    Text(
                        text = "${item.current_raised.toInt()} / ${item.goal_amount.toInt()}",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }

                // Progress Bar
                LinearProgressIndicator(
                    progress = { item.progress }, // ใช้คำนวณจาก Model ที่เราทำไว้
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .height(12.dp)
                        .clip(RoundedCornerShape(50.dp)),
                    color = Color(0xFF9D174D),
                    trackColor = Color(0xFF1F2937),
                    strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
                )

                // ปุ่ม Donate
                Row(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                    Button(
                        onClick = { navController.navigate(Screen.Payment.name) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3FC54D)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        Text(text = "donate now", color = Color.White, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun DetailScreenPreview(){
//    DetailScreen()
//}