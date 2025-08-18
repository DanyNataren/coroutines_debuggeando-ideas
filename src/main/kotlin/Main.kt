package org.example

import kotlinx.coroutines.*


fun main() {
    runBlocking {
        try {
            pow(2)
        }catch (ex: TimeoutCancellationException){
            println("Coroutine exceeded 3 seconds, I'm tired of waiting. Work canceled")
        }
    }
}

suspend fun pow(n: Long){
    coroutineScope {
        var result = n
        withTimeout(3_000){
            launch {
                repeat(50){
                    result *= n
                    println(result)
                    delay(100)
                }
            }
        }
        println("Work finished")
    }
}