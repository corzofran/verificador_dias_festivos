package com.example.verificador_dias_festivos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.verificador_dias_festivos.core.di.AppContainer
import com.example.verificador_dias_festivos.features.countryinfo.di.CountryInfoModule
import com.example.verificador_dias_festivos.features.countryinfo.presentation.screens.CountrySelectionScreen
import com.example.verificador_dias_festivos.features.countryinfo.presentation.screens.HolidayListScreen
import com.example.verificador_dias_festivos.features.countryinfo.presentation.viewmodels.HolidayViewModel
import com.example.verificador_dias_festivos.ui.theme.VerificadorDiasFestivosTheme

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer
    private lateinit var countryInfoModule: CountryInfoModule

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize DI
        appContainer = AppContainer()
        countryInfoModule = CountryInfoModule(appContainer)

        setContent {
            VerificadorDiasFestivosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HolidayApp(countryInfoModule)
                }
            }
        }
    }
}

@Composable
fun HolidayApp(countryInfoModule: CountryInfoModule) {

    val viewModel: HolidayViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(HolidayViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return countryInfoModule.provideHolidayViewModel() as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showHolidayList by remember { mutableStateOf(false) }

    if (showHolidayList && uiState.selectedCountry != null) {
        HolidayListScreen(
            uiState = uiState,
            onBackPressed = { showHolidayList = false },
            onRefresh = { viewModel.refresh() }
        )
    } else {
        CountrySelectionScreen(
            uiState = uiState,
            onCountrySelected = { country ->
                viewModel.selectCountry(country)
                showHolidayList = true
            },
            onRetry = { viewModel.loadCountries() }
        )
    }
}
