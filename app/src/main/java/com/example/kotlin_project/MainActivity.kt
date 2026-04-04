package com.example.kotlin_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.kotlin_project.ui.theme.KotlinProjectTheme
import com.example.kotlin_project.ui.screen.auth.LoginRegisterScreen
//import com.example.kotlin_project.ui.screen.home.HomeScreen
import com.example.kotlin_project.ui.screen.splash.SplashScreen
import com.example.kotlin_project.ui.screen.splash.SplashViewModel
import com.example.kotlin_project.ui.screens.HomePage
import com.example.kotlin_project.ui.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProjectTheme(darkTheme = true) {
                // เรียกใช้ตัวคุมเส้นทางที่เราสร้างไว้ข้างบน
                AppNavigation()
            }
        }
    }
}
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            KotlinProjectTheme(darkTheme = true) {
//                val navController = rememberNavController()
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Box(modifier = Modifier.padding(innerPadding)) {
//
//                        val viewModel: SplashViewModel = viewModel()
//                        val isLoggedIn by viewModel.isUserLoggedIn.collectAsState()
//                        if (isLoggedIn == null) {
//
//                            SplashScreen({}) // แสดงโลโก้ W-Fund
//                        } else if (isLoggedIn == true) {
//                            HomePage()   // หน้าหลัก (ถ้า Login แล้ว)
//                        } else {
//                            LoginRegisterScreen(onAuthSuccess = {
//                                println("Auth Successful!")
//                                viewModel.checkSession()
//                            }) // หน้า Login
//                        }
//
//
//
//                    }
//                }
//            }
//        }
//    }
//}
