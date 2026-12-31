package com.example.cmp_mvi_template.feature.product.presentation.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.product.domain.entity.Product
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class ProductCardTest {

    @Test
    fun productCard_displaysDetailsAndHandlesClicks() = runComposeUiTest {
        var cardClicked = false
        var favoriteClicked = false

        val product = Product(
            id = 1,
            title = "Red Lipstick",
            category = "beauty",
            price = 12.99,
            discountPercentage = 15.0,
            rating = 4.36,
            tags = listOf("beauty", "lipstick")
        )

        setContent {
            MaterialTheme {
                ProductCard(
                    product = product,
                    isFavorite = false,
                    onProductClick = { cardClicked = true },
                    onFavoriteClick = { favoriteClicked = true }
                )
            }
        }

        onNodeWithText("Red Lipstick").assertIsDisplayed()
        onNodeWithText("$12.99").assertIsDisplayed()
        onNodeWithText("-15%").assertIsDisplayed()
        onNodeWithText("4.36").assertIsDisplayed()

        onNodeWithContentDescription("Add to favorites").performClick()
        assertTrue(favoriteClicked)

        onNodeWithText("Red Lipstick").performClick()
        assertTrue(cardClicked)
    }
}
