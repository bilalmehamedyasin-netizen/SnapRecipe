package com.example.snaprecipe.data.repository

import com.example.snaprecipe.data.remote.RetrofitClient
import com.example.snaprecipe.utils.Constants
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class RecipeRepository {

    suspend fun analyzeImage(base64Image: String, language: String): String {

        val json = """
        {
          "contents": [{
            "parts": [
              {
                "text": "You are a professional chef. Identify the dish, list ingredients with exact quantities, provide clear step-by-step instructions, and suggest 1 variation. Please provide the entire response in $language."
              },
              {
                "inline_data": {
                  "mime_type": "image/jpeg",
                  "data": "$base64Image"
                }
              }
            ]
          }]
        }
        """.trimIndent()

        val body = json.toRequestBody("application/json".toMediaType())

        return try {
            val response = RetrofitClient.api.analyzeImage(
                Constants.API_KEY,
                body
            )

            if (response.isSuccessful) {
                val responseBody = response.body()?.string()
                if (responseBody != null) {
                    val jsonObject = JSONObject(responseBody)
                    val candidates = jsonObject.getJSONArray("candidates")
                    val content = candidates.getJSONObject(0).getJSONObject("content")
                    val parts = content.getJSONArray("parts")
                    parts.getJSONObject(0).getString("text")
                } else {
                    "Error: Empty response"
                }
            } else {
                "Error: ${response.code()} ${response.message()}\n${response.errorBody()?.string()}"
            }
        } catch (e: Exception) {
            "Error: ${e.localizedMessage}"
        }
    }
}
