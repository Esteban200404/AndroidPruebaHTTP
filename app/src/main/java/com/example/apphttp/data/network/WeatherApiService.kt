package com.example.apphttp.data.network

import com.example.apphttp.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz de Retrofit que define las operaciones del servicio web REST.
 * Define las peticiones HTTP y los parámetros requeridos por la API de Open-Meteo.
 */
interface WeatherApiService {

    /**
     * Realiza una petición asíncrona HTTP GET al endpoint "v1/forecast" de la API REST.
     *
     * @param latitude Latitud geográfica de la consulta (Por defecto 4.6097 - Bogotá).
     * @param longitude Longitud geográfica de la consulta (Por defecto -74.0817 - Bogotá).
     * @param current Lista de variables meteorológicas a consultar en formato separado por comas.
     * @return Objeto [WeatherResponse] obtenido de deserializar el JSON de la respuesta.
     */
    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double = 4.6097,
        @Query("longitude") longitude: Double = -74.0817,
        @Query("current") current: String = "temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code"
    ): WeatherResponse
}
