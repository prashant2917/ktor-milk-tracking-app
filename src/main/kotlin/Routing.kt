package com.swarajya

import com.swarajya.task.routing.routeTaskData
import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        staticResources("/static", "static")
        routeTaskData()

    }
}
