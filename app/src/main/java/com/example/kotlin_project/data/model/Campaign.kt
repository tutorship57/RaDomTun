package com.example.kotlin_project.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class CampaignStatus(val label:String) {
    ONGOING("Ongoing"),
    SOON("Soon"),
    FINISHED("Finished")
}

@Serializable
data class Campaign(
    val id: String,
    val title: String,
    val image_url: String,
    val current_raised: Double,
    val goal_amount: Double,
    val owner_id: String,
    val status : CampaignStatus
) {
    val progress: Float
        get() = if (goal_amount > 0) (current_raised / goal_amount).toFloat() else 0f
}

@Serializable
data class CampaignWithOwner(
    val id: String,
    val title: String,
    val image_url: String,
    val current_raised: Double,
    val goal_amount: Double,
    val owner_id: String,
    val status : CampaignStatus,

    val profiles: OwnerName
) {
    val progress: Float
        get() = if (goal_amount > 0) (current_raised / goal_amount).toFloat() else 0f
}

@Serializable
data class OwnerName(
    val username: String
)

