package com.example.cmp_mvi_template.feature.product.presentation.product_details.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class ProductSpecsSectionTest {

    @Test
    fun productSpecsSection_displaysSpecsAndPolicies() = runComposeUiTest {
        val product = Product(
            id = 1,
            title = "Dior J'adore",
            description = "A floral fragrance.",
            warrantyInformation = "2 year warranty",
            shippingInformation = "Ships in 2 days",
            returnPolicy = "30 days return"
        )

        setContent {
            MaterialTheme {
                ProductSpecsSection(product = product)
            }
        }

        onNodeWithText("About This Product").assertIsDisplayed()
        onNodeWithText("2 year warranty").assertIsDisplayed()
        onNodeWithText("Ships in 2 days").assertIsDisplayed()
        onNodeWithText("30 days return").assertIsDisplayed()
    }
}
