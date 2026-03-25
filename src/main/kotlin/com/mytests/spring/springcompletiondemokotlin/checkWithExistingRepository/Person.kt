package com.mytests.spring.springcompletiondemokotlin.checkWithExistingRepository

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private val id: Int? = null

    var firstname: String? = null
    var lastname: String? = null
    var age: Int = 0
    var occupation: String? = null


}

