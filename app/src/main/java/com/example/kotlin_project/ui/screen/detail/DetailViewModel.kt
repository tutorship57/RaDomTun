package com.example.kotlin_project.ui.screen.detail

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.kotlin_project.data.model.CampaignWithOwner
import com.example.kotlin_project.data.remote.SupabaseClient
import com.example.kotlin_project.ui.screen.home.HomeState
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(val campaignId: String) : ViewModel() {

    // 1. กำหนด State ต่างๆ
    private val _campaign = MutableStateFlow<CampaignWithOwner?>(null)
    val campaign = _campaign.asStateFlow()

    private val _uiState = MutableStateFlow(HomeState())
    val uiState = _uiState.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    // 2. เรียกโหลดข้อมูลทันทีที่ ViewModel ถูกสร้าง
    init {
        fetchCampaigns(campaignId)
    }

    // 3. ฟังก์ชันดึงข้อมูลจาก Supabase
    fun fetchCampaigns(id: String) {
        viewModelScope.launch {
            try {
                val result = SupabaseClient.client.postgrest["campaigns"]
                    .select(columns = Columns.raw("*, profiles(username)")) {
                        filter { eq("id", id) }
                    }
                    // 2. ใช้ decodeSingleOrNull() เพื่อเอาแค่ตัวเดียว ถ้าไม่เจอก็จะได้ null
                    .decodeSingleOrNull<CampaignWithOwner>()

                Log.d("MY_APP_DEBUG", "Result: $result")
                _campaign.value = result
            } catch (e: Exception) {
                Log.e("MY_APP_DEBUG", "Error", e)
            }
        }
    }

    // 4. Companion Object สำหรับสร้าง Factory (ย้ายมาไว้นอกสุดของ Class)
    companion object {
        fun provideFactory(campaignId: String): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return DetailViewModel(campaignId) as T
            }
        }
    }
}