package com.turingalan.examen.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object Destinations {
    @Serializable
    data object Search

    @Serializable
    data object Results

    @Serializable
    data class Details(val bookId: Int)
}
