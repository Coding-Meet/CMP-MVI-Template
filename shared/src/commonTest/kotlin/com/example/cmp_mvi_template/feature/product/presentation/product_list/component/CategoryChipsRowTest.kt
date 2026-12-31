package com.example.cmp_mvi_template.feature.product.presentation.product_list.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductCategory
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class CategoryChipsRowTest {

    @Test
    fun categoryChipsRow_displaysAllAndSelectsCategory() = runComposeUiTest {
        var selected: String? = "initial"
        val categories = listOf(
            ProductCategory(slug = "beauty", name = "Beauty"),
            ProductCategory(slug = "laptops", name = "Laptops")
        )

        setContent {
            MaterialTheme {
                CategoryChipsRow(
                    categories = categories,
                    selectedCategory = null,
                    onCategorySelected = { selected = it }
                )
            }
        }

        onNodeWithText("All").assertIsDisplayed()
        onNodeWithText("Beauty").assertIsDisplayed().performClick()
        assertEquals("beauty", selected)

        onNodeWithText("All").performClick()
        assertEquals(null, selected)
    }
}
