package com.mytests.spring.springcompletiondemokotlin

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringCompletionDemoKotlinApplication

fun main(args: Array<String>) {
    runApplication<SpringCompletionDemoKotlinApplication>(*args)
}
