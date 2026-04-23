package com.ucb.primerproyecto.portafolio.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.primerproyecto.firebase.getToken
import com.ucb.primerproyecto.portafolio.domain.repository.RemoteConfigRepository
import com.ucb.primerproyecto.portafolio.domain.usecase.GetPortafolioUseCase
import com.ucb.primerproyecto.portafolio.domain.usecase.SyncPortafolioUseCase
import com.ucb.primerproyecto.portafolio.presentation.state.PortafolioEffect
import com.ucb.primerproyecto.portafolio.presentation.state.PortafolioEvent
import com.ucb.primerproyecto.portafolio.presentation.state.PortafolioUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class PortafolioViewModel(
    private val getPortfolioUseCase: GetPortafolioUseCase,
    private val syncPortafolioUseCase: SyncPortafolioUseCase,
    private val remoteConfigRepository: RemoteConfigRepository
) : ViewModel() {

    var state by mutableStateOf(PortafolioUiState())
        private set

    // 🔥 EFFECTS (eventos de una sola vez)
    private val _effect = MutableSharedFlow<PortafolioEffect>()
    val effect = _effect.asSharedFlow()

    init {
        // 1. Cargar datos locales inmediatamente
        observeLocalPortfolio()
        
        // 2. Cargar configuración remota (sin bloquear la UI)
        loadRemoteConfig()
        
        // 3. Otros procesos
        fetchFcmToken()
        startSyncTimer()
    }

    // 📊 OBSERVAR DATOS LOCALES (ROOM)
    private fun observeLocalPortfolio() {
        // No ponemos isLoading = true aquí para permitir que el botón de "Agregar" aparezca rápido
        // si la DB local está vacía.
        viewModelScope.launch {
            getPortfolioUseCase().collect { list ->
                val total = list.sumOf { it.amount }
                if (!state.isMaintenance) {
                    state = state.copy(
                        deposits = list,
                        totalBalance = total,
                        isLoading = false
                    )
                }
            }
        }
    }

    // 🚀 CARGAR CONFIGURACIÓN REMOTA
    private fun loadRemoteConfig() {
        remoteConfigRepository.fetchConfig { success ->
            val isMaintenance = remoteConfigRepository.isMaintenanceMode()
            val depositsEnabled = remoteConfigRepository.isDepositEnabled()

            state = state.copy(
                isMaintenance = isMaintenance,
                depositEnabled = depositsEnabled
            )

            if (isMaintenance) {
                state = state.copy(
                    deposits = emptyList(),
                    totalBalance = 0.0,
                    isLoading = false
                )
            }
        }
    }

    private fun startSyncTimer() {
        viewModelScope.launch {
            while (true) {
                // Para verificar en Logcat:
                println("⏱️ [SyncTimer] Iniciando ciclo de 30 segundos...")
                
                if (!state.isMaintenance && state.depositEnabled) {
                    println("🔄 [SyncTimer] Sincronizando datos de Firebase a Room...")
                    syncPortafolioUseCase()
                    println("✅ [SyncTimer] Sincronización completada.")
                } else {
                    println("⏭️ [SyncTimer] Sincronización saltada (Mantenimiento: ${state.isMaintenance}, Habilitado: ${state.depositEnabled})")
                }
                
                delay(30000) // Esperar 30 segundos para el siguiente ciclo
            }
        }
    }

    // 🎯 MANEJO DE EVENTOS
    fun onEvent(event: PortafolioEvent) {
        when (event) {
            PortafolioEvent.OnAddClick -> {
                navigateToDeposit()
            }
        }
    }

    // 🚀 NAVEGACIÓN
    private fun navigateToDeposit() {
        viewModelScope.launch {
            _effect.emit(PortafolioEffect.NavigateToDeposit)
        }
    }

    private fun fetchFcmToken() {
        viewModelScope.launch {
            try {
                val token = getToken()
                state = state.copy(fcmToken = token)
            } catch (e: Exception) {
                println("Error al obtener el token de FCM: ${e.message}")
            }
        }
    }
}
