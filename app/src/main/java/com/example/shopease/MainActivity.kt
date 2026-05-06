package com.example.shopease

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shopease.ui.screens.CartScreen
import com.example.shopease.ui.screens.HomeScreen
import com.example.shopease.ui.screens.ProductDetailScreen
import com.example.shopease.ui.theme.ShopEaseTheme
import com.example.shopease.viewmodel.ShopViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShopEaseTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    ShopEaseApp()
                }
            }
        }
    }
}

@Composable
fun ShopEaseApp() {
    val navController = rememberNavController()
    val viewModel: ShopViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                viewModel      = viewModel,
                onProductClick = { id -> navController.navigate("product/$id") },
                onCartClick    = { navController.navigate("cart") }
            )
        }
        composable(
            route = "product/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { back ->
            val id = back.arguments?.getInt("productId") ?: return@composable
            ProductDetailScreen(
                productId  = id,
                viewModel  = viewModel,
                onBack     = { navController.popBackStack() },
                onCartClick = { navController.navigate("cart") }
            )
        }
        composable("cart") {
            CartScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }
    }
}
