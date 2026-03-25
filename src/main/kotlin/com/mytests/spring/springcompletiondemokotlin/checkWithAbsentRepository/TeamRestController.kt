package com.mytests.spring.springcompletiondemokotlin.checkWithAbsentRepository

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/teams")
class TeamRestController {
    @GetMapping("/test")
    fun test(): MutableList<Team?>? {
        return null
    }
}
