package com.example.apphttp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apphttp.data.model.WeatherResponse
import com.example.apphttp.data.network.RetrofitClient
import kotlinx.coroutines.launch

/**
 * Representa la jerarquía de estados de la interfaz de usuario durante el consumo de la API REST.
 */
sealed interface WeatherUiState {
    /** Estado inicial antes de realizar la petición HTTP. */
    object Idle : WeatherUiState

    /** Estado de carga mientras se ejecuta la solicitud asíncrona HTTP GET. */
    object Loading : WeatherUiState

    /** Estado exitoso que contiene los datos procesados recibidos del servicio REST. */
    data class Success(val weather: WeatherResponse) : WeatherUiState

    /** Estado de error que contiene el mensaje explicativo en caso de falla de red o servidor. */
    data class Error(val message: String) : WeatherUiState
}

/**
 * ViewModel encargado de gestionar el estado de la UI y la comunicación asíncrona con el servicio REST.
 * Mantiene la supervivencia de los datos ante cambios de configuración de la pantalla.
 */
class WeatherViewModel : ViewModel() {

    /**
     * Estado reactivo expuesto a la interfaz Compose. Modificable únicamente desde este ViewModel.
     */
    var uiState by mutableStateOf<WeatherUiState>(WeatherUiState.Idle)
        private set

    /**
     * Ejecuta la consulta al servicio Web REST en un hilo secundario mediante Corrutinas.
     * Actualiza [uiState] secuencialmente según el resultado obtenido.
     */
    fun fetchWeather() {
        viewModelScope.launch {
            uiState = WeatherUiState.Loading
            try {
                val response = RetrofitClient.apiService.getWeather()
                uiState = WeatherUiState.Success(response)
            } catch (e: Exception) {
                uiState = WeatherUiState.Error(
                    e.localizedMessage ?: "Error al conectar con el Web Service REST"
                )
            }
        }
    }
}
