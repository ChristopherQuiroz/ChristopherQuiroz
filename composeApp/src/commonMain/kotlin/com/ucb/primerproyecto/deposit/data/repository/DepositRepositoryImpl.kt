package com.ucb.primerproyecto.deposit.data.repository

import com.ucb.primerproyecto.core.data.db.AppDatabase
import com.ucb.primerproyecto.deposit.data.datasource.DepositFirebaseManager
import com.ucb.primerproyecto.deposit.data.entity.DepositDraftEntity
import com.ucb.primerproyecto.deposit.data.mapper.toDto
import com.ucb.primerproyecto.deposit.domain.model.DepositModel
import com.ucb.primerproyecto.deposit.domain.repository.DepositRepository

class DepositRepositoryImpl(
    private val firebase: DepositFirebaseManager,
    private val database: AppDatabase
) : DepositRepository {

    override suspend fun saveDeposit(deposit: DepositModel) {
        firebase.saveDeposit(deposit.toDto())
    }

    override suspend fun saveDraft(amount: String, currency: String) {
        database.getDepositDraftDao().saveDraft(
            DepositDraftEntity(amount = amount, currency = currency)
        )
    }

    override suspend fun getDraft(): DepositDraftEntity? {
        return database.getDepositDraftDao().getDraft()
    }

    override suspend fun clearDraft() {
        database.getDepositDraftDao().clearDraft()
    }
}
