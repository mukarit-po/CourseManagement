package com.mukarit.payment

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class PaymentController(private val paymentService: PaymentService) {
    @PostMapping("/buy")
    fun buyCourse(@RequestBody payment: PaymentDto): Payment? = paymentService.buyCourse(payment.courseId, payment.userId)
}