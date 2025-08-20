package com.mitchelle.dressphere.data.repository

import com.mitchelle.dressphere.data.local.CartDao
import com.mitchelle.dressphere.data.model.CartItem
import kotlinx.coroutines.flow.Flow

class CartRepository(private val cartDao: CartDao) {

    fun getCartItems(): Flow<List<CartItem>> = cartDao.getCartItems()

    fun getTotalPrice(): Flow<Double?> = cartDao.getTotalPrice()

    suspend fun addToCart(item: CartItem) = cartDao.insertCartItem(item)

    suspend fun updateCartItem(item: CartItem) = cartDao.updateCartItem(item)

    suspend fun removeFromCart(item: CartItem) = cartDao.deleteCartItem(item)

    suspend fun clearCart() = cartDao.clearCart()
}
