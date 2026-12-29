package org.example

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
public data class CryptoResult(
    val result: PriceResult,
    @SerialName("usOut")
    val time: Long
)

@Serializable
public data class PriceResult(
    @SerialName("index_price") val indexPrice: Double
)