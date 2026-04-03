package com.example.kotlin_project.data.repository

import com.example.kotlin_project.data.model.UserProfile
import com.example.kotlin_project.data.remote.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthRepository {

    suspend fun login(email: String, pass: String) {
        withContext(Dispatchers.IO) {
            SupabaseClient.client.auth.signInWith(Email) {
                this.email = email
                this.password = pass
            }
        }
    }

    suspend fun register(email: String, pass: String, username: String) {
        withContext(Dispatchers.IO) {
            // 1. สร้าง User ในระบบ Authentication
            val userResponse = SupabaseClient.client.auth.signUpWith(Email) {
                this.email = email
                this.password = pass
            }

            // 2. ถ้าสมัครสำเร็จ และได้ User ID มา ให้บันทึกลงตาราง profiles ต่อ
            userResponse?.id?.let { userId ->
                val profile = UserProfile(
                    id = userId,
                    username = username,
                    email = email,
                    role = "user" // ค่าเริ่มต้น
                )

                SupabaseClient.client.postgrest["profiles"].insert(profile)
            }
        }
    }

    suspend fun logout() {
        withContext(Dispatchers.IO) {
            SupabaseClient.client.auth.signOut()
        }
    }
}