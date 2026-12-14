package com.example.seismolog.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.seismolog.data.model.GempaDto

@Entity(tableName = "arsip_gempa")
data class ArsipGempaEntity(
    @PrimaryKey val dateTime: String,
    val tanggal: String,
    val jam: String,
    val coordinates: String,
    val lintang: String,
    val bujur: String,
    val magnitude: String,
    val kedalaman: String,
    val wilayah: String,
    val potensi: String,
    val catatanMitigasi: String = "",
    val waktuSimpan: Long = System.currentTimeMillis()
) {
    fun toGempaDto(): GempaDto {
        return GempaDto(
            tanggal = tanggal,
            jam = jam,
            dateTime = dateTime,
            coordinates = coordinates,
            lintang = lintang,
            bujur = bujur,
            magnitude = magnitude,
            kedalaman = kedalaman,
            wilayah = wilayah,
            potensi = potensi
        )
    }

    companion object {
        fun fromGempaDto(dto: GempaDto, catatan: String = ""): ArsipGempaEntity {
            return ArsipGempaEntity(
                dateTime = dto.dateTime,
                tanggal = dto.tanggal,
                jam = dto.jam,
                coordinates = dto.coordinates,
                lintang = dto.lintang,
                bujur = dto.bujur,
                magnitude = dto.magnitude,
                kedalaman = dto.kedalaman,
                wilayah = dto.wilayah,
                potensi = dto.potensi,
                catatanMitigasi = catatan
            )
        }
    }
}