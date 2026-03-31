package com.br.domain.extensions

import com.br.domain.exceptions.UserAuthenticationNotFoundException
import domain.entity.User
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationCall
import io.ktor.server.auth.authentication
import io.ktor.server.plugins.NotFoundException
import util.ErrorCodes

fun ApplicationCall.getUserAuthenticaiton(): String{
    val userModel = authentication.principal<User>()

    if(userModel != null){
        return userModel.id
    }else{
        throw UserAuthenticationNotFoundException(ErrorCodes.USER_NOT_LOGGED_IN.message)
    }
}