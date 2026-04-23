package com.ucb.primerproyecto.portafolio.data.repository

import com.ucb.primerproyecto.core.data.db.AppDatabase
import com.ucb.primerproyecto.deposit.domain.model.DepositModel
import com.ucb.primerproyecto.portafolio.data.datasource.FirebaseManager
import com.ucb.primerproyecto.portafolio.data.mapper.toEntity
import com.ucb.primerproyecto.portafolio.data.mapper.toModel
import com.ucb.primerproyecto.portafolio.domain.repository.PortafolioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class PortafolioRepositoryImpl(
    private val firebase: FirebaseManager,
    private val database: AppDatabase
) : PortafolioRepository {

    override fun getDeposits(): Flow<List<DepositModel>> {
        return database.getDepositDao().getAllDeposits().map { entities ->
            entities.map { it.toModel() }
        }
    }

    override suspend fun syncDeposits() {
        try {
            val remoteDeposits = firebase.observeDeposits().first()
            val dao = database.getDepositDao()
            dao.clearAll()
            dao.insertAll(remoteDeposits.map { it.toEntity() })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}