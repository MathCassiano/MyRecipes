package com.br.infra.repository.user

import domain.entity.User

interface UserReadOnlyRepository {

    suspend fun findUserById(userId: String): User?
    suspend fun findUserById(userIds: List<String>): List<User>
    suspend fun checkIfUserExists(email: String): Boolean
    suspend fun checkIfUserExistsReturn(email: String): User?

}