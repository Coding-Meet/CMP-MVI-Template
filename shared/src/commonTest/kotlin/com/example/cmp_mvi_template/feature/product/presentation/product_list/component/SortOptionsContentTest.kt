package com.example.cmp_mvi_template.feature.product.presentation.product_list.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductSortOption
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class SortOptionsContentTest {

    @Test
    fun sortOptionsContent_selectsSortOption() = runComposeUiTest {
        var selectedSort = ProductSortOption.DEFAULT
        setContent {
            MaterialTheme {
                SortOptionsContent(
                    selectedSort = selectedSort,
                    onSortSelected = { selectedSort = it }
                )
            }
        }

        onNodeWithText("Sort Products By").assertIsDisplayed()
        onNodeWithText(ProductSortOption.PRICE_LOW_TO_HIGH.displayName).performClick()
        assertEquals(ProductSortOption.PRICE_LOW_TO_HIGH, selectedSort)
    }
}
