package com.example.kotlin_project.data.remote

import com.example.kotlin_project.BuildConfig
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
object SupabaseClient {
    // ใส่ URL และ API Key จาก Supabase Project Settings
   

    private const val SUPABASE_URL = BuildConfig.SUPABASE_URL
    private const val SUPABASE_KEY = BuildConfig.SUPABASE_KEY

    init {
        println("Supabase URL is: $SUPABASE_URL") // เช็กว่า URL หลุดมาจริงไหม
        println("Supabase URL is: $SUPABASE_KEY") // เช็กว่า URL หลุดมาจริงไหม
    }
    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Postgrest) // สำหรับ Database
        install(Auth)      // สำหรับ Login
    }
}