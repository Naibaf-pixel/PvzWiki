package com.example.pvzwiki.retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    //private const val BASE_URL = "http://192.168.18.10/pvz_wiki/" // Usa 10.0.2.2 si estás en emulador
    private const val BASE_URL = "https://pvzwiki.alwaysdata.net/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
