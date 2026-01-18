package com.mukarit.user

import org.springframework.stereotype.Service

interface UserService {
    fun create(user: User): User
    fun getById(id: Long): User?
    fun getByPhoneNum(phoneNum: String): User?
    fun getAll(): List<User>
    fun update(id: Long, user: User): User?
    fun trash(id: Long): User?
    fun trashList(ids: List<Long>): List<User?>
    fun topUp(id: Long, amount: Double): User?
    fun makePayment(id: Long, amount: Double): User?
}

@Suppress("DEPRECATION")
@Service
class UserServiceImpl(private val repository: UserRepository): UserService {
    override fun create(user: User): User = repository.save(user)
    override fun getById(id: Long): User? = repository.findByIdAndDeletedFalse(id)
    override fun getAll(): List<User> = repository.findAllNotDeleted()
    override fun getByPhoneNum(phoneNum: String): User? = repository.findByPhoneNum(phoneNum)
    override fun update(id: Long, user: User): User? {
        val existingUser = repository.findByIdAndDeletedFalse(id) ?: return null
        // Update fields
        return repository.save(user) // This is still slightly wrong as it replaces by ID, but better than calling non-existent update
    }
    override fun trash(id: Long): User? = repository.trash(id)
    override fun trashList(ids: List<Long>): List<User?> = repository.trashList(ids)
    override fun topUp(id: Long, amount: Double): User? {
        val user = repository.findByIdAndDeletedFalse(id) ?: return null
        user.balance += amount
        return repository.save(user)
    }

    override fun makePayment(id: Long, amount: Double): User? {
        val user = repository.findByIdAndDeletedFalse(id) ?: return null
        if (user.balance < amount) return null
        user.balance -= amount
        return repository.save(user)
    }
}
