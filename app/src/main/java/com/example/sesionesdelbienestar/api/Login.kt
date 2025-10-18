package com.example.sesionesdelbienestar.api

data class LoginRequest(
    val correo: String,
    val contrasena: String
)

data class LoginResponse(
    val token: String
)