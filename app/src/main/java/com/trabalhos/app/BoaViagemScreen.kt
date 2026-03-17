package com.trabalhos.app

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class BoaViagemItem(
    val label: String,
    val icon: ImageVector
)

val boaViagemItems = listOf(
    BoaViagemItem("Novo Gasto",     Icons.Default.AddShoppingCart),
    BoaViagemItem("Nova Viagem",    Icons.Default.FlightTakeoff),
    BoaViagemItem("Minhas viagens", Icons.Default.Luggage),
    BoaViagemItem("Configurações",  Icons.Default.Settings)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BoaViagemScreen(onNavigateBack: () -> Unit = {}) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BoaViagem", color = Color.White, fontWeight = FontWeight.Medium) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1565C0))
            )
        },
        containerColor = Color(0xFF1976D2)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            boaViagemItems.chunked(2).forEach { rowItems ->
                Row(modifier = Modifier.weight(1f)) {
                    rowItems.forEach { item ->
                        BoaViagemCard(
                            item = item,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BoaViagemCard(
    item: BoaViagemItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxHeight()
            .padding(1.dp)
            .background(Color(0xFF1976D2))
            .clickable { onClick() }
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                tint = Color.White,
                modifier = Modifier.size(52.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = item.label,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
