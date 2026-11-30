package com.example.login.sensor

import androidx.compose.runtime.Composable

@Composable
actual fun rememberSensorGps(): EstadoGps = EstadoGps(
    disponible = false,
    permisoConcedido = false,
    gpsActivado = false,
    ubicacion = null,
    solicitarPermiso = {}
)
