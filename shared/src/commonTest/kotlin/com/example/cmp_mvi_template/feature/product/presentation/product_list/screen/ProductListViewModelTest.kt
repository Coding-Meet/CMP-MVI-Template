package com.example.cmp_mvi_template.feature.product.presentation.product_list.screen

import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.fakes.FakeProductRepository
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductCategory
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductSortOption
import com.example.cmp_mvi_template.feature.product.domain.usecase.GetCategoriesUseCase
import com.example.cmp_mvi_template.feature.product.domain.usecase.GetProductListUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ProductListViewModelTest {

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
    fun productListViewModel_loadsCategoriesFiltersAndDebouncesSearch() = runTest(testDispatcher) {
        val categories = listOf(ProductCategory("beauty", "Beauty"))
        val repo = FakeProductRepository().apply {
            categoriesResult = ResultWrapper.Success(categories)
        }
        val viewModel = ProductListViewModel(
            getProductListUseCase = GetProductListUseCase(repo),
            getCategoriesUseCase = GetCategoriesUseCase(repo)
        )

        val stateJob = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        assertEquals(categories, viewModel.state.value.categories)

        viewModel.handleEvent(ProductListEvent.SelectCategory("beauty"))
        advanceUntilIdle()
        assertEquals("beauty", viewModel.state.value.selectedCategory)

        viewModel.handleEvent(ProductListEvent.ToggleSearchBar(true))
        viewModel.handleEvent(ProductListEvent.UpdateSearchQuery("lipstick"))
        runCurrent()
        assertEquals("lipstick", viewModel.state.value.searchQuery)
        assertEquals("", viewModel.state.value.activeSearchQuery)

        advanceTimeBy(400)
        advanceUntilIdle()
        assertEquals("lipstick", viewModel.state.value.activeSearchQuery)

        viewModel.handleEvent(ProductListEvent.ToggleSortBottomSheet(true))
        runCurrent()
        assertTrue(viewModel.state.value.showSortBottomSheet)
        viewModel.handleEvent(ProductListEvent.SelectSortOption(ProductSortOption.PRICE_HIGH_TO_LOW))
        runCurrent()
        assertEquals(ProductSortOption.PRICE_HIGH_TO_LOW, viewModel.state.value.selectedSort)
        assertFalse(viewModel.state.value.showSortBottomSheet)

        var effect: ProductListEffect? = null
        val effectJob = launch { effect = viewModel.effect.first() }
        advanceUntilIdle()
        viewModel.handleEvent(ProductListEvent.NavigateToProductDetails(15))
        advanceUntilIdle()
        assertEquals(ProductListEffect.NavigateToDetails(15), effect)

        stateJob.cancel()
        effectJob.cancel()
    }
}
