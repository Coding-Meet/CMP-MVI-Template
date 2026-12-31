package com.example.cmp_mvi_template.feature.splash.presentation.screen

import com.example.cmp_mvi_template.core.data.datastore.onboarding.OnboardingPreferences
import com.example.cmp_mvi_template.fakes.InMemoryPreferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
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
class SplashViewModelTest {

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
    fun splashViewModel_navigatesToOnboardingWhenNotCompleted() = runTest(testDispatcher) {
        val prefs = OnboardingPreferences(InMemoryPreferencesDataStore())
        val viewModel = SplashViewModel(prefs)

        var effect: SplashEffect? = null
        val job = launch { effect = viewModel.effect.first() }

        advanceTimeBy(1500)
        advanceUntilIdle()

        assertTrue(viewModel.startAnimation.value)
        assertEquals(SplashEffect.NavigateToOnboarding, effect)
        job.cancel()
    }

    @Test
    fun splashViewModel_navigatesToMainWhenCompleted() = runTest(testDispatcher) {
        val prefs = OnboardingPreferences(InMemoryPreferencesDataStore())
        prefs.setOnboardingCompleted()
        val viewModel = SplashViewModel(prefs)

        var effect: SplashEffect? = null
        val job = launch { effect = viewModel.effect.first() }

        advanceTimeBy(1500)
        advanceUntilIdle()

        assertEquals(SplashEffect.NavigateToMain, effect)
        job.cancel()
    }
}
