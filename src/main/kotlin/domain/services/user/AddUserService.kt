package com.br.domain.services.user

import com.br.application.payloads.reponses.SimpleResponse
import com.br.application.payloads.requests.AddUserRequest
import com.br.domain.services.password.BCryptPasswordService
import com.br.domain.validations.AddValidationUserRequest
import com.br.infra.repository.user.UserReadOnlyRepository
import com.br.infra.repository.user.UserWriteOnlyRepository
import com.br.util.Constants
import com.br.util.ErrorCodes
import domain.entity.User
import org.slf4j.LoggerFactory
import util.SuccessCodes

class AddUserService(
    private val addValidationUserRequest: AddValidationUserRequest,
    private val bCryptPasswordService: BCryptPasswordService,
    private val userWriteOnlyRepository: UserWriteOnlyRepository,
    private val userReadOnlyRepository: UserReadOnlyRepository
)
{
    private val logger = LoggerFactory.getLogger("AddUserService")


    suspend fun addUser(addUserRequest: AddUserRequest): SimpleResponse {
        val simpleResponse = addValidationUserRequest.validator(addUserRequest)

        if(!simpleResponse.isSuccessful){
            return simpleResponse
        }

        if(userReadOnlyRepository.checkIfUserExists(addUserRequest.email)){
            return SimpleResponse(isSuccessful = false, message = ErrorCodes.EMAIL_ALREADY_USED.message)
        }

        val hashedPassword = bCryptPasswordService.hashedPassword(Constants.COST_FACTOR, addUserRequest.password)

        return try {
            val user = User(
                name = addUserRequest.name,
                email = addUserRequest.email,
                password = hashedPassword,
                phone = addUserRequest.phone
            )
            val result = userWriteOnlyRepository.insertUser(user)
            if(result) SimpleResponse(
                isSuccessful = true,
                message = SuccessCodes.REGISTRATION_COMPLETED.message ?: "Sucesso"
            )
            else SimpleResponse(isSuccessful = false, message = ErrorCodes.REGISTRATION_ERROR.message ?: "Erro")
        } catch (e: Exception) {
            logger.error("Erro ao registrar usuário", e) // <<<<< imprime stacktrace completo
            SimpleResponse(isSuccessful = false, message = "Erro: ${e.message}")
        }
    }
}