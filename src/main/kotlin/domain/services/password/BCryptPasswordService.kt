package com.br.domain.services.password

import at.favre.lib.crypto.bcrypt.BCrypt

class BCryptPasswordService {

    fun verifyPassword(password: CharArray, hashedPassword: String): Boolean{
        return BCrypt.verifyer().verify(password, hashedPassword).verified
    }

    fun hashedPassword(const: Int, password: String) : String{
                                                //const: equilibra a questão da segurança quanto desempenho. quanto maior o numero da constante, mais segurança, mas perde desempenho
        return BCrypt.withDefaults().hashToString(const, password.toCharArray()).toString()
    }
}