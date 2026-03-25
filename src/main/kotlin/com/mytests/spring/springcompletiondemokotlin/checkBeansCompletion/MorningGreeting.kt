package com.mytests.spring.springcompletiondemokotlin.checkBeansCompletion

import org.springframework.stereotype.Service

@Service
class MorningGreeting : Greeting {
    override val greetingMessage: String?
        get() = "Good morning"
}


