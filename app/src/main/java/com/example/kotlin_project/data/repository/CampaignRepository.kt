package com.example.kotlin_project.data.repository

import com.example.kotlin_project.data.model.Campaign
import com.example.kotlin_project.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class CampaignRepository {
    suspend fun getCampaigns(): List<Campaign> {
        return withContext(Dispatchers.IO) {
            // ดึงข้อมูลจากตารางชื่อ "campaigns"
            SupabaseClient.client.postgrest["campaigns"]
                .select()
                .decodeList<Campaign>()
        }
    }
}