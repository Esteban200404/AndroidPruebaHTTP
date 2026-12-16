# 🌤️ AppHTTP - Cliente REST de Estado del Tiempo (Ejercicio No. 2)

Aplicación nativa para Android desarrollada en **Kotlin** con **Jetpack Compose** que consume un servicio web de arquitectura **REST** para consultar y presentar la información meteorológica en tiempo real proveniente de la API pública de **Open-Meteo**.

---

## 📌 Descripción del Proyecto

Este proyecto corresponde a la implementación del **Ejercicio No. 2**, cuyo objetivo principal es establecer una comunicación de red HTTP con un servicio web REST, procesar la respuesta en formato **JSON** y reflejar los datos en una interfaz gráfica siguiendo el diagrama esquemático establecido:

* **Header**: Identificador de protocolo REST.
* **Contenedor Principal**: Visualización de la información REST leída (temperatura, humedad, viento, ubicación).
* **Acción**: Botón `"Leer REST"` para detonar la llamada asíncrona a la API.

---

## 🏗️ Arquitectura y Tecnologías

La aplicación implementa el patrón de arquitectura **MVVM (Model-View-ViewModel)** recomendado por Google, garantizando la separación de responsabilidades y la supervivencia de los datos ante cambios de configuración de la pantalla.

### Tech Stack:
* **Lenguaje**: Kotlin 2.2+
* **Interfaz de Usuario**: Jetpack Compose con Material Design 3
* **Cliente HTTP & REST**: Retrofit 2.11.0
* **Deserialización JSON**: Gson 2.11.0
* **Asincronía & Hilos**: Kotlin Coroutines & `viewModelScope`
* **Gestión de Estado**: Lifecycle ViewModel & `mutableStateOf`
* **API REST consumida**: [Open-Meteo API](https://open-meteo.com/) (Gratuita, sin necesidad de API Key)

---

## 📁 Estructura del Código

```text
com.example.apphttp/
├── MainActivity.kt                 # Punto de entrada de la app
├── data/
│   ├── model/
│   │   └── WeatherResponse.kt      # Clases de datos (DTO) y mapeo WMO
│   └── network/
│       ├── RetrofitClient.kt       # Instancia Singleton de Retrofit
│       └── WeatherApiService.kt    # Interfaz HTTP GET con Retrofit
└── ui/
    ├── WeatherScreen.kt            # Vista UI en Jetpack Compose
    ├── WeatherViewModel.kt         # ViewModel y definición de WeatherUiState
    └── theme/                      # Configuración de temas, colores y tipografía
```

---

## ⚙️ Descripción de Componentes y Funciones

### 1. Capa de Red y Datos (`data/`)

* **`WeatherApiService`** (`WeatherApiService.kt`):
  * `suspend fun getWeather(...)`: Define la petición HTTP `GET` al endpoint `/v1/forecast` especificando los parámetros de latitud, longitud y variables requeridas (`temperature_2m`, `relative_humidity_2m`, `wind_speed_10m`, `weather_code`).

* **`RetrofitClient`** (`RetrofitClient.kt`):
  * `val apiService`: Instancia perezosa (`lazy`) de Retrofit configurada con la URL base `https://api.open-meteo.com/` y el convertidor `GsonConverterFactory` para transformar la respuesta JSON a objetos Kotlin.

* **`WeatherResponse` & `CurrentWeather`** (`WeatherResponse.kt`):
  * Clases `data class` mapeadas con anotaciones `@SerializedName` para reflejar la estructura JSON del Web Service.
  * `getWeatherDescription(code: Int)`: Función utilitaria que traduce los códigos WMO a texto en español acompañado de emojis ilustrativos.

---

### 2. Capa de Presentación y UI (`ui/`)

* **`WeatherViewModel`** (`WeatherViewModel.kt`):
  * `uiState`: Variable reactiva privada que expone el estado actual de la interfaz a través de la interfaz sellada `WeatherUiState` (`Idle`, `Loading`, `Success`, `Error`).
  * `fun fetchWeather()`: Función encargada de lanzar una corrutina en `viewModelScope` para ejecutar la petición HTTP en un hilo secundario (`Dispatchers.IO`) y capturar posibles excepciones de red.

* **`WeatherScreen`** (`WeatherScreen.kt`):
  * Composable principal organizado mediante `Scaffold`.
  * `IdleWeatherContent()`: Vista inicial con las instrucciones de uso.
  * `LoadingWeatherContent()`: Indicador de carga asíncrona `CircularProgressIndicator`.
  * `SuccessWeatherContent(...)`: Renderizado de la respuesta REST con badge de estado `200 OK`, tarjetas métricas (temperatura, humedad, viento, coordenadas) y bloque técnico.
  * `ErrorWeatherContent(...)`: Gestión de errores de red o servidor.
  * `MetricChip(...)`: Componente modular para mostrar valores individuales.

---

## 🚀 Cómo Ejecutar el Proyecto

1. Clona el repositorio en tu equipo local:
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
   ```
2. Abre el proyecto en **Android Studio** (versión Ladybug / Koala o superior).
3. Espera a que **Gradle** sincronice las dependencias automáticas.
4. Conecta un dispositivo físico mediante depuración USB o inicia un Emulador Android (Android 7.0 / API 24 o superior).
5. Haz clic en **Run 'app'** (`Shift + F10`).

---

## 🌐 Permisos Requeridos

La aplicación requiere acceso a Internet para conectarse con el servicio REST, declarado en `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET" />
```
