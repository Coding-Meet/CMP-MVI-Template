package com.example.cmp_mvi_template.feature.product.domain.usecase

import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.fakes.FakeProductRepository
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductCategory
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductListResponse
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProductUseCasesTest {

    private val sampleProduct = Product(
        id = 1,
        title = "Essence Mascara",
        category = "beauty",
        price = 9.99,
        rating = 4.5
    )

    @Test
    fun getProductListUseCase_trimsSearchQueryAndRoutesToSearch() = runTest {
        val repo = FakeProductRepository().apply {
            productListResult = ResultWrapper.Success(
                ProductListResponse(products = listOf(sampleProduct), total = 1, skip = 0, limit = 20)
            )
        }
        val useCase = GetProductListUseCase(repo)

        val result = useCase(searchQuery = "  mascara  ", category = "beauty", sortBy = "price", order = "asc")

        assertTrue(result is ResultWrapper.Success)
        assertEquals("mascara", repo.lastSearchQuery)
        assertEquals(null, repo.lastCategory)
        assertEquals("price", repo.lastSortBy)
        assertEquals("asc", repo.lastOrder)
    }

    @Test
    fun getProductListUseCase_routesToCategoryWhenSearchBlank() = runTest {
        val repo = FakeProductRepository()
        val useCase = GetProductListUseCase(repo)

        useCase(searchQuery = "   ", category = "fragrances")

        assertEquals("fragrances", repo.lastCategory)
        assertEquals(null, repo.lastSearchQuery)
    }

    @Test
    fun toggleAndCheckAndGetFavoritesUseCases_workTogether() = runTest {
        val repo = FakeProductRepository()
        val toggleUseCase = ToggleFavoriteProductUseCase(repo)
        val checkFavorite = CheckIfProductFavoriteUseCase(repo)
        val getFavorites = GetFavoriteProductsUseCase(repo)

        val initialCheck = checkFavorite(sampleProduct.id)
        assertTrue(initialCheck is ResultWrapper.Success && !initialCheck.data)

        toggleUseCase(sampleProduct)
        assertEquals(listOf(sampleProduct), getFavorites().first())
        val afterAdd = checkFavorite(sampleProduct.id)
        assertTrue(afterAdd is ResultWrapper.Success && afterAdd.data)

        toggleUseCase(sampleProduct)
        assertTrue(getFavorites().first().isEmpty())
        val afterRemove = checkFavorite(sampleProduct.id)
        assertTrue(afterRemove is ResultWrapper.Success && !afterRemove.data)
    }

    @Test
    fun getCategoriesAndProductDetailsUseCases_returnExpectedData() = runTest {
        val categories = listOf(ProductCategory("beauty", "Beauty"))
        val repo = FakeProductRepository().apply {
            categoriesResult = ResultWrapper.Success(categories)
            productByIdResult = ResultWrapper.Success(sampleProduct)
        }

        val catResult = GetCategoriesUseCase(repo)()
        val detailsResult = GetProductDetailsUseCase(repo)(1)

        assertTrue(catResult is ResultWrapper.Success)
        assertEquals(categories, catResult.data)
        assertTrue(detailsResult is ResultWrapper.Success)
        assertEquals(sampleProduct, detailsResult.data)
        assertFalse(catResult.data.isEmpty())
    }
}
