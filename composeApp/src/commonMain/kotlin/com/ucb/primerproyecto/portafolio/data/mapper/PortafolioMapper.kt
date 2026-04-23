package com.ucb.primerproyecto.portafolio.data.mapper

import com.ucb.primerproyecto.deposit.data.entity.DepositEntity
import com.ucb.primerproyecto.deposit.domain.model.DepositModel
import com.ucb.primerproyecto.portafolio.domain.model.PortafolioModel
import com.ucb.primerproyecto.portafolio.data.dto.PortafolioDto

fun PortafolioModel.toDto(): PortafolioDto {
    return PortafolioDto(
        total = total
    )
}

fun DepositModel.toEntity(): DepositEntity {
    return DepositEntity(
        amount = amount,
        currency = currency,
        timestamp = timestamp
    )
}

fun DepositEntity.toModel(): DepositModel {
    return DepositModel(
        amount = amount,
        currency = currency,
        timestamp = timestamp
    )
}
