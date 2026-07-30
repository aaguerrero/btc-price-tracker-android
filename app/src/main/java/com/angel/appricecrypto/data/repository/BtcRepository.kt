package com.angel.appricecrypto.data.repository

import com.angel.appricecrypto.data.api.BackendApi
import com.angel.appricecrypto.data.api.CoinGeckoApi

class BtcRepository(
    private val coinGeckoApi: CoinGeckoApi,
    private val backendApi: BackendApi
) {
  /*  suspend fun getPrice(): Double {
        // Aquí llamas a CoinGecko
        return coinGeckoApi.getBitcoinPrice().bitcoin.usd


    }*/
  suspend fun getPrice(): Double {
      return try {
          val response = coinGeckoApi.getBitcoinPrice()
          println("COINGECKO RESPONSE: $response")
          response.bitcoin.usd
      } catch (e: Exception) {
          e.printStackTrace()
          println("🔥 ERROR REAL (PRICE): ${e.javaClass}")
          println("🔥 MENSAJE (PRICE): ${e.message}")
          throw e
      }
  }

   /* suspend fun getSignal(price: Double): String {
        // Aquí llamas a tu backend
        return backendApi.getSignal(price).signal
    }*/
   suspend fun getSignal(price: Double): String {
       return try {
           val response = backendApi.getSignal(price)
           println("BACKEND RESPONSE: $response")
           response.signal
       } catch (e: Exception) {
           e.printStackTrace()
           println("🔥 ERROR REAL (SIGNAL): ${e.javaClass}")
           println("🔥 MENSAJE (SIGNAL): ${e.message}")
           throw e
       }
   }

}
