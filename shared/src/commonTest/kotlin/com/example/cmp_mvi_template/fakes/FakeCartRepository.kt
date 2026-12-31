package com.example.cmp_mvi_template.fakes

import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.EmptyResult
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItem
import com.example.cmp_mvi_template.feature.cart.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class FakeCartRepository : CartRepository {

    private val itemsFlow = MutableStateFlow<List<CartItem>>(emptyList())

    override fun getCartItems(): Flow<List<CartItem>> = itemsFlow

    override fun getCartTotalCount(): Flow<Int> =
        itemsFlow.map { items -> items.sumOf { it.quantity } }

    override suspend fun addToCart(cartItem: CartItem): EmptyResult<DataError.Local> {
        itemsFlow.update { current ->
            val existing = current.firstOrNull { it.id == cartItem.id }
            if (existing != null) {
                current.map {
                    if (it.id == cartItem.id) it.copy(quantity = it.quantity + cartItem.quantity) else it
                }
            } else {
                current + cartItem
            }
        }
        return ResultWrapper.Success(Unit)
    }

    override suspend fun updateQuantity(productId: Int, quantity: Int): EmptyResult<DataError.Local> {
        itemsFlow.update { current ->
            if (quantity <= 0) {
                current.filterNot { it.id == productId }
            } else {
                current.map { if (it.id == productId) it.copy(quantity = quantity) else it }
            }
        }
        return ResultWrapper.Success(Unit)
    }

    override suspend fun removeFromCart(productId: Int): EmptyResult<DataError.Local> {
        itemsFlow.update { current -> current.filterNot { it.id == productId } }
        return ResultWrapper.Success(Unit)
    }

    override suspend fun clearCart(): EmptyResult<DataError.Local> {
        itemsFlow.value = emptyList()
        return ResultWrapper.Success(Unit)
    }
}
