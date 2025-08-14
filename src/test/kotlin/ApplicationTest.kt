package com.swarajya

import com.swarajya.task.model.Priority
import com.swarajya.task.model.Task
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.testing.*
import utils.ApiResponse
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class ApplicationTest {

    @Test
    fun taskCanBeFoundByPriority() = testApplication {
        application {
            module()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }

        val response = client.get("/tasksData/byPriority/Medium")
        val results = response.body<ApiResponse<List<Task>>>()
        assertEquals(HttpStatusCode.OK, response.status)

        val expectedTaskNames = listOf("gardening", "painting")
        val actualTaskNames = results.data?.map(Task::name)
        assertContentEquals(expectedTaskNames, actualTaskNames)
    }

    @Test
    fun invalidPriorityProduces400() = testApplication {
        application {
            module()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/tasksData/byPriority/Invalid")
        val results = response.body<ApiResponse<Task>>()
        assertEquals(HttpStatusCode.BadRequest.value, results.statusCode)
    }

    @Test
    fun unusedPriorityProducesEmpty() = testApplication {
        application {
            module()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/tasksData/byPriority/Vital")
        val results = response.body<ApiResponse<List<Task>>>()
        val size = results.data?.size
        assertEquals(HttpStatusCode.OK.value, results.statusCode)
        assertEquals(0, size)
    }

    @Test
    fun newTasksCanBeAdded() = testApplication {
        application {
            module()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }

        val task = Task("swimming", "Go to the beach", Priority.Low)
        val addTaskResponse = client.post("/tasksData/addTask") {
            header(
                HttpHeaders.ContentType,
                ContentType.Application.Json
            )

            setBody(task)
        }
        val addTaskResponseResult = addTaskResponse.body<ApiResponse<Task>>()
        assertEquals(HttpStatusCode.OK.value, addTaskResponseResult.statusCode)

        val getTaskResponse = client.get("/tasksData/taskList")
        val getTaskResponseResult = getTaskResponse.body<ApiResponse<List<Task>>>()
        assertEquals(HttpStatusCode.OK.value, getTaskResponseResult.statusCode)

        val taskNames = getTaskResponseResult.data
            ?.map { it.name }

        assertEquals(true, taskNames?.contains("swimming"))
    }
}
