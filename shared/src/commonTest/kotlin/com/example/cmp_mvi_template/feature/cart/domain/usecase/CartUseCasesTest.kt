package com.example.cmp_mvi_template.feature.cart.domain.usecase

import com.example.cmp_mvi_template.fakes.FakeCartRepository
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItem
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CartUseCasesTest {

    @Test
    fun cartUseCases_addUpdateRemoveClearAndCount() = runTest {
        val repo = FakeCartRepository()
        val addToCart = AddToCartUseCase(repo)
        val updateQty = UpdateCartQuantityUseCase(repo)
        val remove = RemoveFromCartUseCase(repo)
        val clear = ClearCartUseCase(repo)
        val getItems = GetCartItemsUseCase(repo)
        val getCount = GetCartCountUseCase(repo)

        val item = CartItem(id = 1, title = "Mascara", price = 10.0, quantity = 2)
        addToCart(item)
        assertEquals(2, getCount().first())
        assertEquals(1, getItems().first().size)

        updateQty(1, 5)
        assertEquals(5, getCount().first())

        remove(1)
        assertTrue(getItems().first().isEmpty())

        addToCart(item)
        clear()
        assertEquals(0, getCount().first())
    }
}
