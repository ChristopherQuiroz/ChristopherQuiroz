package com.ucb.primerproyecto.portafolio.presentation.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ucb.primerproyecto.portafolio.presentation.state.PortafolioEvent
import com.ucb.primerproyecto.portafolio.presentation.state.PortafolioUiState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyColumn
import org.jetbrains.compose.resources.stringResource
import proyectoucb.composeapp.generated.resources.Res
import proyectoucb.composeapp.generated.resources.portfolio_balance
import proyectoucb.composeapp.generated.resources.portfolio_history
import proyectoucb.composeapp.generated.resources.portfolio_maintenance
import proyectoucb.composeapp.generated.resources.portfolio_title

@Composable
fun PortafolioContent(
    state: PortafolioUiState,
    onEvent: (PortafolioEvent) -> Unit
) {
    if (state.isMaintenance) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            Text("🚧 ${stringResource(Res.string.portfolio_maintenance)}")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            stringResource(Res.string.portfolio_title),
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))

        // 💰 BALANCE TOTAL
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(Res.string.portfolio_balance))

                Text(
                    "$${state.totalBalance}",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            stringResource(Res.string.portfolio_history),
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        // 📋 LISTA CON WEIGHT PARA EMPUJAR EL BOTÓN AL FINAL
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(state.deposits) { deposit ->
                DepositCard(deposit)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ➕ BOTÓN SIEMPRE DISPONIBLE AL FINAL
        if (state.depositEnabled) {
            FloatingActionButton(
                onClick = { onEvent(PortafolioEvent.OnAddClick) },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
    }
}
