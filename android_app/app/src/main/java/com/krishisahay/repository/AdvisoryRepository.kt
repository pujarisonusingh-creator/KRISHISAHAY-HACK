package com.krishisahay.repository

import com.krishisahay.api.ApiService
import com.krishisahay.api.ChatRequest
import com.krishisahay.api.ImageRequest

class AdvisoryRepository(private val apiService: ApiService) {

    suspend fun getAdvice(question: String, language: String = "en") =
        apiService.chat(ChatRequest(question, language))

    suspend fun detectDisease(base64Image: String) =
        apiService.detectDisease(ImageRequest(base64Image))

    suspend fun getCropPrices() = apiService.getCropPrices()

    suspend fun getLabourList() = apiService.getLabourList()
}
