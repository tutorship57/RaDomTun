package com.example.kotlin_project.ui.screen.auth

data class AuthState(
    val isLoginMode: Boolean = true,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)