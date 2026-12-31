package com.example.cmp_mvi_template.core.data.local.dao

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.cmp_mvi_template.core.data.local.AppDatabase
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItemEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CartDaoTest {

    private lateinit var database: AppDatabase

    @BeforeTest
    fun setUp() {
        database = Room.inMemoryDatabaseBuilder<AppDatabase>()
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }

    @AfterTest
    fun tearDown() {
        database.close()
    }

    @Test
    fun cartDao_insertUpdateQuantityCountAndClear() = runTest {
        val dao = database.cartDao()
        val item = CartItemEntity(
            id = 5,
            title = "Eyeshadow Palette",
            price = 19.99,
            discountPercentage = 10.0,
            thumbnail = "https://example.com/palette.png",
            quantity = 2
        )

        dao.insertCartItem(item)
        assertEquals(2, dao.getCartTotalCount().first())
        assertEquals(1, dao.getAllCartItems().first().size)

        dao.updateQuantity(id = 5, quantity = 4)
        assertEquals(4, dao.getCartTotalCount().first())

        dao.clearCart()
        assertEquals(0, dao.getCartTotalCount().first())
        assertTrue(dao.getAllCartItems().first().isEmpty())
    }
}
