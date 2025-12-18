package com.example.healthimcapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.healthimcapp.domain.model.HealthRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDao {

    @Query("SELECT * FROM health_records ORDER BY dateTime DESC")
    fun getAllRecords(): Flow<List<HealthRecord>>

    @Insert
    suspend fun insertRecord(record: HealthRecord)

    @Delete
    suspend fun deleteRecord(record: HealthRecord)
}
