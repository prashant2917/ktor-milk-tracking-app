package utils

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    val statusCode: Int,
    val statusMessage: String,
    val data: T? = null,
    val errorData: ErrorData? = null
)