package com.example.cmp_mvi_template.feature.setting.presentation.screen

import com.example.cmp_mvi_template.core.data.datastore.ThemeMode
import com.example.cmp_mvi_template.core.data.datastore.ThemePreferences
import com.example.cmp_mvi_template.fakes.InMemoryPreferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class SettingViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun settingViewModel_updatesThemeModeAndDynamicColor() = runTest(testDispatcher) {
        val prefs = ThemePreferences(InMemoryPreferencesDataStore())
        val viewModel = SettingViewModel(prefs)

        val job = launch { viewModel.settingState.collect {} }
        advanceUntilIdle()

        viewModel.handleEvent(SettingEvent.SetThemeMode(ThemeMode.DARK))
        viewModel.handleEvent(SettingEvent.SetDynamicTheme(false))
        advanceUntilIdle()

        assertEquals(ThemeMode.DARK, viewModel.settingState.value.themeMode)
        assertEquals(false, viewModel.settingState.value.isDynamicColor)

        job.cancel()
    }
}
