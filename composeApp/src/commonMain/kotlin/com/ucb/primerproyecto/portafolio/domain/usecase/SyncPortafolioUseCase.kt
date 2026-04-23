package com.ucb.primerproyecto.portafolio.domain.usecase

import com.ucb.primerproyecto.portafolio.domain.repository.PortafolioRepository

class SyncPortafolioUseCase(
    private val repository: PortafolioRepository
) {
    suspend operator fun invoke() {
        repository.syncDeposits()
    }
}
