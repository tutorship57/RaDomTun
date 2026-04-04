package com.example.kotlin_project.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin_project.ui.components.BottomNavBar
import com.example.kotlin_project.ui.components.StatusTabBar
import com.example.kotlin_project.ui.components.TopBarWFund
import com.example.kotlin_project.ui.theme.Background_color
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
            StatusTabBar(
                uiState.onStatus,
                onStatusSelected = { newStatus ->
                    viewModel.updateStatus(newStatus)
                    viewModel.fetchCampaigns(newStatus)
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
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