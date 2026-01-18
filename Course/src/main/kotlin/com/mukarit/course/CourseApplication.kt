package com.mukarit.course

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.client.discovery.EnableDiscoveryClient
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@SpringBootApplication
@EnableDiscoveryClient
@EnableJpaRepositories(repositoryBaseClass = BaseRepositoryImpl::class)
class CourseApplication

fun main(args: Array<String>) {
    runApplication<CourseApplication>(*args)
}
