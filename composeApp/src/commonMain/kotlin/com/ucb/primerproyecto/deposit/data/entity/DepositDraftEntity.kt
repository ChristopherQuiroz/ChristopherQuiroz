package com.ucb.primerproyecto.deposit.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deposit_drafts")
data class DepositDraftEntity(
    @PrimaryKey
    val id: Int = 1, // Solo guardaremos un borrador a la vez
    val amount: String,
    val currency: String
)
