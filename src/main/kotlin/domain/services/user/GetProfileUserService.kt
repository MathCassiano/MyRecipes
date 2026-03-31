package com.br.domain.services.user

import com.br.application.mappers.toUserResponse
import com.br.application.payloads.reponses.UserResponse
import com.br.infra.repository.user.UserReadOnlyRepository
import domain.entity.User

class GetProfileUserService(
    private val userReadOnlyRepository: UserReadOnlyRepository
) {

    suspend fun getProfileUserById(userId: String): UserResponse {
        val userModel = userReadOnlyRepository.findUserById(userId)
        return userModel.toUserResponse()
    }
}
