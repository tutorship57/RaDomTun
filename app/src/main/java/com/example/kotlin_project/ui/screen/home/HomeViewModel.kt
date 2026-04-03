package com.example.kotlin_project.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin_project.data.model.Campaign
import com.example.kotlin_project.data.model.CampaignWithOwner
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import io.github.jan.supabase.postgrest.postgrest
import com.example.kotlin_project.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.query.Columns
class HomeViewModel : ViewModel() {
    // เก็บรายชื่อ Campaign ที่ดึงมาได้
    private val _campaigns = MutableStateFlow<List<CampaignWithOwner>>(emptyList())
    val campaigns = _campaigns.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    init {
        fetchCampaigns()
    }

    fun fetchCampaigns() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // ดึงข้อมูลแบบ Join กับตาราง profiles เพื่อเอาชื่อเจ้าของ
                val result = SupabaseClient.client.postgrest["campaigns"]
                    .select(columns = Columns.raw("*, profiles(username)")) // เพิ่ม ) ตรงนี้
                    .decodeList<CampaignWithOwner>()
                _campaigns.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}