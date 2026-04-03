package com.example.kotlin_project.ui.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin_project.data.remote.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    private val _isUserLoggedIn = MutableStateFlow<Boolean?>(null)
    val isUserLoggedIn = _isUserLoggedIn.asStateFlow()

    init {
        initialCheck()
    }

    private fun initialCheck() {
        viewModelScope.launch {
            // 1. หน่วงเวลา 2 วินาทีให้คนดู Logo
            delay(2000)

            // 2. บังคับให้เป็น false ทันที (ไม่ต้องไปถาม Supabase เพราะยังต่อไม่ได้)
            // เมื่อค่าเปลี่ยนเป็น false -> MainActivity จะพาไปหน้า LoginRegisterScreen เอง
            _isUserLoggedIn.value = false
        }
    }

    // ฟังก์ชันนี้เก็บไว้ก่อน ไว้ใช้ตอนเชื่อม Supabase ได้แล้ว
    fun checkSession() {
        viewModelScope.launch {
            // บังคับเป็น true หรือ false ตามต้องการเพื่อเทสการเปลี่ยนหน้า
            _isUserLoggedIn.value = true // สมมติว่า Login สำเร็จ
        }
    }
}