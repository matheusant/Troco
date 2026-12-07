package com.heracles.troco.ui.screen.fiado

data class FiadoGetPaidUiState(
    val amount: Long = 0L,
    val valuePaid: String = "",
    val obs: String = "",
    val isLoading: Boolean = false,
)
