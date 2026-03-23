package com.br.di

import com.br.util.Constants
import com.mongodb.kotlin.client.coroutine.MongoClient
import org.koin.dsl.module

object DatabaseModule {

    val module = module{

        single {

            val client = MongoClient.create(connectionString =

                System.getenv(Constants.MONGODB_URI_LOCAL ))

            client.getDatabase(databaseName =

                System.getenv(Constants.DATABASE_NAME))

        }

    }

}
