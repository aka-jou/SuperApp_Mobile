package com.superapp.ui.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.superapp.data.api.dto.ProductDto
import com.superapp.ui.navigation.Dest
import com.superapp.ui.screens.list.ListsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    nav: NavHostController,
    listId: String,
    vm: SearchViewModel = hiltViewModel(),
    listsVm: ListsViewModel = hiltViewModel(),
) {
    val state by vm.state.collectAsState()
    val listState by listsVm.editor.collectAsState()

    LaunchedEffect(listId) { listsVm.loadEditor(listId) }

    val terms = remember(listState.list?.items) {
        (listState.list?.items ?: emptyList()).map { it.raw_name }.distinct()
    }
    LaunchedEffect(terms) { if (terms.isNotEmpty()) vm.searchTerms(terms) }

    // Lista observable de productIds seleccionados (selección libre, múltiple)
    val selected = remember { mutableStateListOf<String>() }
    val selectedCount = selected.size

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { p ->
        Box(Modifier.padding(p).fillMaxSize()) {
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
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
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atras")
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        Text(
                            "Paso 1 de 2",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.weight(1f))
                        Spacer(Modifier.size(40.dp))
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Productos encontrados",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Selecciona los productos que quieres cotizar.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                }

                if (state.loading && state.groups.isEmpty()) {
                    item {
                        Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                }

                state.groups.forEach { group ->
                    item(key = "h_${group.term}") {
                        Row(
                            Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                "BUSCASTE ",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                letterSpacing = 1.5.sp
                            )
                            Text(
                                "\"${group.term}\"",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.weight(1f))
                            val cuenta = group.matches.size
                            Text(
                                "$cuenta ${if (cuenta == 1) "coincidencia" else "coincidencias"}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    items(
                        items = group.matches,
                        key = { product: ProductDto -> "${group.term}_${product.id ?: product.name}" }
                    ) { product ->
                        val pid: String = product.id ?: product.name
                        val isSelected = selected.contains(pid)
                        ProductMatchCard(
                            product = product,
                            selected = isSelected,
                            onClick = {
                                if (isSelected) selected.remove(pid)
                                else selected.add(pid)
                            },
                        )
                    }

                    if (group.matches.isEmpty()) {
                        item(key = "empty_${group.term}") {
                            Text(
                                "Sin coincidencias",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 8.dp),
                            )
                        }
                    }
                }
            }

            Button(
                onClick = { nav.navigate(Dest.quote(listId)) },
                enabled = selectedCount > 0,
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(20.dp)
                    .height(60.dp),
            ) {
                Text(
                    "Cotizar $selectedCount ${if (selectedCount == 1) "producto" else "productos"}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
private fun ProductMatchCard(
    product: ProductDto,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val subtitle = listOfNotNull(
        product.size?.let { "$it${product.unit ?: ""}" },
        product.brand,
    ).joinToString(" - ")

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (selected)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.surface,
        tonalElevation = if (selected) 0.dp else 1.dp,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
    ) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    product.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (selected)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurface
                )
                if (subtitle.isNotBlank()) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (selected)
                            MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (selected) {
                Icon(
                    Icons.Filled.CheckCircle,
                    contentDescription = "Seleccionado",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp),
                )
            } else {
                Spacer(Modifier.size(28.dp))
            }
        }
    }
}