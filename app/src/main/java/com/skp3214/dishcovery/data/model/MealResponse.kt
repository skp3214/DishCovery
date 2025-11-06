package com.skp3214.dishcovery.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class MealResponse(
    @SerialName("meals")
    val meals: List<Meal>? = null
)