package com.example.apphttp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.apphttp.data.model.WeatherResponse
import com.example.apphttp.data.model.getWeatherDescription
import com.example.apphttp.ui.theme.AppHTTPTheme

/**
 * Pantalla principal de la aplicación desarrollada en Jetpack Compose.
 * Sigue la estructura visual solicitada: TopBar "REST", contenedor de respuesta central y botón inferior "Leer REST".
 *
 * @param modifier Modificador opcional para personalizar la distribución de la pantalla.
 * @param viewModel Instancia del ViewModel que administra el estado del consumo REST.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    modifier: Modifier = Modifier,
    viewModel: WeatherViewModel = viewModel()
) {
    val uiState = viewModel.uiState

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "REST",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1E293B)
                        )
                        Text(
                            text = "Web Service API (Open-Meteo)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF64748B)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE2E8F0)
                )
            )
        },
        containerColor = Color(0xFFF8FAFC),
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Contenedor principal "Información REST leída"
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(1.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    when (uiState) {
                        is WeatherUiState.Idle -> IdleWeatherContent()
                        is WeatherUiState.Loading -> LoadingWeatherContent()
                        is WeatherUiState.Success -> SuccessWeatherContent(weather = uiState.weather)
                        is WeatherUiState.Error -> ErrorWeatherContent(message = uiState.message)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Botón Inferior "Leer REST"
            Button(
                onClick = { viewModel.fetchWeather() },
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(54.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF334155),
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Leer REST ☁️",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }
        }
    }
}

/**
 * Componente que se despliega cuando la UI está en estado inicial (Idle).
 */
@Composable
private fun IdleWeatherContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(Color(0xFFF1F5F9), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "☁️", fontSize = 36.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Información REST leída",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF334155),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Presione el botón 'Leer REST' para consumir la API pública y obtener los datos del clima en tiempo real.",
            fontSize = 14.sp,
            color = Color(0xFF64748B),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Surface(
            color = Color(0xFFEFF6FF),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = "HTTP GET • application/json",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF2563EB),
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }
    }
}

/**
 * Componente que se despliega durante la carga asíncrona de la petición HTTP.
 */
@Composable
private fun LoadingWeatherContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(
            color = Color(0xFF2563EB),
            strokeWidth = 3.dp,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Conectando al Web Service REST...",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1E293B)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Realizando petición a api.open-meteo.com",
            fontSize = 12.sp,
            color = Color(0xFF64748B)
        )
    }
}

/**
 * Componente que renderiza de manera elegante la información obtenida tras una respuesta HTTP exitosa (200 OK).
 *
 * @param weather Modelo de datos [WeatherResponse] retornado por la API.
 */
@Composable
private fun SuccessWeatherContent(weather: WeatherResponse) {
    val current = weather.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Información REST leída",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A)
            )
            Surface(
                color = Color(0xFFDCFCE7),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "200 OK",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF166534),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (current != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF1F5F9)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = getWeatherDescription(current.weatherCode),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${current.temperature} °C",
                        fontSize = 42.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0284C7)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricChip(
                    modifier = Modifier.weight(1f),
                    icon = "💧",
                    label = "Humedad",
                    value = "${current.humidity} %"
                )
                MetricChip(
                    modifier = Modifier.weight(1f),
                    icon = "💨",
                    label = "Viento",
                    value = "${current.windSpeed} km/h"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            MetricChip(
                modifier = Modifier.fillMaxWidth(),
                icon = "📍",
                label = "Ubicación (Lat, Lon)",
                value = "${weather.latitude}, ${weather.longitude}"
            )

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFF8FAFC),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "DATOS TÉCNICOS REST",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF64748B),
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "• Endpoint: /v1/forecast",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFF334155)
                    )
                    Text(
                        text = "• Timestamp: ${current.time}",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFF334155)
                    )
                    Text(
                        text = "• Zona horaria: ${weather.timezone}",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFF334155)
                    )
                }
            }
        } else {
            Text(
                text = "No se obtuvieron datos en la respuesta REST.",
                color = Color.Red,
                fontSize = 14.sp
            )
        }
    }
}

/**
 * Chip reutilizable para desplegar una métrica meteorológica con su ícono y etiqueta.
 */
@Composable
private fun MetricChip(
    modifier: Modifier = Modifier,
    icon: String,
    label: String,
    value: String
) {
    Surface(
        modifier = modifier,
        color = Color(0xFFF8FAFC),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = icon, fontSize = 24.sp)
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    color = Color(0xFF64748B),
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = value,
                    fontSize = 15.sp,
                    color = Color(0xFF0F172A),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Componente que se despliega si ocurre un error durante el procesamiento o consumo del servicio web REST.
 *
 * @param message Detalle descriptivo de la falla de conexión o servidor.
 */
@Composable
private fun ErrorWeatherContent(message: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(Color(0xFFFEE2E2), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "⚠️", fontSize = 32.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Error al leer REST",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF991B1B)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            fontSize = 14.sp,
            color = Color(0xFF7F1D1D),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Verifique la conexión a Internet o inténtelo de nuevo.",
            fontSize = 12.sp,
            color = Color(0xFF94A3B8),
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, name = "Estado Inicial")
@Composable
fun WeatherScreenPreview() {
    AppHTTPTheme {
        WeatherScreen()
    }
}

@Preview(showBackground = true, name = "Estado Respuesta REST")
@Composable
fun WeatherScreenSuccessPreview() {
    AppHTTPTheme {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                SuccessWeatherContent(
                    weather = WeatherResponse(
                        latitude = 4.6097,
                        longitude = -74.0817,
                        timezone = "America/Bogota",
                        current = com.example.apphttp.data.model.CurrentWeather(
                            time = "2025-02-23T14:30",
                            temperature = 19.5,
                            humidity = 68,
                            windSpeed = 11.2,
                            weatherCode = 2
                        )
                    )
                )
            }
        }
    }
}
