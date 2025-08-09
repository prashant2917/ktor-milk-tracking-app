package utils

object AppConstants {

   object Routes {
       const val TASKS_DATA = "/tasksData"
       const val GET_ALL_TASK ="/taskList"
       const val GET_TASK_BY_NAME = "/byName/{${Params.TASK_NAME}}"
       const val GET_TASK_BY_PRIORITY = "/byPriority/{${Params.TASK_PRIORITY}}"
       const val ADD_TASK = "/addTask"
       const val DELETE_TASK = "deleteTask/{${Params.TASK_NAME}}"

   }

    object Params {
        const val TASK_NAME = "taskName"
        const val TASK_PRIORITY = "taskPriority"
    }

    object Message {
        const val STATUS_SUCCESS = "SUCCESS"
        const val STATUS_FAIL = "FAIL"
        const val TASK_ADDED_SUCCESS = "Task added Successfully"
        const val TASK_DELETED_SUCCESS = "Task deleted Successfully"


    }

    object ErrorMessage {
        const val DUPLICATE_TASK_NAME = "%s task already exist"
        const val INVALID_PARAMETER_TASK_NAME = "Invalid parameter %s for ${Params.TASK_NAME}"
        const val TASK_NOT_FOUND = "%s task not found"
        const val INVALID_PARAMETER_TASK_PRIORITY = "Invalid parameter %s for ${Params.TASK_NAME}"
        const val UNABLE_TO_DELETE_TASK = "Unable to delete task %s"

    }

}