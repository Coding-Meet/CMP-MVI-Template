package com.example.cmp_mvi_template.feature.cart.data.repository

import androidx.sqlite.SQLiteException
import com.example.cmp_mvi_template.core.data.local.dao.CartDao
import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItem
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CartRepositoryImplTest {

    private class FakeCartDao : CartDao {
        private val items = MutableStateFlow<List<CartItemEntity>>(emptyList())
        var throwSqlError = false

        override fun getAllCartItems(): Flow<List<CartItemEntity>> = items

        override suspend fun getCartItemById(id: Int): CartItemEntity? =
            items.value.firstOrNull { it.id == id }

        override suspend fun insertCartItem(item: CartItemEntity) {
            if (throwSqlError) throw SQLiteException("Disk full")
            items.update { it + item }
        }

        override suspend fun updateQuantity(id: Int, quantity: Int) {
            if (throwSqlError) throw SQLiteException("Disk full")
            items.update { list -> list.map { if (it.id == id) it.copy(quantity = quantity) else it } }
        }

        override suspend fun deleteCartItemById(id: Int) {
            if (throwSqlError) throw SQLiteException("Disk full")
            items.update { list -> list.filterNot { it.id == id } }
        }

        override suspend fun clearCart() {
            if (throwSqlError) throw SQLiteException("Disk full")
            items.value = emptyList()
        }

        override fun getCartTotalCount(): Flow<Int> =
            items.map { list -> list.sumOf { it.quantity } }
    }

    @Test
    fun cartRepositoryImpl_incrementsExistingQuantityAndDeletesWhenZero() = runTest {
        val dao = FakeCartDao()
        val repo = CartRepositoryImpl(dao)

        val item = CartItem(id = 7, title = "Serum", price = 25.0, quantity = 1)
        repo.addToCart(item)
        repo.addToCart(item.copy(quantity = 2))

        assertEquals(3, repo.getCartItems().first().single().quantity)

        repo.updateQuantity(7, 0)
        assertTrue(repo.getCartItems().first().isEmpty())
    }

    @Test
    fun cartRepositoryImpl_mapsSQLiteExceptionToDiskFull() = runTest {
        val dao = FakeCartDao().apply { throwSqlError = true }
        val repo = CartRepositoryImpl(dao)

        val result = repo.addToCart(CartItem(id = 1, title = "Test", price = 5.0))
        assertTrue(result is ResultWrapper.Error)
        assertEquals(DataError.Local.DISK_FULL, result.error)
    }
}
