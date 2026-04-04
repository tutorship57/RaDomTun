package com.example.kotlin_project.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlin_project.ui.screen.auth.LoginRegisterScreen
import com.example.kotlin_project.ui.screen.detail.DetailScreen
import com.example.kotlin_project.ui.screen.detail.DetailViewModel
import com.example.kotlin_project.ui.screen.finishfund.FinishFund
import com.example.kotlin_project.ui.screen.qrpayment.QrPaymentPage
import com.example.kotlin_project.ui.screen.splash.SplashScreen
import com.example.kotlin_project.ui.screen.splash.SplashViewModel
import com.example.kotlin_project.ui.screens.HomePage

enum class Screen {
    Splash,
    Login,
    Home,
    Detail,
    Payment,
    FinishFund
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val splashViewModel: SplashViewModel = viewModel()
    val isLoggedIn by splashViewModel.isUserLoggedIn.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.name // เริ่มที่หน้า Splash เสมอ
    ) {
        // --- หน้า Splash ---
        composable(Screen.Splash.name) {
            SplashScreen(onTimeout = {
                // พอโหลดเสร็จ ให้เช็กว่า Login หรือยัง
                if (isLoggedIn == true) {
                    navController.navigate(Screen.Home.name) {
                        popUpTo(Screen.Splash.name) { inclusive = true } // ลบหน้า Splash ทิ้งไปเลยไม่ให้กดกลับมาได้
                    }
                } else {
                    navController.navigate(Screen.Login.name) {
                        popUpTo(Screen.Splash.name) { inclusive = true }
                    }
                }
            })
        }

        // --- หน้า Login ---
        composable(Screen.Login.name) {
            LoginRegisterScreen(onAuthSuccess = {

                navController.navigate(Screen.Home.name) {
                    popUpTo(Screen.Login.name) { inclusive = true }
                }
            })
        }

        // --- หน้า Home ---
        composable(Screen.Home.name) {
            HomePage(navController = navController)
        }

        // --- หน้า Detail ---


        composable("${Screen.Detail.name}/{campaignId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("campaignId") ?: ""

            // สร้าง ViewModel พร้อมส่ง ID เข้าไปโดยใช้ Factory
            val viewModel: DetailViewModel = viewModel(
                factory = DetailViewModel.provideFactory(id)
            )

            DetailScreen(navController = navController, viewModel = viewModel)
        }

//        composable(Screen.Detail.name) {
//            DetailScreen(navController = navController)
//        }

        composable(Screen.Payment.name) {
            QrPaymentPage(navController = navController)
        }
        composable(Screen.FinishFund.name) {
            FinishFund(navController = navController)
        }
    }
}