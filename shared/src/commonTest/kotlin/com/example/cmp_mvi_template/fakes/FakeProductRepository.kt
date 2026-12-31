package com.example.cmp_mvi_template.fakes

import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.EmptyResult
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductCategory
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductListResponse
import com.example.cmp_mvi_template.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class FakeProductRepository : ProductRepository {

    var productListResult: ResultWrapper<ProductListResponse, DataError> =
        ResultWrapper.Success(ProductListResponse(emptyList(), total = 0, skip = 0, limit = 20))
    var categoriesResult: ResultWrapper<List<ProductCategory>, DataError> =
        ResultWrapper.Success(emptyList())
    var productByIdResult: ResultWrapper<Product, DataError>? = null

    var lastSearchQuery: String? = null
    var lastCategory: String? = null
    var lastSortBy: String? = null
    var lastOrder: String? = null

    private val favoritesFlow = MutableStateFlow<List<Product>>(emptyList())

    override suspend fun getProductList(
        limit: Int,
        skip: Int,
        sortBy: String?,
        order: String?
    ): ResultWrapper<ProductListResponse, DataError> {
        lastSearchQuery = null
        lastCategory = null
        lastSortBy = sortBy
        lastOrder = order
        return productListResult
    }

    override suspend fun getProductById(id: Int): ResultWrapper<Product, DataError> {
        productByIdResult?.let { return it }
        val found = favoritesFlow.value.firstOrNull { it.id == id }
        return if (found != null) {
            ResultWrapper.Success(found)
        } else {
            ResultWrapper.Error(DataError.Remote.UNKNOWN)
        }
    }

    override suspend fun searchProducts(
        query: String,
        limit: Int,
        skip: Int,
        sortBy: String?,
        order: String?
    ): ResultWrapper<ProductListResponse, DataError> {
        lastSearchQuery = query
        lastCategory = null
        lastSortBy = sortBy
        lastOrder = order
        return productListResult
    }

    override suspend fun getCategories(): ResultWrapper<List<ProductCategory>, DataError> {
        return categoriesResult
    }

    override suspend fun getProductsByCategory(
        category: String,
        limit: Int,
        skip: Int,
        sortBy: String?,
        order: String?
    ): ResultWrapper<ProductListResponse, DataError> {
        lastCategory = category
        lastSearchQuery = null
        lastSortBy = sortBy
        lastOrder = order
        return productListResult
    }

    override fun getFavoriteProducts(): Flow<List<Product>> = favoritesFlow

    override suspend fun addToFavorites(product: Product): EmptyResult<DataError.Local> {
        favoritesFlow.update { current ->
            if (current.any { it.id == product.id }) current else current + product
        }
        return ResultWrapper.Success(Unit)
    }

    override suspend fun removeFromFavorites(productId: Int): EmptyResult<DataError.Local> {
        favoritesFlow.update { current -> current.filterNot { it.id == productId } }
        return ResultWrapper.Success(Unit)
    }

    override suspend fun isProductFavorite(productId: Int): ResultWrapper<Boolean, DataError.Local> {
        return ResultWrapper.Success(favoritesFlow.value.any { it.id == productId })
    }
}
