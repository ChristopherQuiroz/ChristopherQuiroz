package com.ucb.primerproyecto.deposit.domain.repository

import com.ucb.primerproyecto.deposit.data.entity.DepositDraftEntity
import com.ucb.primerproyecto.deposit.domain.model.DepositModel

interface DepositRepository {
    suspend fun saveDeposit(deposit: DepositModel)
    
    // Borradores (Drafts)
    suspend fun saveDraft(amount: String, currency: String)
    suspend fun getDraft(): DepositDraftEntity?
    suspend fun clearDraft()
}
