package com.ucb.primerproyecto.deposit.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ucb.primerproyecto.deposit.data.entity.DepositEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DepositDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(deposits: List<DepositEntity>)

    @Query("SELECT * FROM deposits")
    fun getAllDeposits(): Flow<List<DepositEntity>>

    @Query("DELETE FROM deposits")
    suspend fun clearAll()
}
