package org.example

import kotlinx.coroutines.*

suspend fun main() {
    runBlocking {
        println("Hello world runblocking")
    }
    withContext(Dispatchers.Default){
        launch {
            println("Hello world launch")
        }
    }
    coroutineScope {
        launch {
            println("Hello world coroutineScope")
        }
    }
}