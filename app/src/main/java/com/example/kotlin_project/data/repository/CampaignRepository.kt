package com.example.kotlin_project.data.repository

import com.example.kotlin_project.data.model.Campaign
import com.example.kotlin_project.data.model.CampaignWithOwner
import com.example.kotlin_project.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class CampaignRepository {
    suspend fun getCampaignsByStatus(status: String): List<CampaignWithOwner> {
        return  SupabaseClient.client.postgrest["campaigns"]
            .select(columns = Columns.raw("*, profiles(username)")) {
                filter {
                    eq("status", status)
                }
            }
            .decodeList<CampaignWithOwner>()
    }
}