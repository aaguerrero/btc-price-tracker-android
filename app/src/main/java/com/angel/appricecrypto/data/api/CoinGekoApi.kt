package com.angel.appricecrypto.data.api
// CoinGeckoApi.kt


import retrofit2.http.GET
import retrofit2.http.Query
import com.angel.appricecrypto.data.model.PriceResponse


interface CoinGeckoApi {
    @GET("simple/price")
     suspend fun getBitcoinPrice(
        @Query("ids") ids: String = "bitcoin",
        @Query("vs_currencies") vs: String = "usd"
    ): PriceResponse

}
