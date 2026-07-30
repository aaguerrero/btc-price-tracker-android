package com.angel.appricecrypto.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    val coinGecko: CoinGeckoApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.coingecko.com/api/v3/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinGeckoApi::class.java)
    }

    val backend: BackendApi by lazy {
        Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8080/")
           // .baseUrl("http://localhost:8080/api/crypto/btc") // Ajusta tu URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BackendApi::class.java)
    }
}
