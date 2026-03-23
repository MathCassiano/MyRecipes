package com.br.infra.repository.user

import com.br.util.Constants
import com.br.util.ErrorCodes
import com.mongodb.MongoException
import com.mongodb.client.model.Filters
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import domain.entity.User
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.bson.types.ObjectId
import org.slf4j.LoggerFactory

class UserRepository(
    mongoDatabase: MongoDatabase
): UserWriteOnlyRepository, UserReadOnlyRepository {

    private val logger = LoggerFactory.getLogger(UserRepository::class.java)
    private val usersCollection = mongoDatabase.getCollection<User>(Constants.COLLECTION_NAME_USERS)

    override suspend fun insertUser(user: User): Boolean {
        try {
            return usersCollection.insertOne(user).wasAcknowledged()
        }catch (ex: Exception){
            when(ex){
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
            }
        }
        return false
    }

    override suspend fun findUserById(userId: String): User? {
        try {
            val filter = Filters.eq("_id", ObjectId(userId))
            val result = usersCollection.find(filter).firstOrNull()
            return result
        }catch (ex: Exception){
            when(ex){
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
            }
        }
        return null
    }

    override suspend fun findUserById(userIds: List<String>): List<User> {
        try {
            val objectIds = userIds.map { ObjectId(it) }
                                            //`in`: propriedade para selecionar documentos onde o valor do campo está dentro de uma lista de valores. filtrando documeto na coleção de userCollection em que o campo id está em uma lista de ids
            return usersCollection.find(Filters.`in`("_id", objectIds)).toList()

        }catch (ex: Exception){
            when(ex){
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
            }
        }
        return emptyList()
    }

    override suspend fun checkIfUserExists(email: String): Boolean {
        try {                                                                           //fornecendo o nome da propriedade como uma string para o mongdb
                val count = usersCollection.countDocuments(Filters.eq(User::email.name, email))
                return count > 0
        }catch (ex: Exception){
            when(ex){
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
            }
        }
        return false
    }

    override suspend fun checkIfUserExistsReturn(email: String): User? {
        try {
            return usersCollection.find(Filters.eq(User::email.name, email)).firstOrNull()
        }catch (ex: Exception){
            when(ex){
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${ex.message}", ex)
            }
        }
        return null
    }
}
