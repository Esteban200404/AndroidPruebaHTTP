package com.example.apphttp.data.model

import com.google.gson.annotations.SerializedName

/**
 * Modelo de datos principal que representa la respuesta deserializada en formato JSON
 * proveniente del Web Service REST de Open-Meteo.
 *
 * @property latitude Coordenada de latitud de la consulta meteorológica.
 * @property longitude Coordenada de longitud de la consulta meteorológica.
 * @property timezone Zona horaria retornada por el servidor REST.
 * @property current Objeto que contiene las condiciones climáticas actuales.
 */
data class WeatherResponse(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeather?
)

/**
 * Representa los detalles climáticos específicos en el tiempo presente.
 *
 * @property time Estampa de tiempo ISO-8601 del reporte climático.
 * @property temperature Temperatura actual medida a 2 metros de altura en grados Celsius (°C).
 * @property humidity Humedad relativa actual en porcentaje (%).
 * @property windSpeed Velocidad del viento en kilómetros por hora (km/h).
 * @property weatherCode Código WMO que clasifica la condición atmosférica (despejado, lluvia, etc.).
 */
data class CurrentWeather(
    val time: String,
    @SerializedName("temperature_2m") val temperature: Double,
    @SerializedName("relative_humidity_2m") val humidity: Int,
    @SerializedName("wind_speed_10m") val windSpeed: Double,
    @SerializedName("weather_code") val weatherCode: Int
)

/**
 * Convierte un código meteorológico estándar WMO (World Meteorological Organization)
 * a una descripción legible en español acompañada de un emoji ilustrativo.
 *
 * @param code Código numérico WMO retornado por la API REST.
 * @return Cadena descriptiva legible en español con emoji.
 */
fun getWeatherDescription(code: Int): String {
    return when (code) {
        0 -> "Cielo despejado ☀️"
        1, 2, 3 -> "Parcialmente nublado ⛅"
        45, 48 -> "Niebla 🌫️"
        51, 53, 55 -> "Llovizna 🌦️"
        61, 63, 65 -> "Lluvia 🌧️"
        71, 73, 75 -> "Nieve ❄️"
        80, 81, 82 -> "Chubascos 🌧️"
        95, 96, 99 -> "Tormenta eléctrica 🌩️"
        else -> "Clima variado 🌡️"
    }
}
