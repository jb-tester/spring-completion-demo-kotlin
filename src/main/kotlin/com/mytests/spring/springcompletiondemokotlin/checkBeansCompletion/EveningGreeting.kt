package com.mytests.spring.springcompletiondemokotlin.checkBeansCompletion

import org.springframework.stereotype.Service

@Service
class EveningGreeting : Greeting {
    override val greetingMessage: String?
        get() = "Good night"
}


