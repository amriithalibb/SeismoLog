package com.example.seismolog.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ArsipGempaDao {
    @Upsert
    suspend fun simpanGempa(gempa: ArsipGempaEntity)

    @Query("SELECT * FROM arsip_gempa ORDER BY waktuSimpan DESC")
    fun getAllArsip(): Flow<List<ArsipGempaEntity>>

    @Query("UPDATE arsip_gempa SET catatanMitigasi = :catatan WHERE dateTime = :dateTime")
    suspend fun updateCatatan(dateTime: String, catatan: String)

    @Delete
    suspend fun hapusGempa(gempa: ArsipGempaEntity)
}