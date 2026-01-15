package com.bugmuxi.demumu.network

import retrofit2.http.Body
import retrofit2.http.POST

interface EmailService {
    @POST("send-alert")
    suspend fun sendAlertEmail(@Body request: AlertEmailRequest): AlertEmailResponse
}

data class AlertEmailRequest(
    val userName: String,
    val emergencyContacts: List<String>,
    val daysNotCheckedIn: Int
)

data class AlertEmailResponse(
    val success: Boolean,
    val message: String
)

