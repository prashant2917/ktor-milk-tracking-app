package utils

import kotlinx.serialization.Serializable

@Serializable
data class ErrorData(val errorMessage:String)