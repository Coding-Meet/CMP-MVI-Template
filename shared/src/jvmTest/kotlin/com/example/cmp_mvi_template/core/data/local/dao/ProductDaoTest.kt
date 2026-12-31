package com.example.cmp_mvi_template.core.data.local.dao

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.cmp_mvi_template.core.data.local.AppDatabase
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProductDaoTest {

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
    fun productDao_insertQueryAndDeleteFavorites() = runTest {
        val dao = database.productDao()
        val product = ProductEntity(
            id = 10,
            title = "Calvin Klein CK One",
            description = "Classic fragrance",
            category = "fragrances",
            price = 49.99,
            discountPercentage = 5.0,
            rating = 4.4,
            stock = 20,
            brand = "Calvin Klein",
            thumbnail = "https://example.com/ck.png",
            images = "https://example.com/ck.png"
        )

        dao.insertProduct(product)
        assertTrue(dao.isProductFavorite(10))
        assertEquals(listOf(product), dao.getAllFavoriteProducts().first())
        assertEquals(product, dao.getProductById(10))

        dao.deleteProductById(10)
        assertFalse(dao.isProductFavorite(10))
        assertNull(dao.getProductById(10))
    }
}
