package task.routing

import com.swarajya.task.model.Priority
import com.swarajya.task.model.TaskRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import utils.ApiResponse
import utils.AppConstants
import utils.ErrorData

fun Route.routeGetTaskByPriority() {
    get(AppConstants.Routes.GET_TASK_BY_PRIORITY) {
        val priorityAsText = call.parameters[AppConstants.Params.TASK_PRIORITY]
        if (priorityAsText == null) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.BadRequest.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = String.format(AppConstants.ErrorMessage.INVALID_PARAMETER_TASK_PRIORITY, priorityAsText))))
            return@get
        }
        try {
            val priority = Priority.valueOf(priorityAsText)
            val tasks = TaskRepository.tasksByPriority(priority)
            call.respond(ApiResponse(HttpStatusCode.OK.value, AppConstants.Message.STATUS_SUCCESS, data = tasks))
        } catch (_: IllegalArgumentException) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.BadRequest.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = String.format(AppConstants.ErrorMessage.INVALID_PARAMETER_TASK_PRIORITY, priorityAsText))))
        }
    }
}