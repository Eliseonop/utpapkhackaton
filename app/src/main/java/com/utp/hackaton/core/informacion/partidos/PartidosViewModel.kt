package com.utp.hackaton.core.informacion.partidos

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utp.hackaton.data.api.ServiceManager
import com.utp.hackaton.data.db.entity.PartidoEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PartidoUi(
    val partido: String,
    val candidatoFavorito: String,
    val ideologia: String,
    val propuestas: List<String>,
    val logoFile: String
)

@HiltViewModel
class PartidosViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val serviceManager: ServiceManager
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _partidos = MutableStateFlow<List<PartidoUi>>(emptyList())
    val partidos: StateFlow<List<PartidoUi>> = _partidos.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        fetchPartidos()
    }

    private fun fetchPartidos() {
        viewModelScope.launch(Dispatchers.IO) {
            _isLoading.value = true
            try {
                val data = serviceManager.fetchPartidos() // ← NUEVO ENDPOINT que agregaste

                val uiList = data.map {
                    PartidoUi(
                        partido = it.partido,
                        candidatoFavorito = it.candidato_favorito,
                        ideologia = it.ideologia,
                        propuestas = it.propuestas_principales,
                        logoFile = "logos/${it.logo}"
                    )
                }

                _partidos.value = uiList
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateSearch(query: String) {
        _searchQuery.value = query

        val current = _partidos.value

        _partidos.value = if (query.isBlank()) {
            current
        } else {
            current.filter { it.partido.contains(query, ignoreCase = true) }
        }
    }
}
