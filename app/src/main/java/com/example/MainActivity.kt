package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.navigation.AppNavGraph
import com.example.ui.components.BottomNavBar
import com.example.ui.achievements.AchievementViewModel
import com.example.ui.animationViewer.AnimationViewerViewModel
import com.example.ui.doubt.DoubtViewModel
import com.example.ui.flashCards.FlashCardViewModel
import com.example.ui.notes.NotesViewModel
import com.example.ui.onboarding.OnboardingViewModel
import com.example.ui.progress.ProgressViewModel
import com.example.ui.streaks.StreakViewModel
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandGreen
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.TensorTraceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TensorTraceTheme {
                val app = application as TensorTraceApplication
                
                // Initialize ViewModels using custom Factories
                val onboardingViewModel: OnboardingViewModel = viewModel(
                    factory = OnboardingViewModel.Factory(app.dataStore)
                )
                val streakViewModel: StreakViewModel = viewModel(
                    factory = StreakViewModel.Factory(app.getStreakDataUseCase, app.updateStreakUseCase)
                )
                val flashCardViewModel: FlashCardViewModel = viewModel(
                    factory = FlashCardViewModel.Factory(app.getFlashCardsUseCase, app.revisionQueueRepository)
                )
                val animationViewModel: AnimationViewerViewModel = viewModel(
                    factory = AnimationViewerViewModel.Factory(app.getAnimationFramesUseCase)
                )
                val doubtViewModel: DoubtViewModel = viewModel(
                    factory = DoubtViewModel.Factory(app.doubtRepository)
                )
                val progressViewModel: ProgressViewModel = viewModel(
                    factory = ProgressViewModel.Factory(app.streakRepository, app.flashCardRepository)
                )
                val achievementViewModel: AchievementViewModel = viewModel()
                val notesViewModel: NotesViewModel = viewModel(
                    factory = NotesViewModel.Factory(app.notesRepository)
                )

                // Check If onboarding is completed
                val onboardingCompletedState by onboardingViewModel.isOnboardingComplete.collectAsState(initial = null)

                if (onboardingCompletedState == null) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(BrandDark),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = AccentAmber)
                    }
                } else {
                    val startDest = remember {
                        if (onboardingCompletedState == true) "streaks" else "onboarding"
                    }

                    val navController = rememberNavController()
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    Scaffold(
                        containerColor = Color(0xFF0A0A0F),
                        contentWindowInsets = WindowInsets(0),
                        bottomBar = {
                            BottomNavBar(
                                currentRoute = currentRoute ?: "",
                                onNavigate = { route ->
                                    navController.navigate(route) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            AppNavGraph(
                                navController = navController,
                                onboardingViewModel = onboardingViewModel,
                                streakViewModel = streakViewModel,
                                flashCardViewModel = flashCardViewModel,
                                animationViewModel = animationViewModel,
                                doubtViewModel = doubtViewModel,
                                progressViewModel = progressViewModel,
                                achievementViewModel = achievementViewModel,
                                notesViewModel = notesViewModel,
                                startDestination = startDest
                            )
                        }
                    }
                }
            }
        }
    }
}
