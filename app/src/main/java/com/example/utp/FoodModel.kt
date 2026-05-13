package com.example.utp

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.mutableStateListOf

// Data model untuk makanan
data class FoodItem(
    val id: Int,
    val name: String,
    val price: Int,
    var quantity: Int = 0
)

// Data in-memory sebagai sumber data aplikasi [cite: 3, 16]
object FoodDataSource {
    val menuList = mutableStateListOf(
        FoodItem(1, "Nasi Goreng Special", 25000),
        FoodItem(2, "Ayam Bakar Madu", 30000),
        FoodItem(3, "Es Teh Manis", 5000),
        FoodItem(4, "Sate Ayam 10 Tusuk", 22000),
        FoodItem(5, "Mie Goreng Jawa", 18000)
    )
}