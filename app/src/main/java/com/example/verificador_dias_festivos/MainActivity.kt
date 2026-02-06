package com.example.verificador_dias_festivos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.verificador_dias_festivos.core.di.AppContainer
import com.example.verificador_dias_festivos.features.holidayinfo.presentation.screens.HolidayScreen
import com.example.verificador_dias_festivos.features.holidayinfo.presentation.viewmodels.HolidayViewModel
import com.example.verificador_dias_festivos.features.holidayinfo.presentation.viewmodels.HolidayViewModelFactory
import com.example.verificador_dias_festivos.ui.theme.VerificadordiasfestivosTheme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 1. Instanciamos el contenedor directamente aquí, pasando el contexto
        val appContainer = AppContainer(this)

        // 2. Usamos los casos de uso del contenedor para la Factory
        val factory = HolidayViewModelFactory(
            appContainer.getNextPublicHolidaysUseCase,
            appContainer.checkIfTodayIsHolidayUseCase
        )

        // 3. Obtenemos el ViewModel
        val viewModel = ViewModelProvider(this, factory)[HolidayViewModel::class.java]

        setContent {
            VerificadordiasfestivosTheme {
                val uiState by viewModel.uiState.collectAsState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text("Verificador de Festivos") }
                        )
                    }
                ) { innerPadding ->
                    HolidayScreen(
                        uiState = uiState,
                        onRetry = { viewModel.fetchData("MX") },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}