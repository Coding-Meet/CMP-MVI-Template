package com.example.cmp_mvi_template.feature.product.presentation.product_details.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class ProductInfoSectionTest {

    @Test
    fun productInfoSection_displaysTitleAndPrice() = runComposeUiTest {
        val product = Product(
            id = 1,
            title = "Dior J'adore",
            description = "A floral fragrance.",
            category = "fragrances",
            price = 89.99,
            discountPercentage = 14.0,
            rating = 4.8,
            stock = 12,
            brand = "Dior"
        )

        setContent {
            MaterialTheme {
                ProductInfoSection(product = product)
            }
        }

        onNodeWithText("Dior J'adore").assertIsDisplayed()
        onNodeWithText("$89.99").assertIsDisplayed()
        onNodeWithText("4.8").assertIsDisplayed()
    }
}
