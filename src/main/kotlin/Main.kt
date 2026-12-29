package org.example
import io.ktor.client.*
import io.ktor.client.call.body
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json
import kotlin.system.measureTimeMillis
suspend fun main() {
    val client = HttpClient(CIO){
        engine {
            requestTimeout = 15_000// Устанавливаем таймаут запроса в миллисекундах
            maxConnectionsCount = 10_000 // Устанавливаем максимальное количество соединений
            endpoint {
                connectTimeout = 10_000 // Устанавливаем таймаут подключения
                connectAttempts = 5 // Устанавливаем количество попыток подключения
            }
        }
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true // Игнорировать неизвестные ключи в JSON
                isLenient = true // Разрешить lenient-парсинг JSON
                prettyPrint = true // Печатать JSON в читаемом формате
                encodeDefaults = true // Кодировать значения по умолчанию
                coerceInputValues = true // Принудительно приводить значения к ожидаемым типам
            })
        }
    }
    //var currency = "btc" //"btc" // Можно изменить на "eth", "sol" и т.д.
    //val response: HttpResponse = client.get("https://test.deribit.com/api/v2/public/get_index_price?index_name=${currency}_usd")
    //val test = response.body<CryptoResult>()
    //print(test.result.indexPrice)

    //// * Models.kt: data-классы для ответа сервера и PricePoint.
    //* DeribitClient.kt: получение цены. Только здесь есть Ktor-запросы.
    //* PriceWindow.kt: ArrayDeque, добавление цены и удаление старых.
    //* Trend.kt: функция, которая берет точки и возвращает прогноз. Без сети и println.
    //* Main.kt: создает клиент и окно, крутит цикл и выводит результат. ////
    println("""================================CryptoReaderK================================
               Chose one of the following currencies: btc, eth, sol, ucdc, usdt, eurr
                 >
                 """)
    var currencyInput = readLine()
    println("You chose: $currencyInput")
    println("Enter 'start' to start the program or 'exit' to quit:")
    var run = false
    if(readln() == "start"){
        run = true
    }
    while (run){
        val elapse = measureTimeMillis {
            try{
                val response: HttpResponse = client.get("https://test.deribit.com/api/v2/public/get_index_price?index_name=${currencyInput}_usd")
                val cryptoResult = response.body<CryptoResult>()
                val price = cryptoResult.result.indexPrice
                val window = addPriceToWindow(createPriceWindow(10), price , 10)
                println(window)
            } catch (e: Exception) {
                println("Error occurred while fetching price: ${e.message}")
            }
        }
        delay((1000L - elapse).coerceAtLeast(0L)) // Ensure we wait at least 1 second between requests

    }
}