package org.example

import kotlinx.coroutines.*

fun main() {
    runBlocking {
        operation(1, 2)
    }
}

suspend fun operation(numA: Int, numB: Int) {
    withContext(Dispatchers.Default) {
        println("Result: ${numA + numB}")
    }
}