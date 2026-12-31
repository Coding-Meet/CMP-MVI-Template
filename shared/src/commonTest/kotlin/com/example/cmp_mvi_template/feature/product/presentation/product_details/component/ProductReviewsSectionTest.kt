package com.example.cmp_mvi_template.feature.product.presentation.product_details.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.product.domain.entity.ProductReview
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class ProductReviewsSectionTest {

    @Test
    fun productReviewsSection_displaysReviewerAndComment() = runComposeUiTest {
        val reviews = listOf(
            ProductReview(
                rating = 5,
                comment = "Smells amazing!",
                date = "2026-01-01",
                reviewerName = "Alice"
            )
        )

        setContent {
            MaterialTheme {
                ProductReviewsSection(reviews = reviews)
            }
        }

        onNodeWithText("Alice").assertIsDisplayed()
        onNodeWithText("Smells amazing!").assertIsDisplayed()
    }
}
