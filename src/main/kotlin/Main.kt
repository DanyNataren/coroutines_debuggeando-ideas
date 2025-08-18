package org.example

import kotlinx.coroutines.*
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext

@OptIn(ExperimentalCoroutinesApi::class, DelicateCoroutinesApi::class)
fun main() {
    testSwitchContext()
}


fun createOwnContext(){
    runBlocking(CoroutineName("MyFirstCoroutine")) {
        println("First context: " +
            "Job: ${this.coroutineContext[Job]} \n" +
            "CoroutineInterceptor: ${this.coroutineContext[ContinuationInterceptor]}\n" +
            "CoroutineExceptionHandler: ${this.coroutineContext[CoroutineExceptionHandler]}\n" +
            "CoroutineName: ${this.coroutineContext[CoroutineName]}"
        )
        val newContext: CoroutineContext = this.coroutineContext + CoroutineName("MySecondCoroutine")
        println("Second context: " +
                "Job: ${newContext[Job]}\n" +
                "CoroutineInterceptor: ${newContext[ContinuationInterceptor]}\n" +
                "CoroutineExceptionHandler: ${newContext[CoroutineExceptionHandler]}\n" +
                "CoroutineName: ${newContext[CoroutineName]}"
        )
    }
}

@DelicateCoroutinesApi
@ExperimentalCoroutinesApi
fun testSwitchContext(){
    newSingleThreadContext("firstContext").use { firstContext ->
        newSingleThreadContext("secondContext").use { secondContext ->
            runBlocking(firstContext) {
                println("Started in first context: $coroutineContext")
                withContext(secondContext){
                    println("Working in second context $coroutineContext")
                }
                println("Back to firstContext $coroutineContext")
            }
        }

    }
}