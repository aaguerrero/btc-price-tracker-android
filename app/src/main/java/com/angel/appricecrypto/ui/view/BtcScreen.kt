package com.angel.appricecrypto.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.angel.appricecrypto.ui.viewmodel.BtcViewModel

@Composable
fun BtcScreen(viewModel: BtcViewModel) {
    val uiState = viewModel.state.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        when (uiState.signal) {
            "WAIT" -> {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(8.dp))
                Text("Cargando datos...")
            }
            "ERROR" -> {
                Text(
                    text = "Error al obtener datos",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            else -> {
                Text(
                    text = "Precio BTC: ${uiState.price}",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Señal: ${uiState.signal}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
