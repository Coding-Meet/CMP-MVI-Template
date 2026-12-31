package com.example.cmp_mvi_template.feature.cart.presentation.screen

import com.example.cmp_mvi_template.fakes.FakeCartRepository
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItem
import com.example.cmp_mvi_template.feature.cart.domain.usecase.ClearCartUseCase
import com.example.cmp_mvi_template.feature.cart.domain.usecase.GetCartItemsUseCase
import com.example.cmp_mvi_template.feature.cart.domain.usecase.RemoveFromCartUseCase
import com.example.cmp_mvi_template.feature.cart.domain.usecase.UpdateCartQuantityUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class CartViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel(repo: FakeCartRepository): CartViewModel {
        return CartViewModel(
            getCartItemsUseCase = GetCartItemsUseCase(repo),
            updateCartQuantityUseCase = UpdateCartQuantityUseCase(repo),
            removeFromCartUseCase = RemoveFromCartUseCase(repo),
            clearCartUseCase = ClearCartUseCase(repo)
        )
    }

    @Test
    fun cartViewModel_loadsItemsUpdatesQuantityAndChecksOut() = runTest(testDispatcher) {
        val repo = FakeCartRepository()
        repo.addToCart(CartItem(id = 1, title = "Lipstick", price = 20.0, discountPercentage = 10.0, quantity = 1))
        val viewModel = createViewModel(repo)

        val collectJob = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        assertEquals(1, viewModel.state.value.cartItems.size)
        assertFalse(viewModel.state.value.isLoading)

        // Increase quantity
        viewModel.handleEvent(CartEvent.IncreaseQuantity(productId = 1, currentQuantity = 1))
        advanceUntilIdle()
        assertEquals(2, viewModel.state.value.cartItems.first().quantity)

        // Checkout clears cart and shows dialog
        viewModel.handleEvent(CartEvent.Checkout)
        advanceUntilIdle()
        assertTrue(viewModel.state.value.cartItems.isEmpty())
        assertTrue(viewModel.state.value.showCheckoutSuccessDialog)

        // Dismiss dialog
        viewModel.handleEvent(CartEvent.DismissCheckoutDialog)
        advanceUntilIdle()
        assertFalse(viewModel.state.value.showCheckoutSuccessDialog)

        collectJob.cancel()
    }

    @Test
    fun cartViewModel_emitsNavigateToDetailsEffect() = runTest(testDispatcher) {
        val repo = FakeCartRepository()
        val viewModel = createViewModel(repo)

        var receivedEffect: CartEffect? = null
        val effectJob = launch {
            receivedEffect = viewModel.effect.first()
        }
        advanceUntilIdle()

        viewModel.handleEvent(CartEvent.NavigateToProductDetails(productId = 42))
        advanceUntilIdle()

        assertEquals(CartEffect.NavigateToDetails(42), receivedEffect)
        effectJob.cancel()
    }
}
