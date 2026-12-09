package com.example.networktodo.network

import android.content.Context
import android.content.pm.ApplicationInfo
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

/** Создаёт Retrofit с JSON-конвертером и журналированием статусов в debug-сборке. */
object NetworkClient {
    private val format = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    /** Создаёт HTTP-клиент, используя флаги сборки [context]. */
    fun create(context: Context): ApiService {
        val logging = HttpLoggingInterceptor().apply {
            level = if (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0) {
                HttpLoggingInterceptor.Level.BASIC
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
        val http = OkHttpClient.Builder().connectTimeout(6, TimeUnit.SECONDS)
            .readTimeout(8, TimeUnit.SECONDS).addInterceptor(logging).build()
        return Retrofit.Builder().baseUrl("https://jsonplaceholder.typicode.com/")
            .client(http)
            .addConverterFactory(format.asConverterFactory("application/json".toMediaType()))
            .build().create(ApiService::class.java)
    }
}
