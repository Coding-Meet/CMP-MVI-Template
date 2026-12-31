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
class EmptyCartScreenTest {

    @Test
    fun emptyCartScreen_displaysMessageAndTriggersShopNow() = runComposeUiTest {
        var clicked = false
        setContent {
            MaterialTheme {
                EmptyCartScreen(onShopNowClick = { clicked = true })
            }
        }

        onNodeWithText("Your Cart is Empty").assertIsDisplayed()
        onNodeWithText("Start Shopping").assertIsDisplayed().performClick()
        assertTrue(clicked)
    }
}
