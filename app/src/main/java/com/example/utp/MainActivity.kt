package com.example.utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodOrderingApp()
        }
    }
}

@Composable
fun FoodOrderingApp() {
    val navController = rememberNavController()
    // State management: Menggunakan data in-memory yang reactive [cite: 9, 12, 15]
    val foodList = FoodDataSource.menuList

    // Navigation Compose
    NavHost(navController = navController, startDestination = "menu") {

        // Route: menu [cite: 45]
        composable("menu") {
            MenuListScreen(
                items = foodList,
                onItemClick = { id -> navController.navigate("detail/$id") },
                onIncrease = { id ->
                    val index = foodList.indexOfFirst { it.id == id }
                    foodList[index] = foodList[index].copy(quantity = foodList[index].quantity + 1)
                },
                onDecrease = { id ->
                    val index = foodList.indexOfFirst { it.id == id }
                    if (foodList[index].quantity > 0) {
                        foodList[index] = foodList[index].copy(quantity = foodList[index].quantity - 1)
                    }
                }
            )
        }

        // Route: detail/{itemId} [cite: 46]
        composable(
            route = "detail/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId")
            val selectedItem = foodList.find { it.id == itemId }

            MenuDetailScreen(
                item = selectedItem,
                onIncrease = {
                    val index = foodList.indexOfFirst { it.id == itemId }
                    foodList[index] = foodList[index].copy(quantity = foodList[index].quantity + 1)
                },
                onDecrease = {
                    val index = foodList.indexOfFirst { it.id == itemId }
                    if (foodList[index].quantity > 0) {
                        foodList[index] = foodList[index].copy(quantity = foodList[index].quantity - 1)
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}