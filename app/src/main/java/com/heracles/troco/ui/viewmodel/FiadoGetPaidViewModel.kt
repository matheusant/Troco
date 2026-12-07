package com.heracles.troco.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.heracles.troco.ui.screen.fiado.FiadoGetPaidUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FiadoGetPaidViewModel @Inject constructor(): ViewModel() {

    private val _paidValue = MutableStateFlow("")

    private val _amount = MutableStateFlow(5525L)

    private val _obs = MutableStateFlow("")

    private val _isLoading = MutableStateFlow(false)

    val uiState = combine(
        _paidValue,
        _obs,
        _isLoading,
        _amount
    ) { valuePaid, obs, loading, amount ->
        FiadoGetPaidUiState(
            amount = amount,
            valuePaid = valuePaid,
            obs = obs,
            isLoading = loading
        )
    }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            FiadoGetPaidUiState()
        )

    fun onValuePaidChange(value: String) {
        val amount = _amount.value
        val paid = value.toLongOrNull()

        _paidValue.value = when {
            paid == null -> value
            paid > amount -> amount.toString()
            else -> value
        }
    }

    fun onObsChange(value: String) {
        _obs.value = value
    }

    fun onAddPaidValue(value: Long) {
        val amount = _amount.value
        val currentPaid = _paidValue.value.toLongOrNull() ?: 0L

        val newValue = (currentPaid + value).coerceAtMost(amount)

        _paidValue.value = newValue.toString()
    }
}