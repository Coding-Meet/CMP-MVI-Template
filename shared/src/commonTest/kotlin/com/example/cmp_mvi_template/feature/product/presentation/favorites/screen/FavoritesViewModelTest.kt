package com.example.cmp_mvi_template.feature.product.presentation.favorites.screen

import com.example.cmp_mvi_template.fakes.FakeProductRepository
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import com.example.cmp_mvi_template.feature.product.domain.usecase.GetFavoriteProductsUseCase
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
class FavoritesViewModelTest {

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
    fun favoritesViewModel_loadsRemovesAndEmitsNavigationEffect() = runTest(testDispatcher) {
        val repo = FakeProductRepository()
        val product = Product(id = 3, title = "Powder Canister", price = 14.99)
        repo.addToFavorites(product)

        val viewModel = FavoritesViewModel(
            getFavoriteProductsUseCase = GetFavoriteProductsUseCase(repo),
            toggleFavoriteProductUseCase = ToggleFavoriteProductUseCase(repo)
        )

        val stateJob = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        assertEquals(listOf(product), viewModel.state.value.favoriteProducts)
        assertFalse(viewModel.state.value.isLoading)

        viewModel.handleEvent(FavoritesEvent.RemoveFromFavorites(product))
        advanceUntilIdle()
        assertTrue(viewModel.state.value.favoriteProducts.isEmpty())

        var effect: FavoritesEffect? = null
        val effectJob = launch { effect = viewModel.effect.first() }
        advanceUntilIdle()

        viewModel.handleEvent(FavoritesEvent.NavigateToProductDetails(3))
        advanceUntilIdle()
        assertEquals(FavoritesEffect.NavigateToDetails(3), effect)

        stateJob.cancel()
        effectJob.cancel()
    }
}
