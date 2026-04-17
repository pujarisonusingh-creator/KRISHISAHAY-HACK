package com.krishisahay.api

import com.krishisahay.models.Crop
import com.krishisahay.models.Farmer
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

// Request / Response data classes

data class ChatRequest(val question: String, val language: String = "en")
data class ChatResponse(val answer: String)
data class ImageRequest(val image_base64: String)
data class DiseaseResponse(
    val disease: String,
    val treatment: String,
    val fertilizer: String,
    val irrigation: String
)

interface ApiService {

    @POST("chat")
    suspend fun chat(@Body request: ChatRequest): ChatResponse

    @POST("detect-disease")
    suspend fun detectDisease(@Body request: ImageRequest): DiseaseResponse

    @GET("crop-prices")
    suspend fun getCropPrices(): List<Crop>

    @GET("labour")
    suspend fun getLabourList(): List<Farmer>
}
