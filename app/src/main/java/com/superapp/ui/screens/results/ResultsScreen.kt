package com.superapp.ui.screens.results

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.superapp.data.api.dto.QuoteResultDto
import com.superapp.ui.components.*
import com.superapp.ui.navigation.Dest
import com.superapp.ui.screens.quote.ProductLine
import com.superapp.ui.screens.quote.QuoteViewModel
import com.superapp.ui.screens.quote.toProductLines

private val StockGreen = Color(0xFF16A34A)
private val StockAmber = Color(0xFFF59E0B)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(nav: NavHostController, quoteId: String, vm: QuoteViewModel = hiltViewModel()) {
    val state by vm.state.collectAsState()
    LaunchedEffect(quoteId) { vm.loadById(quoteId) }

    val results = state.quoteResponse?.results ?: emptyList()
    val sorted = results.sortedBy { it.total }
    val best = sorted.firstOrNull()
    val others = if (sorted.size > 1) sorted.drop(1) else emptyList()

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { p ->
        Box(Modifier.padding(p).fillMaxSize()) {
            when {
                state.loading && results.isEmpty() -> LoadingBlock("Cargando resultados…")
                state.error != null -> ErrorBlock(state.error!!) { vm.loadById(quoteId) }
                results.isEmpty() -> EmptyBlock("Sin resultados", "No encontramos cadenas para esta lista.")
                else -> {
                    val lines = best?.toProductLines() ?: emptyList()

                    LazyColumn(
                        Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        item {
                            Row(
                                Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 2.dp,
                                    modifier = Modifier.size(40.dp).clickable { nav.popBackStack() },
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                                    }
                                }
                                Spacer(Modifier.weight(1f))
                                Text("Paso 2 de 2", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.weight(1f))
                                Spacer(Modifier.size(40.dp))
                            }
                        }

                        best?.let { b -> item { HeroCard(b) } }

                        if (lines.isNotEmpty() && best != null) {
                            item { SectionHeader("01", "PRODUCTOS Y DISPONIBILIDAD") }
                            item { ProductsCard(lines, best.total) }
                        }

                        if (others.isNotEmpty()) {
                            item { SectionHeader("02", "OTRAS CADENAS") }
                            items(others, key = { it.id }) { r ->
                                OtherChainCard(r, bestTotal = best?.total ?: r.total) {
                                    nav.navigate(Dest.detail(quoteId, r.id))
                                }
                            }
                        }
                    }

                    best?.let { b ->
                        Button(
                            onClick = { nav.navigate(Dest.detail(quoteId, b.id)) },
                            shape = RoundedCornerShape(28.dp),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .padding(20.dp)
                                .height(60.dp),
                        ) {
                            Text("Aceptar y ver sucursal", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroCard(r: QuoteResultDto) {
    Surface(shape = RoundedCornerShape(28.dp), shadowElevation = 8.dp, modifier = Modifier.fillMaxWidth()) {
        Box(
            Modifier.background(
                Brush.linearGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f),
                    )
                )
            )
        ) {
            Column(Modifier.padding(24.dp)) {
                Text("✨ MEJOR COTIZACIÓN", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.85f), letterSpacing = 2.sp)
                Spacer(Modifier.height(10.dp))
                Text(r.chain_name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(Modifier.height(2.dp))
                Text("📍 ${r.store_name ?: "Sucursal cercana"}", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.85f))
                Spacer(Modifier.height(20.dp))
                Text("TOTAL", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.85f), letterSpacing = 1.5.sp)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text("$" + "%.2f".format(r.total), style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Bold, color = Color.White)
                    if ((r.savings_vs_max ?: 0.0) > 0) {
                        Spacer(Modifier.width(16.dp))
                        Column(Modifier.padding(bottom = 8.dp)) {
                            Text("AHORRAS", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.85f), letterSpacing = 1.sp)
                            Text("−$" + "%.2f".format(r.savings_vs_max), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(number: String, label: String) {
    Row(
        Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(number, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(8.dp))
        Box(Modifier.width(24.dp).height(1.dp).background(MaterialTheme.colorScheme.outlineVariant))
        Spacer(Modifier.weight(1f))
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, letterSpacing = 1.5.sp)
    }
}

@Composable
private fun ProductsCard(lines: List<ProductLine>, total: Double) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column {
            lines.forEachIndexed { i, line ->
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(line.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (line.detail.isNotBlank()) {
                                Text(line.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.width(8.dp))
                            }
                            val color = if (line.available) StockGreen else StockAmber
                            Box(Modifier.size(8.dp).background(color, CircleShape))
                            Spacer(Modifier.width(4.dp))
                            Text(line.statusLabel, style = MaterialTheme.typography.bodySmall, color = color)
                        }
                    }
                    Text("$" + "%.2f".format(line.price), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                if (i < lines.lastIndex) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            }
            Row(
                Modifier.fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.06f))
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("TOTAL", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, letterSpacing = 1.sp)
                Spacer(Modifier.weight(1f))
                Text("$" + "%.2f".format(total), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun OtherChainCard(r: QuoteResultDto, bestTotal: Double, onClick: () -> Unit) {
    val delta = r.total - bestTotal
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
    ) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(r.chain_name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text(
                    "${r.store_name ?: "Sucursal"} · ${r.items_found} de ${r.items_found + r.items_missing} disponibles",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("$" + "%.2f".format(r.total), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                if (delta > 0) {
                    Text("+$" + "%.2f".format(delta), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}