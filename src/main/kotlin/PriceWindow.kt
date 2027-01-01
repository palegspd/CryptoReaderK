package org.example

class PriceWindow{
    private val window: ArrayDeque<PricePoint> = ArrayDeque<PricePoint>()

    fun addPrice(point: PricePoint) {
        window.addLast(point)
        while(window.last().timeStamp - window.first().timeStamp >= 60_000_000){
            window.removeFirst()
        }
    }

    fun sharePoints(): List<PricePoint>{
        return window.toList()
    }
    fun size(): Int{
        return window.size
    }

}