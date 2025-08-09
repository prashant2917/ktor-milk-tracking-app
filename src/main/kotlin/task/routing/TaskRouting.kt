package com.swarajya.task.routing

import utils.AppConstants
import io.ktor.server.routing.*
import task.routing.routeDeleteTask
import task.routing.routeGetAllTask
import task.routing.routeGetTaskByName
import task.routing.routeGetTaskByPriority
import task.routing.routePostAddTask

fun Route.routeTaskData() {

    route(AppConstants.Routes.TASKS_DATA) {
        routeGetAllTask()
        routeGetTaskByName()
        routeGetTaskByPriority()
        routePostAddTask()
        routeDeleteTask()


    }
}