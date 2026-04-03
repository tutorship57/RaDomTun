package com.example.kotlin_project.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val id: String,          // UUID จาก Supabase Auth
    val username: String,
    val email: String,
    val role: String = "user" // เช่น "admin" หรือ "user"
)