package com.example.kotlin_project.data.repository

import com.example.kotlin_project.data.model.Campaign
import com.example.kotlin_project.data.model.CampaignWithOwner
import com.example.kotlin_project.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class CampaignRepository {
    suspend fun getOngoingCampaigns(userId: String): List<CampaignWithOwner> {
        return withContext(Dispatchers.IO) {
            SupabaseClient.client.postgrest["campaigns"]
                .select( Columns.raw("""
    *,
    profiles (
        username
    )
""".trimIndent())) {
                }
                .decodeList<CampaignWithOwner>()
        }
    }
}