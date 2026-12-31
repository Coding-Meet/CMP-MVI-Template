package com.example.cmp_mvi_template.feature.cart.presentation.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class CheckoutSuccessDialogTest {

    @Test
    fun checkoutSuccessDialog_displaysConfirmationAndDismisses() = runComposeUiTest {
        var dismissed = false
        setContent {
            MaterialTheme {
                CheckoutSuccessDialog(onDismiss = { dismissed = true })
            }
        }

        onNodeWithText("Order Placed!").assertIsDisplayed()
        onNodeWithText("Continue Shopping").assertIsDisplayed().performClick()
        assertTrue(dismissed)
    }
}
