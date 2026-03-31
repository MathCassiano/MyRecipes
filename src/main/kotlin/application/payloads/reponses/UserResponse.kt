package com.br.application.payloads.reponses

import com.google.gson.annotations.SerializedName

data class UserResponse(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("phone_number")
    val phone: String,
    @SerializedName("created_at")
    val createdAt: String,
)
