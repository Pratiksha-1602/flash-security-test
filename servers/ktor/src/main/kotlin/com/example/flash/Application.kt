package com.example.flash

import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.apache.logging.log4j.LogManager

private val logger = LogManager.getLogger("FlashApplication")

fun main() {
    logger.info("Starting Flash HTTP Server...")

    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        configurePlugins()
        configureRouting()
    }.start(wait = true)
}

fun Application.configurePlugins() {
    install(ContentNegotiation) {
        json()
    }
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(
                text = "500: ${cause.message}",
                status = HttpStatusCode.InternalServerError
            )
        }
    }
}

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello World! Flash is running.", ContentType.Text.Plain)
        }

        get("/health") {
            call.respondText("OK", ContentType.Text.Plain)
        }

        get("/info") {
            call.respond(
                mapOf(
                    "app" to "flash",
                    "status" to "running",
                    "version" to "1.0.0"
                )
            )
        }
    }
}
