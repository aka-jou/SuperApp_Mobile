package com.superapp.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.superapp.util.LocationProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LocationState(
    val lat: Double = 20.5888,   // fallback: Querétaro centro
    val lng: Double = -100.3899,
    val ready: Boolean = false,
)

@HiltViewModel
class LocationViewModel @Inject constructor(
    private val location: LocationProvider,
) : ViewModel() {

    private val _state = MutableStateFlow(LocationState())
    val state = _state.asStateFlow()

    fun load() = viewModelScope.launch {
        val loc = runCatching { location.lastKnown() }.getOrNull()
        _state.value = LocationState(
            lat   = loc?.latitude  ?: 20.5888,
            lng   = loc?.longitude ?: -100.3899,
            ready = true,
        )
    }
}