package com.example.utp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Komponen untuk Ringkasan Pesanan (Order Summary) [cite: 32, 33, 34]
@Composable
fun OrderSummarySection(totalItems: Int, totalPrice: Int) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Ringkasan Pesanan", style = MaterialTheme.typography.titleMedium)
            if (totalItems > 0) {
                Text(text = "Total Item: $totalItems")
                Text(text = "Total Harga: Rp $totalPrice")
            } else {
                Text(text = "No orders yet", color = MaterialTheme.colorScheme.error) // Empty State [cite: 40, 42]
            }
        }
    }
}

// Komponen interaksi tambah/kurang item [cite: 35, 36, 37, 38]
@Composable
fun QuantityController(
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Button(onClick = onDecrease, enabled = quantity > 0) { Text("-") } // Tidak boleh negatif
        Text(text = quantity.toString(), modifier = Modifier.padding(horizontal = 16.dp))
        Button(onClick = onIncrease) { Text("+") }
    }
}