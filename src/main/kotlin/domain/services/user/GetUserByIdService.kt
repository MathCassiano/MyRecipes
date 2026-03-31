package com.br.domain.services.user

import com.br.infra.repository.user.UserReadOnlyRepository
import com.br.infra.repository.user.UserRepository
import domain.entity.User

class GetUserByIdService(
    private val userReadOnlyRepository: UserReadOnlyRepository
) {

    suspend fun getUserById(userId: String): User? {
        return userReadOnlyRepository.findUserById(userId)
    }
}