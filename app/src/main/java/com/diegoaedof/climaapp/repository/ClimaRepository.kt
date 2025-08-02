package com.diegoaedof.climaapp.repository

import com.diegoaedof.climaapp.api.ClimaApiService
import com.diegoaedof.climaapp.api.RetrofitClient
import com.diegoaedof.climaapp.model.ClimaResponse
import com.diegoaedof.climaapp.model.PronosticoResponse

class ClimaRepository {
    private val api = RetrofitClient.instance.create(ClimaApiService::class.java)

    private val apiKey = "9ea9540ee51bae642787b6530ada75e1"

    suspend fun obtenerClima(ciudad: String): ClimaResponse {
        return try {
            if (apiKey == "TU_API_KEY_AQUI") {
                throw Exception("Por favor configura tu API key de OpenWeatherMap")
            }
            api.obtenerClimaActual(ciudad, apiKey)
        } catch (e: Exception) {
            throw Exception("Error al obtener el clima: ${e.message}")
        }
    }

    suspend fun obtenerPronostico(ciudad: String): PronosticoResponse {
        return try {
            if (apiKey == "TU_API_KEY_AQUI") {
                throw Exception("Por favor configura tu API key de OpenWeatherMap")
            }
            api.obtenerPronostico(ciudad, apiKey)
        } catch (e: Exception) {
            throw Exception("Error al obtener el pronóstico: ${e.message}")
        }
    }
}