package com.example.kotlin_project.ui.screen.auth

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlin_project.ui.theme.Background_color

@Composable
fun LoginRegisterScreen(
    viewModel: AuthViewModel = viewModel(),
    onAuthSuccess: () -> Unit
) {
    // สังเกตการณ์ State จาก ViewModel
    val uiState by viewModel.uiState.collectAsState()
    val isLoginSuccess by viewModel.isLoginSuccess.collectAsState()

    // State สำหรับเก็บค่าใน TextField (Local UI State)
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }

    LaunchedEffect(isLoginSuccess) {
        if (isLoginSuccess) {
            onAuthSuccess()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background // จะดึงสีจาก Theme ที่ตั้งไว้มาใช้
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = if (uiState.isLoginMode) "ยินดีต้อนรับกลับมา" else "สร้างบัญชีใหม่",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (uiState.isLoginMode) "เข้าสู่ระบบเพื่อเริ่มระดมทุน" else "กรอกข้อมูลเพื่อลงทะเบียน",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            // --- ช่องกรอกข้อมูล (Fields) ---

            // แสดงช่อง Username เฉพาะตอน Register เท่านั้น (ใช้ Animation ช่วยให้ดูดี)
            AnimatedVisibility(visible = !uiState.isLoginMode) {
                Column {
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true
            )

            // แสดงข้อความ Error ถ้ามี
            if (uiState.errorMessage != null) {
                Text(
                    text = uiState.errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- ปุ่มกด (Buttons) ---

            Button(
                onClick = {
                    viewModel.handleAuth(email, password, username)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                enabled = !uiState.isLoading,
                shape = MaterialTheme.shapes.medium
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(text = if (uiState.isLoginMode) "Login" else "Register")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ปุ่มสลับโหมด Login / Register
            TextButton(onClick = { viewModel.toggleMode() }) {
                Text(
                    text = if (uiState.isLoginMode)
                        "ยังไม่มีบัญชี? สมัครสมาชิกที่นี่"
                    else
                        "มีบัญชีอยู่แล้ว? เข้าสู่ระบบ"
                )
            }
        }
    }
}