package com.mytests.spring.springcompletiondemokotlin.checkWithExistingRepository

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/person")
class PersonRestController(private val personRepository: PersonRepository) {
    @get:GetMapping("/all")
    val all: MutableList<Person?>
        get() = personRepository.findAll()

    @GetMapping("/byNames/{name}+{surname}")
    fun getByNamesAndSurname(@PathVariable name: String?, @PathVariable surname: String?): MutableList<Person?>? {
        return personRepository.getByNameAndSurname(name, surname)
    }

    @GetMapping("/allStudents")
    fun allStudents(): MutableList<Person?>?
    {
     return personRepository.findAll()
    }
}
