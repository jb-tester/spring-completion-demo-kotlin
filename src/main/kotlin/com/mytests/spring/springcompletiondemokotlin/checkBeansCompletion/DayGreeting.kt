package com.mytests.spring.springcompletiondemokotlin.checkBeansCompletion

import org.springframework.stereotype.Service

@Service
class DayGreeting : Greeting {
    override val greetingMessage: String?
        get() = "Hello"

}


