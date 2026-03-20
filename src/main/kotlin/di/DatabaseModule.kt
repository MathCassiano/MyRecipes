package com.br.di

import com.br.util.Constants.MONGODB_DATABASE_NAME
import com.br.util.Constants.MONGODB_URI_LOCAL
import com.mongodb.kotlin.client.coroutine.MongoClient
import org.koin.dsl.module
import kotlin.math.sin

object DatabaseModule {

    val module = module{
        single {
            val client = MongoClient.create(System.getenv(MONGODB_URI_LOCAL))
            client.getDatabase(System.getenv(MONGODB_DATABASE_NAME))
        }
    }
}