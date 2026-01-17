package com.mukarit.course

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class CourseController(private val service: CourseService) {
    @PostMapping("/create")
    fun create(@RequestBody courseDto: CreateCourseRequest): Course{
        val course = service.create(Course(courseDto.name, courseDto.price))
        return course
    }

    @GetMapping("/getAll")
    fun getAll(): List<Course> = service.getAll()

    @GetMapping("/getById")
    fun getById(id: Long): Course? = service.getById(id)

    @GetMapping("/getAllByUserId")
    fun getAllByUserId(userId: Long): List<Course> = service.getAllByUserId(userId)

    @PostMapping("/buy")
    fun buy(@RequestBody buyDto: BuyCourseRequest): Course? = service.buy(buyDto.id, buyDto.userId)
}