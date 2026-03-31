package com.br.plugins

import com.br.application.routes.usersRoutes
import com.br.domain.services.user.AddUserService
import com.br.domain.services.user.GetProfileUserService
import com.br.domain.services.user.LoginUserService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.application.install
import io.ktor.server.routing.Routing
import io.ktor.server.routing.routing
import org.koin.ktor.ext.inject

fun Application.configureRouting() {

    val addUserService by inject<AddUserService>()
    val loginUserService by inject<LoginUserService>()

    val getProfileUserService by inject<GetProfileUserService>()

    routing {
        usersRoutes(addUserService, loginUserService, getProfileUserService )
    }
}
