package com.example.pertemuan12.repositori

import android.app.Application
import com.example.pertemuan12.apiservice.ServiceApiSiswa
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

interface ContainerApp {
    val repositoryDataSiswa: RepositoryDataSiswa
}

private val json = Json {
    ignoreUnknownKeys = true
    prettyPrint = true
    isLenient = true
}

class DefaultContainerApp : ContainerApp {
    // 1. Sesuaikan IP dan Port Apache/XAMPP Anda:
    // - Apache XAMPP di laptop ini berjalan di port 1409 (lihat C:\xampp\apache\conf\httpd.conf: Listen 1409)
    // - Untuk Emulator: "http://10.0.2.2:1409/umyTI/"
    // - Untuk Perangkat Fisik (HP): "http://<IP_LAPTOP_ANDA>:1409/umyTI/"
    private val baseUrl = "http://10.0.2.2:1409/umyTI/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    private val retrofitService: ServiceApiSiswa by lazy {
        retrofit.create(ServiceApiSiswa::class.java)
    }

    override val repositoryDataSiswa: RepositoryDataSiswa by lazy {
        JaringanRepositoryDataSiswa(retrofitService)
    }
}

class AplikasiDataSiswa : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp()
    }
}
