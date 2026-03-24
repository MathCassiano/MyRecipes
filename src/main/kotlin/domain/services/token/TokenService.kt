package com.br.domain.services.token

import ch.qos.logback.core.spi.ErrorCodes
import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import com.auth0.jwt.exceptions.JWTVerificationException
import com.br.util.Constants

class TokenService {

    private val issuer = "MyRecipesServer"
    private val realm = "project.recipes"
    private val audience = "MyRecipesApp"
    private val jwtSecret = System.getenv(Constants.SECRET)
    private val algorithm: Algorithm = Algorithm.HMAC256(jwtSecret)

    private val verifier = JWT.require(algorithm)
        .withIssuer(issuer)
        .withAudience(audience)
        .build()

    fun realm() = realm
    fun audicences() = audience
    fun verifier(): JWTVerifier = verifier

    fun generatedToken(userId: String): String {
        return try {
            JWT.create()
                .withSubject(userId)
                .withAudience(audience)
                .withIssuer(issuer)
                .sign(algorithm)
        }catch (ex: JWTVerificationException){
            throw IllegalArgumentException(util.ErrorCodes.TOKEN_GENERATION_ERROR.message)
        }
    }

    fun retrieveIdByToken(token: String): String {
        return try {
            val decodedJwt = JWT.require(algorithm)
                .withAudience(audience)
                .withIssuer()
                .build()
                .verify(token)
            decodedJwt.subject

        }catch (ex: JWTVerificationException){
            throw IllegalArgumentException(util.ErrorCodes.INVALID_TOKEN.message)
        }
    }
}