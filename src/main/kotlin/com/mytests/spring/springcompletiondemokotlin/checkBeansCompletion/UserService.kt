package com.mytests.spring.springcompletiondemokotlin.checkBeansCompletion

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class UserService {
    @Value("\${user.name:user}")
    var username: String? = null
}
