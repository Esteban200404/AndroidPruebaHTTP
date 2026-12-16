package com.example.apphttp.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente singleton encargado de instanciar y configurar la librería Retrofit.
 * Proporciona acceso centralizado al servicio de red de la aplicación.
 */
object RetrofitClient {

    /** URL base del servidor REST de Open-Meteo. */
    private const val BASE_URL = "https://api.open-meteo.com/"

    /**
     * Instancia perezosa (lazy) de [WeatherApiService] creada mediante Retrofit.
     * Incluye el convertidor GsonFactory para transformar respuestas JSON a objetos Kotlin automáticamente.
     */
    val apiService: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApiService::class.java)
    }
}
