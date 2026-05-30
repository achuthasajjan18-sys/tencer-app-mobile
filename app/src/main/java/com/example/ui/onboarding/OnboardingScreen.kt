package com.example.ui.onboarding

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.ui.onboarding.pages.*
import com.example.ui.theme.BrandBorder
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandGreen
import com.example.ui.theme.BrandMuted
import com.example.ui.theme.BrandWhite
import com.example.ui.theme.AccentAmber
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    navController: NavController,
    viewModel: OnboardingViewModel
) {
    val coroutineScope = rememberCoroutineScope()
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 5 })

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandDark)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> WelcomePage()
                1 -> AnimationFeaturePage()
                2 -> FlashCardFeaturePage()
                3 -> StreakFeaturePage()
                4 -> GetStartedPage(onGetStarted = {
                    viewModel.completeOnboarding()
                    navController.navigate("streaks") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                })
            }
        }

        // Skip Button
        if (pagerState.currentPage < 4) {
            TextButton(
                onClick = {
                    viewModel.completeOnboarding()
                    navController.navigate("streaks") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Skip",
                    color = BrandMuted,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        // Indicators and Buttons at the bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Page Indicator
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                repeat(5) { index ->
                    val isActive = index == pagerState.currentPage
                    val width by animateDpAsState(targetValue = if (isActive) 24.dp else 8.dp, label = "indicator_width")
                    Box(
                        modifier = Modifier
                            .width(width)
                            .height(8.dp)
                            .background(
                                color = if (isActive) AccentAmber else BrandBorder,
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
            }

            // Next/Back Row
            if (pagerState.currentPage < 4) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (pagerState.currentPage > 0) {
                        OutlinedButton(
                            onClick = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                }
                            },
                            border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandMuted)
                        ) {
                            Text("Back")
                        }
                    } else {
                        Spacer(modifier = Modifier.width(80.dp))
                    }

                    Button(
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandDark),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BrandBorder)
                    ) {
                        Text("Next →", fontWeight = FontWeight.Bold, color = BrandWhite)
                    }
                }
            }
        }
    }
}
