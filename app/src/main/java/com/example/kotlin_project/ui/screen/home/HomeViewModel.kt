package com.example.kotlin_project.ui.screen.home
import android.util.Log // อย่าลืม import ตัวนี้
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin_project.data.model.Campaign
import com.example.kotlin_project.data.model.CampaignWithOwner
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import io.github.jan.supabase.postgrest.postgrest
import com.example.kotlin_project.data.remote.SupabaseClient
import com.example.kotlin_project.ui.screen.auth.AuthState
import io.github.jan.supabase.postgrest.query.Columns
class HomeViewModel : ViewModel() {
    private val _campaigns = MutableStateFlow<List<CampaignWithOwner>>(emptyList())
    private val _uiState = MutableStateFlow(HomeState())
    val campaigns = _campaigns.asStateFlow()
    val uiState = _uiState.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()
    init {
        fetchCampaigns()
    }

    fun fetchCampaigns() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val result = SupabaseClient.client.postgrest["campaigns"]
                    .select(columns = Columns.raw("*, profiles(username)")) // เพิ่ม
                    .decodeList<CampaignWithOwner>()
                Log.d("MY_APP_DEBUG", "Result: $result") // ใช้ Log.d แทน print
                _campaigns.value = result
            } catch (e: Exception) {
                Log.e("MY_APP_DEBUG", "Error fetching campaigns", e)
                e.printStackTrace()
                _uiState.value = _uiState.value.copy(errorMessage = e.message)
            } finally {
                _isLoading.value = false
            }
        }
    }
}