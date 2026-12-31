package com.example.cmp_mvi_template.feature.product.presentation.product_details.screen

import androidx.lifecycle.SavedStateHandle
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.fakes.FakeCartRepository
import com.example.cmp_mvi_template.fakes.FakeProductRepository
import com.example.cmp_mvi_template.feature.cart.domain.usecase.AddToCartUseCase
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import com.example.cmp_mvi_template.feature.product.domain.usecase.CheckIfProductFavoriteUseCase
import com.example.cmp_mvi_template.feature.product.domain.usecase.GetProductDetailsUseCase
import com.example.cmp_mvi_template.feature.product.domain.usecase.ToggleFavoriteProductUseCase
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
class ProductDetailsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun productDetailsViewModel_loadsProductTogglesFavoriteAndAddsToCart() = runTest(testDispatcher) {
        val product = Product(id = 7, title = "Chanel Coco Noir", price = 129.99)
        val productRepo = FakeProductRepository().apply {
            productByIdResult = ResultWrapper.Success(product)
        }
        val cartRepo = FakeCartRepository()

        val viewModel = ProductDetailsViewModel(
            savedStateHandle = SavedStateHandle(mapOf("productId" to 7)),
            getProductDetailsUseCase = GetProductDetailsUseCase(productRepo),
            toggleFavoriteProductUseCase = ToggleFavoriteProductUseCase(productRepo),
            checkIfProductFavoriteUseCase = CheckIfProductFavoriteUseCase(productRepo),
            addToCartUseCase = AddToCartUseCase(cartRepo)
        )

        val stateJob = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        assertEquals(product, viewModel.state.value.product)
        assertFalse(viewModel.state.value.isFavorite)
        assertFalse(viewModel.state.value.isLoading)

        viewModel.handleEvent(ProductDetailsEvent.ToggleFavorite)
        advanceUntilIdle()
        assertTrue(viewModel.state.value.isFavorite)

        viewModel.handleEvent(ProductDetailsEvent.AddToCart)
        advanceUntilIdle()
        assertEquals(1, cartRepo.getCartTotalCount().first())

        var effect: ProductDetailsEffect? = null
        val effectJob = launch { effect = viewModel.effect.first() }
        advanceUntilIdle()
        viewModel.handleEvent(ProductDetailsEvent.NavigateBack)
        advanceUntilIdle()
        assertEquals(ProductDetailsEffect.NavigateBack, effect)

        stateJob.cancel()
        effectJob.cancel()
    }
}
