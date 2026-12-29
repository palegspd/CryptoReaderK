package org.example

import java.util.*
fun createPriceWindow(maxSize: Int): ArrayDeque<Double> {
    return ArrayDeque<Double>(maxSize)
}
fun addPriceToWindow(window: ArrayDeque<Double>, price: Double, maxSize: Int): String{
    window.addLast(price)
    if (window.size > maxSize) {
        window.removeFirst()
    }
    return window.joinToString(prefix = "Current prices: ", postfix = " USD")
}