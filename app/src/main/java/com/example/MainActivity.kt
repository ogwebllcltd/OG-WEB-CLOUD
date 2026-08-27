package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.TopNavBar
import com.example.ui.screens.*
import com.example.ui.theme.BgDarkNavy
import com.example.ui.theme.OgWebCloudTheme
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.NavSection

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OgWebCloudTheme {
                val currentSection by viewModel.currentSection.collectAsStateWithLifecycle()
                val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
                val showAuthDialog by viewModel.showAuthDialog.collectAsStateWithLifecycle()
                val selectedCourse by viewModel.selectedCourse.collectAsStateWithLifecycle()
                val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

                val snackbarHostState = remember { SnackbarHostState() }

                LaunchedEffect(snackbarMessage) {
                    snackbarMessage?.let { msg ->
                        snackbarHostState.showSnackbar(msg)
                        viewModel.clearSnackbar()
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = BgDarkNavy,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = {
                        SnackbarHost(hostState = snackbarHostState) { data ->
                            Snackbar(
                                snackbarData = data,
                                containerColor = com.example.ui.theme.SurfaceCard,
                                contentColor = com.example.ui.theme.TextPrimary
                            )
                        }
                    },
                    topBar = {
                        TopNavBar(
                            currentSection = currentSection,
                            currentUser = currentUser,
                            onNavClick = { section -> viewModel.navigateTo(section) },
                            onApplyClick = { viewModel.navigateTo(NavSection.ADMISSIONS) },
                            onAuthClick = { viewModel.openAuthDialog() }
                        )
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .background(BgDarkNavy)
                    ) {
                        AnimatedContent(
                            targetState = currentSection,
                            transitionSpec = {
                                fadeIn() togetherWith fadeOut()
                            },
                            label = "screen_transition"
                        ) { targetSection ->
                            when (targetSection) {
                                NavSection.HOME -> HomeScreen(viewModel = viewModel)
                                NavSection.COURSES -> CoursesScreen(viewModel = viewModel)
                                NavSection.ADMISSIONS -> AdmissionsScreen(viewModel = viewModel)
                                NavSection.AI_COPILOT -> AiCopilotScreen(viewModel = viewModel)
                                NavSection.ANALYTICS -> AnalyticsScreen(viewModel = viewModel)
                            }
                        }

                        // Auth Dialog
                        if (showAuthDialog) {
                            AuthDialog(
                                viewModel = viewModel,
                                onDismiss = { viewModel.closeAuthDialog() }
                            )
                        }

                        // Course Syllabus Detail Modal
                        selectedCourse?.let { course ->
                            CourseDetailModal(
                                course = course,
                                onDismiss = { viewModel.selectCourse(null) },
                                onEnroll = {
                                    viewModel.admissionProgram.value = course.title
                                    viewModel.selectCourse(null)
                                    viewModel.navigateTo(NavSection.ADMISSIONS)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
