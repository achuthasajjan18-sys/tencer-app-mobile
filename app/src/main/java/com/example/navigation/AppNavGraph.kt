package com.example.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ui.achievements.AchievementViewModel
import com.example.ui.achievements.AchievementsScreen
import com.example.ui.animationViewer.AnimationDetailScreen
import com.example.ui.animationViewer.AnimationViewerScreen
import com.example.ui.animationViewer.AnimationViewerViewModel
import com.example.ui.doubt.DoubtScreen
import com.example.ui.doubt.DoubtViewModel
import com.example.ui.flashCards.FlashCardScreen
import com.example.ui.flashCards.FlashCardViewModel
import com.example.ui.notes.NotesScreen
import com.example.ui.notes.NotesViewModel
import com.example.ui.onboarding.OnboardingScreen
import com.example.ui.onboarding.OnboardingViewModel
import com.example.ui.progress.ProgressScreen
import com.example.ui.progress.ProgressViewModel
import com.example.ui.streaks.StreakScreen
import com.example.ui.streaks.StreakViewModel
import com.example.ui.studyMode.StudyModeScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    onboardingViewModel: OnboardingViewModel,
    streakViewModel: StreakViewModel,
    flashCardViewModel: FlashCardViewModel,
    animationViewModel: AnimationViewerViewModel,
    doubtViewModel: DoubtViewModel,
    progressViewModel: ProgressViewModel,
    achievementViewModel: AchievementViewModel,
    notesViewModel: NotesViewModel,
    startDestination: String
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable("onboarding") {
            OnboardingScreen(navController = navController, viewModel = onboardingViewModel)
        }
        composable("streaks") {
            StreakScreen(navController = navController, viewModel = streakViewModel)
        }
        composable("flashCards") {
            FlashCardScreen(navController = navController, viewModel = flashCardViewModel, notesViewModel = notesViewModel)
        }
        composable("animationViewer") {
            AnimationViewerScreen(navController = navController, viewModel = animationViewModel)
        }
        composable("animationDetail/{patternId}") { backStackEntry ->
            val patternId = backStackEntry.arguments?.getString("patternId")
            AnimationDetailScreen(
                patternId = patternId,
                navController = navController,
                viewModel = animationViewModel
            )
        }
        // New Features Routes
        composable("doubt") {
            DoubtScreen(navController = navController, viewModel = doubtViewModel)
        }
        composable("progress") {
            ProgressScreen(
                navController = navController,
                viewModel = progressViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("achievements") {
            AchievementsScreen(
                navController = navController,
                viewModel = achievementViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("notes") {
            NotesScreen(
                notesViewModel = notesViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("studyMode/{patternId}/{patternName}") { backStackEntry ->
            val patternId = backStackEntry.arguments?.getString("patternId") ?: ""
            val patternName = backStackEntry.arguments?.getString("patternName") ?: ""
            
            val activeNoteFlow = remember(patternId) { notesViewModel.getNoteForPatternFlow(patternId) }
            val activeNote by activeNoteFlow.collectAsState(initial = null)
            
            StudyModeScreen(
                patternId = patternId,
                patternName = patternName,
                initialNoteContent = activeNote?.content ?: "",
                onCloseClick = { navController.popBackStack() },
                onSaveNote = { text ->
                    notesViewModel.saveNote(patternId, patternName, text)
                }
            )
        }
    }
}
