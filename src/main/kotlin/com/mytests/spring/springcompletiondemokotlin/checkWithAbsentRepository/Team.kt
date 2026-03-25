package com.mytests.spring.springcompletiondemokotlin.checkWithAbsentRepository

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private val id: Int? = null

    var title: String? = null
    var description: String? = null
    var size: Int = 0



}

