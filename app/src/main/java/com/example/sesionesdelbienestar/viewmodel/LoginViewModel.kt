package com.example.sesionesdelbienestar.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sesionesdelbienestar.api.ApiClient
import com.example.sesionesdelbienestar.api.LoginRequest
import com.example.sesionesdelbienestar.api.LoginResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class LoginViewModel : ViewModel() {
    sealed class LoginState {
        object Idle : LoginState()
        object Loading : LoginState()
        data class Success(val response: LoginResponse) : LoginState()
        data class Error(val message: String) : LoginState()
    }

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun login(correo: String, contrasena: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val request = LoginRequest(correo, contrasena)
                val response = ApiClient.apiService.login(request)

                _loginState.value = LoginState.Success(response)
            } catch (e : HttpException) {
                _loginState.value = LoginState.Error("Error en el servidor: ${e.code()}")
            } catch (e : IOException) {
                _loginState.value = LoginState.Error("Error de red. Revisa tu conexión a internet.")
            } catch (e : Exception) {
                _loginState.value = LoginState.Error("Ocurrió un error inesperado.")
            }
        }
    }
}