package com.example.shopease.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.shopease.data.CartItem
import com.example.shopease.data.Product
import com.example.shopease.data.sampleProducts

class ShopViewModel : ViewModel() {

    val products: List<Product> = sampleProducts
    val categories = listOf("All", "Tops", "Bottoms", "Dresses", "Outerwear", "Bags")
    val selectedCategory = mutableStateOf("All")

    private val _cart = mutableStateListOf<CartItem>()
    val cart: List<CartItem> get() = _cart

    fun filteredProducts(): List<Product> =
        if (selectedCategory.value == "All") products
        else products.filter { it.category == selectedCategory.value }

    fun getProductById(id: Int): Product? = products.find { it.id == id }

    fun addToCart(product: Product) {
        val existing = _cart.find { it.product.id == product.id }
        if (existing != null) {
            val index = _cart.indexOf(existing)
            _cart[index] = existing.copy(quantity = existing.quantity + 1)
        } else {
            _cart.add(CartItem(product = product))
        }
    }

    fun increase(item: CartItem) {
        val index = _cart.indexOf(item)
        if (index != -1) _cart[index] = item.copy(quantity = item.quantity + 1)
    }

    fun decrease(item: CartItem) {
        val index = _cart.indexOf(item)
        if (index != -1) {
            if (item.quantity > 1) _cart[index] = item.copy(quantity = item.quantity - 1)
            else _cart.removeAt(index)
        }
    }

    fun remove(item: CartItem) = _cart.remove(item)

    fun cartTotal(): Double = _cart.sumOf { it.product.price * it.quantity }

    fun cartCount(): Int = _cart.sumOf { it.quantity }
}
