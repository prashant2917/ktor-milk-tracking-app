package task.routing

import com.swarajya.task.model.TaskRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import utils.ApiResponse
import utils.AppConstants

fun Route.routeGetAllTask() {
    get(AppConstants.Routes.GET_ALL_TASK) {
        val tasks = TaskRepository.getAllTasks()
        call.respond(ApiResponse(HttpStatusCode.OK.value, AppConstants.Message.STATUS_SUCCESS, data = tasks))
    }
}