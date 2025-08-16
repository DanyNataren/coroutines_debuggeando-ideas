package org.example

import kotlinx.coroutines.*

@OptIn(ExperimentalCoroutinesApi::class, DelicateCoroutinesApi::class)
fun main() {
    runBlocking(Dispatchers.Unconfined) {
        println("Using Thread unconfined: ${Thread.currentThread().name}")
    }
    runBlocking(Dispatchers.Default) {
        println("Using Thread default: ${Thread.currentThread().name}")
    }

    runBlocking(Dispatchers.IO) {
        println("Using Thread IO: ${Thread.currentThread().name}")
    }

//    runBlocking(Dispatchers.Main) {
//        println("Using Thread default: ${Thread.currentThread().name}")
//    }

    //Own thread
    runBlocking(newSingleThreadContext("my-custom-thread")) {
        println("Using Thread custom: ${Thread.currentThread().name}")
    }
}