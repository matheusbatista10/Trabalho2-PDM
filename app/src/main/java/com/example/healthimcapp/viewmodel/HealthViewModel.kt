package com.example.healthimcapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.healthimcapp.HealthApplication
import com.example.healthimcapp.data.HealthDao
import com.example.healthimcapp.domain.calculator.ImcCalculator
import com.example.healthimcapp.domain.model.HealthRecord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HealthViewModel(private val healthDao: HealthDao) : ViewModel() {

    val records: StateFlow<List<HealthRecord>> = healthDao.getAllRecords()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _imcResult = MutableStateFlow<Double?>(null)
    val imcResult: StateFlow<Double?> = _imcResult.asStateFlow()

    private val _imcClassification = MutableStateFlow("")
    val imcClassification: StateFlow<String> = _imcClassification.asStateFlow()

    private val _tmbResult = MutableStateFlow<Double?>(null)
    val tmbResult: StateFlow<Double?> = _tmbResult.asStateFlow()

    private val _idealWeightResult = MutableStateFlow<Double?>(null)
    val idealWeightResult: StateFlow<Double?> = _idealWeightResult.asStateFlow()

    private val _dailyCaloriesResult = MutableStateFlow<Double?>(null)
    val dailyCaloriesResult: StateFlow<Double?> = _dailyCaloriesResult.asStateFlow()

    fun calculateAll(weight: Double, height: Double, age: Int, isMale: Boolean) {
        val imc = ImcCalculator.calculate(weight, height)
        _imcResult.value = imc
        _imcClassification.value = ImcCalculator.classify(imc)

        val tmb = ImcCalculator.calculateTmb(weight, height, age, isMale)
        _tmbResult.value = tmb

        val idealWeight = ImcCalculator.calculateIdealWeight(height)
        _idealWeightResult.value = idealWeight

        // Estimativa simples para atividade leve/moderada
        _dailyCaloriesResult.value = tmb * 1.2
    }

    fun saveMeasurement(weight: Double, height: Double, age: Int, isMale: Boolean) {
        val imc = _imcResult.value ?: return
        val classification = _imcClassification.value
        val tmb = _tmbResult.value ?: 0.0
        val idealWeight = _idealWeightResult.value ?: 0.0
        val dailyCalories = _dailyCaloriesResult.value ?: 0.0

        val record = HealthRecord(
            weight = weight,
            height = height,
            imc = imc,
            imcClassification = classification,
            age = age,
            isMale = isMale,
            tmb = tmb,
            idealWeight = idealWeight,
            dailyCalories = dailyCalories
        )

        viewModelScope.launch {
            healthDao.insertRecord(record)
        }
    }

    fun delete(record: HealthRecord) {
        viewModelScope.launch {
            healthDao.deleteRecord(record)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as HealthApplication)
                HealthViewModel(application.database.healthDao())
            }
        }
    }
}
