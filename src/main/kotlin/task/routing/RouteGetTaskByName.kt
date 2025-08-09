package task.routing

import com.swarajya.task.model.TaskRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import utils.ApiResponse
import utils.AppConstants
import utils.ErrorData

fun Route.routeGetTaskByName() {
    get(AppConstants.Routes.GET_TASK_BY_NAME) {
        val name = call.parameters[AppConstants.Params.TASK_NAME]
        if (name == null) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.BadRequest.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = AppConstants.ErrorMessage.INVALID_PARAMETER_TASK_NAME)))
            return@get
        }
        val task = TaskRepository.taskByName(name)
        if (task == null) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.NotFound.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = String.format(AppConstants.ErrorMessage.TASK_NOT_FOUND, name))))
            return@get
        }
        call.respond(ApiResponse(HttpStatusCode.OK.value, AppConstants.Message.STATUS_SUCCESS, data = task))
    }
}