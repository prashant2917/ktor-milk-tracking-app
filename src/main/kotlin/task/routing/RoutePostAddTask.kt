package task.routing

import com.swarajya.task.model.Priority
import com.swarajya.task.model.Task
import com.swarajya.task.model.TaskRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import kotlinx.serialization.SerializationException
import utils.ApiResponse
import utils.AppConstants
import utils.ErrorData

fun Route.routePostAddTask() {
    post(AppConstants.Routes.ADD_TASK) {
        try {
            val task = call.receive<Task>()
            val result =  TaskRepository.addTask(task)
            if(result) {
                call.respond(ApiResponse(HttpStatusCode.OK.value, AppConstants.Message.STATUS_SUCCESS, data = task))
            }
            else {
                call.respond(ApiResponse(HttpStatusCode.NotFound.value, AppConstants.Message.STATUS_FAIL, data = null, ErrorData(errorMessage = String.format(AppConstants.ErrorMessage.DUPLICATE_TASK_NAME, task.name))))
            }
        } catch (ex: IllegalStateException) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.BadRequest.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = ex.message.toString())))
        } catch (ex: SerializationException) {
            call.respond(ApiResponse(statusCode = HttpStatusCode.BadRequest.value, statusMessage = AppConstants.Message.STATUS_FAIL, data = null, errorData = ErrorData(errorMessage = ex.message.toString())))
        }

    }
}