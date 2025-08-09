package task.routing

import com.swarajya.task.model.TaskRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import utils.ApiResponse
import utils.AppConstants
import utils.ErrorData

fun Route.routeDeleteTask() {
    delete(AppConstants.Routes.DELETE_TASK) {
        val taskName = call.parameters[AppConstants.Params.TASK_NAME]
        if(taskName == null) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.BadRequest.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = AppConstants.ErrorMessage.INVALID_PARAMETER_TASK_NAME)))
            return@delete
        }
        val task = TaskRepository.taskByName(taskName)
        if(TaskRepository.removeTask(taskName)){
            call.respond(ApiResponse(HttpStatusCode.OK.value, AppConstants.Message.STATUS_SUCCESS, data = task))
        }
        else {
            call.respond(ApiResponse(HttpStatusCode.NotFound.value, AppConstants.Message.STATUS_FAIL, data = null, ErrorData(errorMessage = String.format(AppConstants.ErrorMessage.TASK_NOT_FOUND, taskName))))
        }

    }
}
