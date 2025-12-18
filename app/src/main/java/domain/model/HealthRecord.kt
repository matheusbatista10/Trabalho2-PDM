package com.example.healthimcapp.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "health_records")
data class HealthRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val dateTime: LocalDateTime = LocalDateTime.now(),
    val weight: Double,
    val height: Double,
    val imc: Double,
    val imcClassification: String,
    // Novos campos
    val age: Int = 0,
    val isMale: Boolean = true,
    val tmb: Double = 0.0,
    val idealWeight: Double = 0.0,
    val dailyCalories: Double = 0.0
)
