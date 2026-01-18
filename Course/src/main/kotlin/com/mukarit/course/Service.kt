package com.mukarit.course

import org.springframework.stereotype.Service

interface CourseService {
    fun getAll(): List<Course>
    fun getById(id: Long): Course?
    fun create(course: Course): Course
    fun trash(id: Long): Course?
    fun getAllByUserId(userId: Long): List<Course>
    fun buy(id: Long, userId: Long): Course?
}

@Service
class CourseServiceImpl(private val repository: CourseRepository): CourseService {
    override fun getAll(): List<Course> = repository.findAllNotDeleted()

    override fun getById(id: Long): Course? = repository.findByIdAndDeletedFalse(id)

    override fun create(course: Course): Course  = repository.save(course)

    override fun trash(id: Long): Course?  = repository.trash(id)

    override fun getAllByUserId(userId: Long): List<Course> = repository.findByUserId(userId)

    override fun buy(id: Long, userId: Long): Course? {
        val course = repository.findByIdAndDeletedFalse(id) ?: return null
        course.userId = userId
        return repository.save(course)
    }

}
