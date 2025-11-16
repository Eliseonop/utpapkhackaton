package com.utp.hackaton.core.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utp.hackaton.core.login.usecases.LoginUseCase
import com.utp.hackaton.data.db.entity.UsuarioEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _usuario = MutableStateFlow<UsuarioEntity?>(null)
    val usuario: StateFlow<UsuarioEntity?> get() = _usuario

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> get() = _error

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val user = loginUseCase(email, password)
                _usuario.value = user
            } catch (e: Exception) {
                val errorMsg = when (e) {
                    is retrofit2.HttpException -> {
                        val body = e.response()?.errorBody()?.string()
                        val clean = Regex("\"message\":\\s*\\[\"(.*?)\"")
                            .find(body ?: "")?.groupValues?.get(1)

                        clean ?: "Error desconocido"
                    }

                    else -> e.message ?: "Error desconocido"
                }

                _error.value = errorMsg
            }

        }
    }
}
