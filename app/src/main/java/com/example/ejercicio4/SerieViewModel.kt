package com.example.ejercicio4

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class SerieViewModel : ViewModel() {

    private val _serieResultado = MutableStateFlow("")
    val serieResultado: StateFlow<String> = _serieResultado.asStateFlow()

    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError.asStateFlow()

    fun generarSerie(entrada: String) {
        val n = entrada.toIntOrNull()

        if (n == null || n <= 0) {
            _mensajeError.value = "Por favor, ingresa un número entero mayor a 0."
            _serieResultado.value = ""
            return
        }

        val fibList = ArrayList<Long>()
        var f1: Long = 0
        var f2: Long = 1
        fibList.add(f1)
        if (n > 1) fibList.add(f2)

        for (k in 2 until n + 5) {
            val sum = f1 + f2
            f1 = f2
            f2 = sum
            fibList.add(f2)
        }

        val resultadoFinal = ArrayList<Long>()

        var oddVal: Long = 1
        var oddCount: Long = 1

        for (i in 0 until n) {
            if (i % 2 == 0) {
                resultadoFinal.add(fibList[i])
            } else {
                if (i == 1) {
                    resultadoFinal.add(1)
                } else {
                    oddVal = (oddVal * oddCount) + 1
                    resultadoFinal.add(oddVal)
                    oddCount++
                }
            }
        }

        _serieResultado.value = resultadoFinal.joinToString(separator = ", ")
    }

    fun errorMostrado() {
        _mensajeError.value = null
    }
}