package com.ucb.primerproyecto.deposit.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ucb.primerproyecto.deposit.data.entity.DepositDraftEntity

@Dao
interface DepositDraftDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveDraft(draft: DepositDraftEntity)

    @Query("SELECT * FROM deposit_drafts WHERE id = 1")
    suspend fun getDraft(): DepositDraftEntity?

    @Query("DELETE FROM deposit_drafts WHERE id = 1")
    suspend fun clearDraft()
}
