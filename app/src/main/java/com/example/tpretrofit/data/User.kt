package com.example.tpretrofit.data

import com.google.gson.annotations.SerializedName

data class User (@SerializedName("id") val id: Int? = null,
                 @SerializedName("name") val name: String?=null,
                 @SerializedName("email") val email: String?=null
)