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
import kotlinx.coroutines.flow.update
import com.example.kotlin_project.data.repository.CampaignRepository

class HomeViewModel : ViewModel() {
    private val _campaigns = MutableStateFlow<List<CampaignWithOwner>>(emptyList())
    private val _uiState = MutableStateFlow(HomeState())
    val campaigns = _campaigns.asStateFlow()
    val uiState = _uiState.asStateFlow()
    val campaignRepo = CampaignRepository()
    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()
    init {
        fetchCampaigns(_uiState.value.onStatus)
    }
    fun fetchCampaigns(status: String) {
        viewModelScope.launch {
            _campaigns.value = emptyList()
            _isLoading.value = true
            try {
                val result = campaignRepo.getCampaignsByStatus(status)
                Log.d("MY_APP_DEBUG", "Result: $result")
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
    fun updateStatus(newStatus: String) {
        _uiState.update { currentState ->
            currentState.copy(onStatus = newStatus)
        }
    }
}