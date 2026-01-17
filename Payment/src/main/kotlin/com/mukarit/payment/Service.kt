package com.mukarit.payment

import org.springframework.stereotype.Service

interface PaymentService {
    fun buyCourse(courseId: Long, userId: Long): Payment
}

@Service
class PaymentServiceImpl(private val userFeignClient: UserFeignClient, private val courseFeignClient: CourseFeignClient, private val paymentRepository: PaymentRepository): PaymentService {
    override fun buyCourse(courseId: Long, userId: Long): Payment{
        val courseDto = courseFeignClient.getById(courseId)
        // Check payment first - if this fails, we haven't marked the course as bought yet
        userFeignClient.makePayment(PaymentRequest(userId, courseDto.price))
        // Then mark the course as bought
        courseFeignClient.buy(BuyCourseRequest(courseId, userId))
        val payment = Payment(courseDto.price, courseId, userId)
        return paymentRepository.save(payment)
    }
}