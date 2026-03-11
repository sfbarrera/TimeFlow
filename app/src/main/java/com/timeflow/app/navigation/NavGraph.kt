package com.timeflow.app.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.timeflow.app.data.*
import com.timeflow.app.ui.screens.*

object Routes {
    const val WELCOME = "welcome"
    const val HOME = "home"
    const val NEW_STEP1_NAME = "new_step1"
    const val NEW_STEP2_DURATION = "new_step2"
    const val NEW_STEP3_SECTIONS = "new_step3"
    const val NEW_STEP4_TIME = "new_step4"
    const val NEW_STEP5_ALERTS = "new_step5"
    const val NEW_STEP6_CONFIRM = "new_step6"
    const val COUNTDOWN = "countdown"
    const val TIMER = "timer"
    const val SUMMARY = "summary"
}

@Composable
fun TimeFlowNavHost(navController: NavHostController) {
    var currentPresentation by remember { mutableStateOf(Presentation()) }
    var lastSessionResults by remember { mutableStateOf<List<SectionResult>>(emptyList()) }

    NavHost(navController = navController, startDestination = Routes.WELCOME) {

        composable(Routes.WELCOME) {
            WelcomeScreen(
                onStart = { navController.navigate(Routes.HOME) },
                onLogin = { navController.navigate(Routes.HOME) },
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onPresent = { navController.navigate(Routes.COUNTDOWN) },
                onNewPresentation = {
                    currentPresentation = Presentation()
                    navController.navigate(Routes.NEW_STEP1_NAME)
                },
            )
        }

        composable(Routes.NEW_STEP1_NAME) {
            Step1NameScreen(
                presentation = currentPresentation,
                onNameChanged = { currentPresentation = currentPresentation.copy(name = it) },
                onNext = { navController.navigate(Routes.NEW_STEP2_DURATION) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.NEW_STEP2_DURATION) {
            Step2DurationScreen(
                presentation = currentPresentation,
                onDurationChanged = { min, sec ->
                    currentPresentation = currentPresentation.copy(
                        totalDurationMinutes = min,
                        totalDurationSeconds = sec,
                    )
                },
                onNext = { navController.navigate(Routes.NEW_STEP3_SECTIONS) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.NEW_STEP3_SECTIONS) {
            Step3SectionsScreen(
                presentation = currentPresentation,
                onSectionsChanged = { currentPresentation = currentPresentation.copy(sections = it) },
                onNext = { navController.navigate(Routes.NEW_STEP4_TIME) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.NEW_STEP4_TIME) {
            Step4TimeScreen(
                presentation = currentPresentation,
                onSectionsChanged = { currentPresentation = currentPresentation.copy(sections = it) },
                onNext = { navController.navigate(Routes.NEW_STEP5_ALERTS) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.NEW_STEP5_ALERTS) {
            Step5AlertsScreen(
                presentation = currentPresentation,
                onPresentationChanged = { currentPresentation = it },
                onNext = { navController.navigate(Routes.NEW_STEP6_CONFIRM) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.NEW_STEP6_CONFIRM) {
            Step6ConfirmScreen(
                presentation = currentPresentation,
                onCreate = {
                    navController.navigate(Routes.COUNTDOWN) {
                        popUpTo(Routes.HOME)
                    }
                },
                onEdit = { navController.popBackStack(Routes.NEW_STEP1_NAME, false) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.COUNTDOWN) {
            CountdownScreen(
                presentationName = currentPresentation.name.ifEmpty { "Q4 Sales Review" },
                totalTime = "${currentPresentation.totalDurationMinutes}:00 min",
                sectionCount = currentPresentation.sections.size.takeIf { it > 0 } ?: 4,
                onFinished = {
                    navController.navigate(Routes.TIMER) {
                        popUpTo(Routes.COUNTDOWN) { inclusive = true }
                    }
                },
                onCancel = { navController.popBackStack() },
            )
        }

        composable(Routes.TIMER) {
            TimerScreen(
                presentation = currentPresentation,
                onFinish = { sectionResults ->
                    lastSessionResults = sectionResults
                    navController.navigate(Routes.SUMMARY) {
                        popUpTo(Routes.HOME)
                    }
                },
            )
        }

        composable(Routes.SUMMARY) {
            val totalPlannedMin = currentPresentation.totalDurationMinutes.takeIf { it > 0 } ?: 15
            val totalActualSec = lastSessionResults.sumOf { sr ->
                val parts = sr.actual.split(":")
                (parts.getOrNull(0)?.toIntOrNull() ?: 0) * 60 + (parts.getOrNull(1)?.toIntOrNull() ?: 0)
            }
            val isOnTime = totalActualSec <= totalPlannedMin * 60

            SummaryScreen(
                result = SessionResult(
                    presentationName = currentPresentation.name.ifEmpty { "Q4 Sales Review" },
                    date = "18 Feb 2026",
                    totalPlanned = "%02d:00".format(totalPlannedMin),
                    totalActual = "%02d:%02d".format(totalActualSec / 60, totalActualSec % 60),
                    isOnTime = isOnTime,
                    sectionResults = lastSessionResults,
                ),
                onSuggestions = { },
                onNotes = { },
                onShare = { },
                onBack = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
            )
        }
    }
}
