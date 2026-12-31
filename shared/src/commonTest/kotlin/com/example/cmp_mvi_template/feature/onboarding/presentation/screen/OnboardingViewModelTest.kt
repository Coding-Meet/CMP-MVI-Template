package com.example.cmp_mvi_template.feature.onboarding.presentation.screen

import com.example.cmp_mvi_template.core.data.datastore.onboarding.OnboardingPreferences
import com.example.cmp_mvi_template.fakes.InMemoryPreferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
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
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingViewModelTest {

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
    fun onboardingViewModel_navigatesPagesAndCompletesOnboarding() = runTest(testDispatcher) {
        val prefs = OnboardingPreferences(InMemoryPreferencesDataStore())
        val viewModel = OnboardingViewModel(prefs)

        assertEquals(0, viewModel.state.value.currentPage)
        viewModel.handleEvent(OnboardingEvent.NextPage)
        assertEquals(1, viewModel.state.value.currentPage)
        viewModel.handleEvent(OnboardingEvent.PreviousPage)
        assertEquals(0, viewModel.state.value.currentPage)
        viewModel.handleEvent(OnboardingEvent.PageChanged(2))
        assertEquals(2, viewModel.state.value.currentPage)

        var effect: OnboardingEffect? = null
        val effectJob = launch { effect = viewModel.effect.first() }
        advanceUntilIdle()

        viewModel.handleEvent(OnboardingEvent.CompleteOnboarding)
        advanceUntilIdle()

        assertTrue(prefs.isOnboardingCompleted.first())
        assertEquals(OnboardingEffect.NavigateToMain, effect)

        effectJob.cancel()
    }
}
