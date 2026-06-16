package com.example.rankeuca2.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    data object Questions : Routes()

    @Serializable
    data class Options(val questionId: Int) : Routes()
}
