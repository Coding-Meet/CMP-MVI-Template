package com.example.cmp_mvi_template.feature.cart.presentation.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartItem
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class CartItemCardTest {

    @Test
    fun cartItemCard_displaysItemAndHandlesActions() = runComposeUiTest {
        var increased = false
        var decreased = false
        var removed = false
        var clicked = false

        val item = CartItem(
            id = 1,
            title = "Calvin Klein CK One",
            price = 50.0,
            discountPercentage = 10.0,
            quantity = 2
        )

        setContent {
            MaterialTheme {
                CartItemCard(
                    item = item,
                    onIncrease = { increased = true },
                    onDecrease = { decreased = true },
                    onRemove = { removed = true },
                    onClick = { clicked = true }
                )
            }
        }

        onNodeWithText("Calvin Klein CK One").assertIsDisplayed()
        onNodeWithText("2").assertIsDisplayed()

        onNodeWithContentDescription("Increase").performClick()
        onNodeWithContentDescription("Decrease").performClick()
        onNodeWithContentDescription("Remove item").performClick()
        onNodeWithText("Calvin Klein CK One").performClick()

        assertTrue(increased)
        assertTrue(decreased)
        assertTrue(removed)
        assertTrue(clicked)
    }
}
