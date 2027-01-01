package org.example
import kotlin.math.pow

fun calculateTrend( points: List<PricePoint>): String{
    if (points.size >= 2) {
        val Ex = points.map { (it.timeStamp - points[0].timeStamp)/1_000_000.0 }.average()
        val Ey = points.map { it.price }.average()
        val Exy = points.map {(it.timeStamp - points[0].timeStamp)/1_000_000.0 * it.price}.average()
        val Ex2 = points.map { ((it.timeStamp - points[0].timeStamp)/1_000_000.0) * ((it.timeStamp - points[0].timeStamp)/1_000_000.0) }.average()
        val slope = (Exy - Ex * Ey) / (Ex2 - Ex.pow(2))
        val b = Ey - slope * Ex
        val predictedPrice = slope * (((points.last().timeStamp - points[0].timeStamp )/1_000_000.0 )+1 ) + b
        return predictedPrice.toString()
    }else return "Not enough data points to calculate trend."

}

