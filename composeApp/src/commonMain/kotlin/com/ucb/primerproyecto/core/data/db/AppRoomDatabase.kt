package com.ucb.primerproyecto.core.data.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.ucb.primerproyecto.deposit.data.dao.DepositDao
import com.ucb.primerproyecto.deposit.data.dao.DepositDraftDao
import com.ucb.primerproyecto.deposit.data.entity.DepositDraftEntity
import com.ucb.primerproyecto.deposit.data.entity.DepositEntity
import com.ucb.primerproyecto.dollar.data.dao.DollarDao
import com.ucb.primerproyecto.dollar.data.entity.DollarEntity

@Database(entities = [DollarEntity::class, DepositEntity::class, DepositDraftEntity::class], version = 3)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getDao(): DollarDao
    abstract fun getDepositDao(): DepositDao
    abstract fun getDepositDraftDao(): DepositDraftDao
}

// The Room compiler generates the `actual` implementations.
@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}

expect fun getDatabaseBuilder(ctx: Any? = null): RoomDatabase.Builder<AppDatabase>