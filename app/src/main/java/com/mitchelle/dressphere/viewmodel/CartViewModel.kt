package com.mitchelle.dressphere.ui.screens.cart

import androidx.lifecycle.ViewModel
import com.mitchelle.dressphere.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

// Cart Item model
data class CartItem(
    val id: String,
    val name: String,
    val quantity: Int,
    val price: Double,
    val imageRes: Int
)

// ViewModel for Cart
class CartViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow(
        listOf(
            CartItem("1", "Swimsuit", 2, 699.99, R.drawable.suitgirl1),
            CartItem("2", "Beach Hat", 1, 459.99, R.drawable.hat1)
        )
    )
    val cartItems: StateFlow<List<CartItem>> = _cartItems

    private val _totalPrice = MutableStateFlow(2 * 699.99 + 459.99)
    val totalPrice: StateFlow<Double> = _totalPrice


    fun removeItem(item: CartItem) {
        _cartItems.value = _cartItems.value.filter { it.id != item.id }
        _totalPrice.value = _cartItems.value.sumOf { it.price * it.quantity }
    }


}
