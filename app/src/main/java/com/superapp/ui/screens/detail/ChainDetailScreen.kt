package com.superapp.ui.screens.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.superapp.ui.components.*
import com.superapp.ui.screens.quote.QuoteViewModel
import com.superapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChainDetailScreen(
    nav: NavHostController,
    quoteId: String,
    resultId: String,
    vm: QuoteViewModel = hiltViewModel(),
    locationVm: LocationViewModel = hiltViewModel(),
) {
    val state       by vm.state.collectAsState()
    val locState    by locationVm.state.collectAsState()
    val context     = LocalContext.current

    LaunchedEffect(quoteId) { vm.loadById(quoteId) }
    LaunchedEffect(Unit)    { locationVm.load() }

    val result = state.quoteResponse?.results?.firstOrNull { it.id == resultId }
    val accent = chainColorByName(result?.chain_name ?: "")

    var showMapPicker by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        result?.chain_name ?: "Detalle",
                        style = MaterialTheme.typography.headlineMedium,
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent,
                ),
            )
        },
    ) { p ->
        when {
            state.loading && result == null -> LoadingBlock("Cargando detalle…")
            result == null -> EmptyBlock("Sin detalle", "Vuelve a la pantalla anterior.")
            else -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(p),
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {

                // ── Hero card ─────────────────────────────────────────────
                item {
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        shape = MaterialTheme.shapes.extraLarge,
                        shadowElevation = 10.dp,
                    ) {
                        Column(
                            Modifier
                                .background(
                                    Brush.linearGradient(listOf(accent, accent.copy(alpha = 0.7f)))
                                )
                                .padding(20.dp),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    Modifier
                                        .size(56.dp)
                                        .background(
                                            Color.White.copy(alpha = 0.25f),
                                            MaterialTheme.shapes.large,
                                        ),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        result.chain_name.take(1).uppercase(),
                                        style = MaterialTheme.typography.displayLarge.copy(),
                                        color = Color.White,
                                    )
                                }
                                Spacer(Modifier.width(16.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        result.chain_name,
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = Color.White,
                                    )
                                    Text(
                                        "Disponible en tu zona",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.White.copy(alpha = 0.9f),
                                    )
                                }
                            }
                            Spacer(Modifier.height(16.dp))
                            Row {
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        "Total",
                                        color = Color.White.copy(alpha = 0.85f),
                                        style = MaterialTheme.typography.bodyMedium,
                                    )
                                    Text(
                                        "$" + "%.2f".format(result.total),
                                        style = MaterialTheme.typography.displayLarge,
                                        color = Color.White,
                                    )
                                }
                                if ((result.savings_vs_max ?: 0.0) > 0) {
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            "Ahorras",
                                            color = Color.White.copy(alpha = 0.85f),
                                            style = MaterialTheme.typography.bodyMedium,
                                        )
                                        Text(
                                            "$" + "%.0f".format(result.savings_vs_max),
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = Color.White,
                                        )
                                    }
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Pill(
                                    "${result.items_found}/${result.items_found + result.items_missing} ✓",
                                    bg = Color.White.copy(alpha = 0.25f),
                                    fg = Color.White,
                                )
                            }
                        }
                    }
                }

                // ── Mapa OSM con ubicación actual ─────────────────────────
                item {
                    Spacer(Modifier.height(16.dp))
                    Surface(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .height(180.dp),
                        shape = MaterialTheme.shapes.extraLarge,
                        shadowElevation = 6.dp,
                    ) {
                        if (locState.ready) {
                            OsmMap(
                                centerLat = locState.lat,
                                centerLng = locState.lng,
                                zoom      = 14.0,
                                markers   = listOf(
                                    OsmMarker(
                                        lat      = locState.lat,
                                        lng      = locState.lng,
                                        title    = "Tu ubicación",
                                        subtitle = "Busca ${result.chain_name} cerca de aquí",
                                    )
                                ),
                            )
                        } else {
                            // Placeholder mientras carga el GPS
                            Box(
                                Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center,
                            ) {
                                CircularProgressIndicator(
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "📍 Toca el botón para ver sucursales de ${result.chain_name} cerca de ti",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                }

                // ── Botón Cómo llegar ─────────────────────────────────────
                item {
                    Spacer(Modifier.height(12.dp))
                    Box(Modifier.padding(horizontal = 16.dp)) {
                        PrimaryCta("Cómo llegar 🚗") { showMapPicker = true }
                    }
                    Spacer(Modifier.height(20.dp))
                }

                // ── Dialog Maps / Waze ────────────────────────────────────
                item {
                    if (showMapPicker) {
                        AlertDialog(
                            onDismissRequest = { showMapPicker = false },
                            title   = { Text("¿Con qué app quieres llegar?") },
                            text    = {
                                Text("Abriremos una búsqueda de ${result.chain_name} cerca de ti.")
                            },
                            confirmButton = {
                                TextButton(onClick = {
                                    showMapPicker = false
                                    val query = Uri.encode(result.chain_name)
                                    val intent = Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse("https://www.google.com/maps/search/?api=1&query=$query"),
                                    )
                                    intent.setPackage("com.google.android.apps.maps")
                                    if (intent.resolveActivity(context.packageManager) != null) {
                                        context.startActivity(intent)
                                    } else {
                                        context.startActivity(
                                            Intent(Intent.ACTION_VIEW,
                                                Uri.parse("https://www.google.com/maps/search/?api=1&query=$query"))
                                        )
                                    }
                                }) { Text("Google Maps") }
                            },
                            dismissButton = {
                                TextButton(onClick = {
                                    showMapPicker = false
                                    val query = Uri.encode(result.chain_name)
                                    val wazeIntent = Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse("https://waze.com/ul?q=$query&navigate=yes"),
                                    )
                                    wazeIntent.setPackage("com.waze")
                                    if (wazeIntent.resolveActivity(context.packageManager) != null) {
                                        context.startActivity(wazeIntent)
                                    } else {
                                        context.startActivity(
                                            Intent(Intent.ACTION_VIEW,
                                                Uri.parse("market://details?id=com.waze"))
                                        )
                                    }
                                }) { Text("Waze") }
                            },
                        )
                    }
                }

                // ── Título de productos ───────────────────────────────────
                item {
                    Text(
                        "Productos en este súper",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                    Spacer(Modifier.height(8.dp))
                }

                // ── Lista de productos ────────────────────────────────────
                items(result.items) { item ->
                    Surface(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 1.dp,
                        shadowElevation = 4.dp,
                    ) {
                        Row(
                            Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(item.raw_name, style = MaterialTheme.typography.titleMedium)
                                val statusText = when {
                                    !item.matched -> "❌ No encontrado"
                                    item.match_confidence < 0.86 ->
                                        "≈ Coincidencia probable (${"%.0f".format(item.match_confidence * 100)}%)"
                                    else -> "✓ Coincidencia confirmada"
                                }
                                val statusColor = when {
                                    !item.matched -> MaterialTheme.colorScheme.error
                                    item.match_confidence < 0.86 -> Amber
                                    else -> SaveTeal
                                }
                                Text(
                                    statusText,
                                    color = statusColor,
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    item.subtotal?.let { "$" + "%.2f".format(it) } ?: "—",
                                    style = MaterialTheme.typography.titleMedium,
                                )
                                item.unit_price?.let {
                                    Text(
                                        "$${"%.2f".format(it)} c/u",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }
        }
    }
}

private fun chainColorByName(name: String): Color {
    val n = name.lowercase()
    return when {
        "guadalajara" in n || "farmacia" in n -> Color(0xFFE53935)
        "chedraui"    in n                    -> Color(0xFF1565C0)
        "walmart"     in n                    -> Color(0xFF0071CE)
        "soriana"     in n                    -> Color(0xFFE30613)
        "heb"         in n                    -> Color(0xFFD60014)
        "comer"       in n                    -> Color(0xFF008C45)
        "costco"      in n                    -> Color(0xFFE32726)
        "aurrera"     in n || "bodega" in n   -> Color(0xFFE60012)
        else                                  -> Color(0xFF1565C0)
    }
}