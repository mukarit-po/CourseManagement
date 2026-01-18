package com.mukarit.payment

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody

@FeignClient("user")
interface UserFeignClient{
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): UserDto

    @PostMapping("/makePayment")
    fun makePayment(@RequestBody user: PaymentRequest): UserDto?
}

@FeignClient("course")
interface CourseFeignClient{
    @GetMapping("/getById/{id}")
    fun getById(@PathVariable id: Long): CourseDto

    @PostMapping("/buy")
    fun buy(@RequestBody buyDto: BuyCourseRequest): CourseDto?
}