package com.angel.appricecrypto.data.model

data class PriceResponse(
    val bitcoin: CoinData
)

data class CoinData(
    val usd: Double
)
