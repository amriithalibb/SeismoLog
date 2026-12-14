package com.example.seismolog.data.network

import com.example.seismolog.data.model.BmkgResponse
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

interface BmkgApiService {
    @GET("gempaterkini.json")
    suspend fun getGempaTerkini(): BmkgResponse

    companion object {
        private const val BASE_URL = "https://data.bmkg.go.id/DataMKG/TEWS/"

        fun create(): BmkgApiService {
            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor { chain ->
                    val request = chain.request().newBuilder()
                        .header("User-Agent", "Mozilla/5.0 (Android) SeismoLog/1.0")
                        .build()
                    chain.proceed(request)
                }
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(BmkgApiService::class.java)
        }
    }
}