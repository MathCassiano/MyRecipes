package application.payloads.reponses

import com.google.gson.annotations.SerializedName

data class TokenResponse(
    @SerializedName("successful")
    val isSuccessful: Boolean,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("token")
    val token: String? = null
)
