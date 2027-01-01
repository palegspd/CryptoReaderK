package org.example

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CryptoResult(
    val result: PriceResult,
    @SerialName("usOut")
    val time: Long
)

@Serializable
data class PriceResult(
    @SerialName("index_price") val indexPrice: Double
)

data class PricePoint(val price: Double, val timeStamp: Long)
