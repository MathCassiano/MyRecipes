package infra.repository.user

import application.payloads.AuthUserRequest
import application.payloads.reponses.TokenResponse
import com.br.domain.services.password.BCryptPasswordService
import com.br.domain.services.token.TokenService
import com.br.infra.repository.user.UserReadOnlyRepository
import com.br.infra.repository.user.UserRepository
import domain.validations.AuthUserRequestValidation
import util.ErrorCodes

class LoginUserService(
    private val userReadOnlyRepository: UserReadOnlyRepository,
    private val authUserRequestValidation: AuthUserRequestValidation,
    private val tokenService: TokenService,
    private val bCryptPasswordService: BCryptPasswordService
) {

    suspend fun loginUser(request: AuthUserRequest): TokenResponse{

        val tokenResponse = authUserRequestValidation.validator(request)
        if(!tokenResponse.isSuccessful){
            return tokenResponse
        }

        //Checando se o usuário existe
        val userModel = userReadOnlyRepository.checkIfUserExistsReturn(request.email)
            ?: return TokenResponse(isSuccessful = false, message = ErrorCodes.USER_EMAIL_NOT_FOUND.message)


        val hashedPassword = userModel.password
        val verifyPassword= bCryptPasswordService.verifyPassword(request.password.toCharArray(), hashedPassword)

        if(verifyPassword){
            val token = tokenService.generatedToken(userId = userModel.id)
            return TokenResponse(isSuccessful = true, message = ErrorCodes.LOGIN_SUCCESS.message, token = token)
        }else{
           return TokenResponse(isSuccessful = false, message = ErrorCodes.INCORRECT_PASSWORD.message)
        }
    }
}