package com.mytests.spring.springcompletiondemokotlin.checkWithExistingRepository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface PersonRepository : JpaRepository<Person, Int> {
    @Query("select e from Person e where e.firstname = :name and e.lastname = :surname")
    fun getByNameAndSurname(name: String?, surname: String?): MutableList<Person?>?

    fun findPeopleByAgeAfterAndLastname(
        ageAfter: Int,
        lastname: String
    ): MutableList<Person>

}
