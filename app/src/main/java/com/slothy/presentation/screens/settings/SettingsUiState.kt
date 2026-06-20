package com.slothy.presentation.screens.settings

import com.slothy.domain.model.UserProfile

data class SettingsUiState(
    val targetSteps: String = "10000",
    val themeMode: String = "system",
    val userProfile: UserProfile? = null,
    val isLoading: Boolean = false,
    val isGenerating: Boolean = false,
    val showSuccessMessage: Boolean = false,
    val successMessage: String = "",
    val showClearConfirmDialog: Boolean = false,
    val userName: String = ""
)
