package com.angel.appricecrypto.ui.view

import com.angel.appricecrypto.ui.view.BtcScreen


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.angel.appricecrypto.data.api.RetrofitInstance
import com.angel.appricecrypto.data.repository.BtcRepository
import com.angel.appricecrypto.ui.viewmodel.BtcViewModel
import com.angel.appricecrypto.ui.viewmodel.BtcViewModelFactory


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun MyScreen() {
    MaterialTheme {
        Text(text = "Hola mundo")
    }
}

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: BtcViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Crear el repositorio con las dos APIs
        val repository = BtcRepository(
            RetrofitInstance.coinGecko,
            RetrofitInstance.backend
        )

        // Crear el factory y el ViewModel
        val factory = BtcViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[BtcViewModel::class.java]

        setContent {
            MaterialTheme {
                BtcScreen(viewModel = viewModel)
            }
        }
    }
}



