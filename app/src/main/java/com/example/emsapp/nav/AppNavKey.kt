package com.example.emsapp.nav

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface AppNavKey : NavKey {
    @Serializable
    object Home : AppNavKey
    @Serializable
    object Items: AppNavKey
}