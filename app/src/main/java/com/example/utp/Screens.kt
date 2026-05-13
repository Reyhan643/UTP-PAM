package com.example.utp

import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 1. Menu List Screen [cite: 18, 19]
@Composable
fun MenuListScreen(
    items: List<FoodItem>,
    onItemClick: (Int) -> Unit,
    onIncrease: (Int) -> Unit,
    onDecrease: (Int) -> Unit
) {
    val totalItems = items.sumOf { it.quantity }
    val totalPrice = items.sumOf { it.quantity * it.price }

    Column {
        OrderSummarySection(totalItems, totalPrice)

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(items) { item ->
                ListItem(
                    modifier = Modifier.clickable { onItemClick(item.id) }, // Interaksi klik [cite: 24]
                    headlineContent = { Text(item.name) }, // Nama makanan [cite: 21]
                    supportingContent = { Text("Harga: Rp ${item.price}") }, // Harga [cite: 22]
                    trailingContent = {
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Pesanan: ${item.quantity}") // Jumlah pesanan [cite: 23]
                            QuantityController(
                                quantity = item.quantity,
                                onIncrease = { onIncrease(item.id) },
                                onDecrease = { onDecrease(item.id) }
                            )
                        }
                    }
                )
                HorizontalDivider()
            }
        }
    }
}

// 2. Menu Detail Screen [cite: 25, 26]
@Composable
fun MenuDetailScreen(
    item: FoodItem?,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onBack: () -> Unit
) {
    if (item == null) {
        Text("Produk tidak ditemukan")
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = item.name, style = MaterialTheme.typography.headlineMedium) // [cite: 28]
        Text(text = "Harga: Rp ${item.price}", style = MaterialTheme.typography.titleLarge) // [cite: 29]
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Jumlah Pesanan: ${item.quantity}") // [cite: 30]

        QuantityController(
            quantity = item.quantity,
            onIncrease = onIncrease,
            onDecrease = onDecrease
        )

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onBack) { Text("Kembali ke Menu") }
    }
}