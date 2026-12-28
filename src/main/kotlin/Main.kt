package org.example
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

suspend fun main() {
    val client = HttpClient(CIO){
        engine {
            requestTimeout = 10_000 // Устанавливаем таймаут запроса в миллисекундах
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

    val response: HttpResponse = client.get("https://test.deribit.com/api/v2/public/get_index_price?index_name=btc_usd")
    print(response.bodyAsText())

}