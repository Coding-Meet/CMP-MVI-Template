package com.example.cmp_mvi_template.feature.product.presentation.product_list.paging

import androidx.paging.PagingSource
import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.fakes.FakeProductRepository
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductListResponse
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductSortOption
import com.example.cmp_mvi_template.feature.product.domain.usecase.GetProductListUseCase
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProductPagingSourceTest {

    private fun fakeProducts(count: Int, startId: Int = 1): List<Product> =
        (startId until startId + count).map { id ->
            Product(id = id, title = "Product $id", price = id * 10.0)
        }

    @Test
    fun load_returnsPageWithNextKeyWhenMoreItemsExist() = runTest {
        val repo = FakeProductRepository().apply {
            productListResult = ResultWrapper.Success(
                ProductListResponse(
                    products = fakeProducts(count = 20),
                    total = 50,
                    skip = 0,
                    limit = 20
                )
            )
        }
        val pagingSource = ProductPagingSource(
            getProductListUseCase = GetProductListUseCase(repo),
            category = null,
            searchQuery = null,
            sortOption = ProductSortOption.DEFAULT
        )

        val result = pagingSource.load(
            PagingSource.LoadParams.Refresh(key = null, loadSize = 20, placeholdersEnabled = false)
        )

        assertTrue(result is PagingSource.LoadResult.Page)
        assertEquals(20, result.data.size)
        assertNull(result.prevKey)
        assertEquals(20, result.nextKey)
    }

    @Test
    fun load_returnsNullNextKeyOnLastPage() = runTest {
        val repo = FakeProductRepository().apply {
            productListResult = ResultWrapper.Success(
                ProductListResponse(
                    products = fakeProducts(count = 10, startId = 21),
                    total = 30,
                    skip = 20,
                    limit = 20
                )
            )
        }
        val pagingSource = ProductPagingSource(
            getProductListUseCase = GetProductListUseCase(repo),
            category = "beauty",
            searchQuery = null,
            sortOption = ProductSortOption.PRICE_LOW_TO_HIGH
        )

        val result = pagingSource.load(
            PagingSource.LoadParams.Append(key = 20, loadSize = 20, placeholdersEnabled = false)
        )

        assertTrue(result is PagingSource.LoadResult.Page)
        assertEquals(10, result.data.size)
        assertEquals(0, result.prevKey)
        assertNull(result.nextKey)
    }

    @Test
    fun load_returnsErrorWhenRepositoryFails() = runTest {
        val repo = FakeProductRepository().apply {
            productListResult = ResultWrapper.Error(DataError.Remote.NO_INTERNET)
        }
        val pagingSource = ProductPagingSource(
            getProductListUseCase = GetProductListUseCase(repo),
            category = null,
            searchQuery = "phone",
            sortOption = ProductSortOption.DEFAULT
        )

        val result = pagingSource.load(
            PagingSource.LoadParams.Refresh(key = null, loadSize = 20, placeholdersEnabled = false)
        )

        assertTrue(result is PagingSource.LoadResult.Error)
    }
}
