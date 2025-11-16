package com.utp.hackaton.core.login.usecases


import android.util.Log
import com.utp.hackaton.data.api.ServiceApi
import com.utp.hackaton.data.api.models.LoginRequest
import com.utp.hackaton.data.db.dao.UsuarioDao
import com.utp.hackaton.data.db.entity.UsuarioEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoginUseCase @Inject constructor(
    private val usuarioDao: UsuarioDao,
    private val api: ServiceApi,

    ) {
    suspend operator fun invoke(email: String, password: String): UsuarioEntity {
        Log.d("ServiceManager", "login: $email, $password")
        val response = api.login(LoginRequest(email, password))
        Log.d("ServiceManager", "login: $response")
        val entity = response.usuario.toEntity()
        usuarioDao.insert(entity)
        return entity
    }
}
