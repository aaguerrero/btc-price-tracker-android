package com.angel.appricecrypto.data.api

import com.angel.appricecrypto.data.model.SignalResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface BackendApi {
    @GET("api/crypto/btc")
    suspend fun getSignal(@Query("price") price: Double): SignalResponse


}


