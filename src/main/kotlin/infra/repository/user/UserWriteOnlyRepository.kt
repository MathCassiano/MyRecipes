package com.br.infra.repository.user

import domain.entity.User

interface UserWriteOnlyRepository {

    suspend fun insertUser(user: User): Boolean
}