package com.example.cmp_mvi_template.feature.cart.presentation.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.cmp_mvi_template.feature.cart.domain.entity.CartSummary
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class CartSummaryCardTest {

    @Test
    fun cartSummaryCard_displaysSummaryAndTriggersCheckout() = runComposeUiTest {
        var checkedOut = false
        val summary = CartSummary(
            subtotal = 100.0,
            discountTotal = 10.0,
            finalTotal = 90.0,
            totalItemCount = 3
        )

        setContent {
            MaterialTheme {
                CartSummaryCard(
                    summary = summary,
                    onCheckout = { checkedOut = true }
                )
            }
        }

        onNodeWithText("Order Summary").assertIsDisplayed()
        onNodeWithText("Proceed to Checkout").assertIsDisplayed().performClick()
        assertTrue(checkedOut)
    }
}
