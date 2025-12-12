package org.bldg5

import com.mongodb.ConnectionString
import com.mongodb.MongoClientSettings
import com.mongodb.MongoException
import com.mongodb.client.MongoClient
import com.mongodb.client.MongoClients
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.bson.BsonInt64
import org.bson.Document

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        get(path="/productid/{id}") {
            // call.respondText("Hello World! ${call.parameters["id"]}")

            // Replace the placeholder with your Atlas connection string
            val uri = "mongodb://localhost:27017"


            val mongoClient: MongoClient? = MongoClients.create(
                MongoClientSettings.builder()
                    .applyConnectionString(ConnectionString(uri))
                    .build()
            )

            val database = mongoClient?.getDatabase("admin")
            try {
                // Send a ping to confirm a successful connection
                val command = Document("ping", BsonInt64(1))
                val commandResult = database?.runCommand(command)
                println("Pinged your deployment. You successfully connected to MongoDB!")
                call.respondText("Pinged your deployment. You successfully connected to MongoDB!")
            } catch (me: MongoException) {
                System.err.println(me)
                call.respondText("Failed to ping your deployment. Check the connection string and try again.")
            }
        }






        /* fun getMongoClient(): com.mongodb.client.MongoClient {
            return MongoClients.create("<your-mongodb-connection-string>")
        }

        fun fetchDataFromMongoDB(collection: MongoCollection<Document>): List<Document> {
            // Define your aggregation pipeline stages here
            val pipeline = listOf(
                Aggregates.match(Filters.eq("fieldName", "fieldValue")),
                // Add more pipeline stages as needed
            )

            // Execute the aggregation pipeline
            val result = collection.aggregate(pipeline)

            // Convert the result to a list of documents
            val documents = mutableListOf<Document>()
            result.forEach { document ->
                documents.add(document)
            }

            return documents
        }

        fun main() {
            val client = getMongoClient()
            val database = client.getDatabase("<your-database>")
            val collection = database.getCollection("<your-collection>")

            val documents = fetchDataFromMongoDB(collection)

            for (document in documents) {
                println(document.toJson())
            }

            client.close()
        } */

    }
}
