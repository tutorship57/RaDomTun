package com.example.kotlin_project.ui.screen.qrpayment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.kotlin_project.R
import com.example.kotlin_project.ui.components.BottomNavBar
import com.example.kotlin_project.ui.components.CampaignCardMain
import com.example.kotlin_project.ui.components.StatusTab
import com.example.kotlin_project.ui.components.StatusTabBar
import com.example.kotlin_project.ui.components.TopBarWFund
import com.example.kotlin_project.ui.navigation.Screen
import com.example.kotlin_project.ui.theme.Background_color

@Composable
fun QrPaymentPage(navController: NavController, viewModel: QrPaymentViewModel = viewModel()){
    val scrollState = rememberScrollState()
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(modifier =  Modifier.fillMaxWidth()){
                AsyncImage(
                    model = "https://images.viblo.asia/f96109f8-e2b2-4944-88ef-071ce79a50a8.png",
                    contentDescription = "Translated description of what the image contains",
                    modifier = Modifier.size(356.dp)
                )
            }
            Spacer(modifier = Modifier.size(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = { navController.navigate(Screen.FinishFund.name) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4699C2)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = "finished", color = Color.White, fontSize = 18.sp)
                }
            }

        }


    }

}


@Composable
fun QrPaymentPage(viewModel: QrPaymentViewModel = viewModel()){
    val scrollState = rememberScrollState()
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(modifier =  Modifier.fillMaxWidth()){
                AsyncImage(
                    model = "https://images.viblo.asia/f96109f8-e2b2-4944-88ef-071ce79a50a8.png",
                    contentDescription = "Translated description of what the image contains",
                    modifier = Modifier.size(324.dp)
                )
            }
            Spacer(modifier = Modifier.size(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4699C2)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = "finished", color = Color.White, fontSize = 18.sp)
                }
            }

        }


    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun QrPaymentPreview(){
    QrPaymentPage()
}
