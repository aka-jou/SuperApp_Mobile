package com.superapp.ui.screens.quote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.superapp.data.api.dto.QuoteRequestDto
import com.superapp.data.api.dto.QuoteResponseDto
import com.superapp.data.api.dto.QuoteResultDto
import com.superapp.data.repository.QuoteRepository
import com.superapp.util.LocationProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuoteUiState(
    val loading: Boolean = false,
    val error: String? = null,
    val quoteResponse: QuoteResponseDto? = null,
)

/** Modelo de UI para la sección "Productos y disponibilidad". */
data class ProductLine(
    val name: String,
    val detail: String,        // "1 L", "680 g", "18 pz"
    val available: Boolean,    // true = En existencia, false = Últimas piezas
    val statusLabel: String,
    val price: Double,
)

@HiltViewModel
class QuoteViewModel @Inject constructor(
    private val repo: QuoteRepository,
    private val location: LocationProvider,
) : ViewModel() {
    private val _state = MutableStateFlow(QuoteUiState())
    val state = _state.asStateFlow()

    fun run(listId: String, strategy: String = "best_balance") = viewModelScope.launch {
        _state.value = QuoteUiState(loading = true)
        val loc = runCatching { location.lastKnown() }.getOrNull()
        runCatching {
            repo.quote(QuoteRequestDto(
                shopping_list_id = listId,
                user_lat = loc?.latitude ?: 0.0,
                user_lng = loc?.longitude ?: 0.0,
                strategy = strategy,
            ))
        }
            .onSuccess { _state.value = QuoteUiState(quoteResponse = it) }
            .onFailure { _state.value = QuoteUiState(error = it.message ?: "Error de cotización") }
    }

    /** Re-cargar resultados por id de cotización (usado por ResultsScreen). */
    fun loadById(quoteId: String) = viewModelScope.launch {
        _state.value = QuoteUiState(loading = true)
        runCatching { repo.get(quoteId) }
            .onSuccess { _state.value = QuoteUiState(quoteResponse = it) }
            .onFailure { _state.value = QuoteUiState(error = it.message ?: "Error cargando resultados") }
    }
}

/**
 * Mapea un resultado de cotización a las líneas que pinta la UI.
 *
 * TODO: cuando tu QuoteResultDto/QuoteResponseDto traiga el desglose por producto
 * (nombre, cantidad, disponibilidad y precio por cadena), mapéalo aquí.
 * Mientras devuelva vacío, la sección "Productos y disponibilidad" simplemente no se muestra.
 *
 * Ejemplo, asumiendo que el DTO tuviera un campo `lines`:
 *
 * return lines.map {
 *     ProductLine(
 *         name = it.product_name,
 *         detail = it.qty_label,
 *         available = it.in_stock,
 *         statusLabel = if (it.in_stock) "En existencia" else "Últimas piezas",
 *         price = it.price,
 *     )
 * }
 */
fun QuoteResultDto.toProductLines(): List<ProductLine> = emptyList()