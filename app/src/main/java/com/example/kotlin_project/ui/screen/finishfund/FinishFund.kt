package com.example.kotlin_project.ui.screen.finishfund

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kotlin_project.R
import com.example.kotlin_project.ui.components.BottomNavBar
import com.example.kotlin_project.ui.components.TopBarWFund
import com.example.kotlin_project.ui.navigation.Screen
import com.example.kotlin_project.ui.theme.Background_color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinishFund(navController: NavController, viewModel: FinishFundViewModel = viewModel()){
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
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Color.Green,
                modifier = Modifier.size(128.dp)

            )
            Spacer(modifier = Modifier.size(16.dp))
            Text(
                text = stringResource(R.string.thank_you_text),
                color = Color.White,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.size(16.dp))
            Button(
                onClick = {  navController.navigate(Screen.Home.name) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4699C2)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(48.dp)
            ) {
                Text(text = "go to home", color = Color.White, fontSize = 18.sp)
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinishFund(viewModel: FinishFundViewModel = viewModel()){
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
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Color.Green,
                modifier = Modifier.size(128.dp)

            )
            Spacer(modifier = Modifier.size(16.dp))
            Text(
                text = stringResource(R.string.thank_you_text),
                color = Color.White,
                fontSize = 32.sp
            )
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun FinishFundPreview(){
    FinishFund()
}