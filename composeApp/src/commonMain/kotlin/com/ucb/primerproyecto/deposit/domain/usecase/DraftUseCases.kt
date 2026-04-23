package com.ucb.primerproyecto.deposit.domain.usecase

import com.ucb.primerproyecto.deposit.data.entity.DepositDraftEntity
import com.ucb.primerproyecto.deposit.domain.repository.DepositRepository

class SaveDraftUseCase(private val repository: DepositRepository) {
    suspend operator fun invoke(amount: String, currency: String) = 
        repository.saveDraft(amount, currency)
}

class GetDraftUseCase(private val repository: DepositRepository) {
    suspend operator fun invoke(): DepositDraftEntity? = 
        repository.getDraft()
}

class ClearDraftUseCase(private val repository: DepositRepository) {
    suspend operator fun invoke() = 
        repository.clearDraft()
}
