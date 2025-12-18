package com.example.healthimcapp.domain.calculator

object ImcCalculator {

    fun calculate(weight: Double, height: Double): Double {
        return weight / (height * height)
    }

    fun classify(imc: Double): String {
        return when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 25.0 -> "Peso normal"
            imc < 30.0 -> "Sobrepeso"
            imc < 35.0 -> "Obesidade grau I"
            imc < 40.0 -> "Obesidade grau II"
            else -> "Obesidade grau III"
        }
    }

    /**
     * Calcula a Taxa Metabólica Basal (Harris-Benedict)
     */
    fun calculateTmb(weight: Double, height: Double, age: Int, isMale: Boolean): Double {
        val heightCm = height * 100
        return if (isMale) {
            88.36 + (13.4 * weight) + (4.8 * heightCm) - (5.7 * age)
        } else {
            447.6 + (9.2 * weight) + (3.1 * heightCm) - (4.3 * age)
        }
    }

    /**
     * Peso ideal estimado (baseado em IMC 22)
     */
    fun calculateIdealWeight(height: Double): Double {
        return 22.0 * height * height
    }
}
