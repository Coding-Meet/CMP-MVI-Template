package com.example.cmp_mvi_template

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.example.cmp_mvi_template.app.presentation.App
import com.example.cmp_mvi_template.di.initKoin
@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initKoin()
    ComposeViewport {
        App()
    }
}
