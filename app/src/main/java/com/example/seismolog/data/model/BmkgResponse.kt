package com.example.seismolog.data.model

import com.google.gson.annotations.SerializedName

data class BmkgResponse(
    @SerializedName("Infogempa") val infoGempa: InfoGempaData? = null
)

data class InfoGempaData(
    @SerializedName("gempa") val daftarGempa: List<GempaDto> = emptyList()
)

data class GempaDto(
    @SerializedName("Tanggal") val tanggal: String = "",
    @SerializedName("Jam") val jam: String = "",
    @SerializedName("DateTime") val dateTime: String = "",
    @SerializedName("Coordinates") val coordinates: String = "",
    @SerializedName("Lintang") val lintang: String = "",
    @SerializedName("Bujur") val bujur: String = "",
    @SerializedName("Magnitude") val magnitude: String = "",
    @SerializedName("Kedalaman") val kedalaman: String = "",
    @SerializedName("Wilayah") val wilayah: String = "",
    @SerializedName("Potensi") val potensi: String = ""
)