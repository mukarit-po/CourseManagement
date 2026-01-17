package com.mukarit.user

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController(private val service: UserService){

    @PostMapping("/create")
    fun create(@RequestBody user: CreateUserRequest): User {
        val user1 = User(user.name, user.phoneNum, 0.0)
        return service.create(user1)
    }

    @GetMapping("/getAll")
    fun get(): List<User> = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): UserDto?{
        val user = service.getById(id) ?: return null
        return UserDto(user.id, user.name, user.phoneNum)

    }

    @GetMapping("/getByPhoneNum/{phoneNum}")
    fun getByPhoneNum(@PathVariable phoneNum: String): User? = service.getByPhoneNum(phoneNum)

    @PostMapping("/topUp")
    fun topUp(@RequestBody user: TopUpRequest): User? = service.topUp(user.id, user.amount)

    @PostMapping("/makePayment")
    fun makePayment(@RequestBody user: TopUpRequest): User? = service.makePayment(user.id, user.amount)
}