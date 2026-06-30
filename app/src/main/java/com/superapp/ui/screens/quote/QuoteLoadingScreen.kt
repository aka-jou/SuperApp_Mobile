package com.superapp.ui.screens.quote

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.superapp.ui.navigation.Dest

@Composable
fun QuoteLoadingScreen(nav: NavHostController, listId: String, vm: QuoteViewModel = hiltViewModel()) {
    val state by vm.state.collectAsState()
    LaunchedEffect(listId) { vm.run(listId) }
    LaunchedEffect(state.quoteResponse) {
        val q = state.quoteResponse
        if (q != null) {
            nav.navigate(Dest.results(q.quote_id)) { popUpTo(Dest.QUOTE) { inclusive = true } }
        }
    }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { p ->
        Box(Modifier.padding(p).fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
            if (state.error != null) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("No pudimos cotizar", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        state.error!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(24.dp))
                    Button(onClick = { vm.run(listId) }) { Text("Reintentar") }
                }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(20.dp))
                    Text("Comparando entre cadenas…", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Buscando los mejores precios para tu lista",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}