package com.discard.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.discard.app.data.DisasterGuidesData
import com.discard.app.ui.components.BottomNavItem
import com.discard.app.ui.components.DiscardBottomBar
import com.discard.app.ui.screens.AddItemScreen
import com.discard.app.ui.screens.DisasterDetailScreen
import com.discard.app.ui.screens.DisasterReportsScreen
import com.discard.app.ui.screens.EmergencyContactsScreen
import com.discard.app.ui.screens.EmergencyInstructionsScreen
import com.discard.app.ui.screens.HistoryScreen
import com.discard.app.ui.screens.HomeScreen
import com.discard.app.ui.screens.InteractiveFlashcardsScreen
import com.discard.app.ui.screens.LearnDisastersScreen
import com.discard.app.ui.screens.SafetyPreparationGuidesScreen
import com.discard.app.ui.screens.SearchContentScreen
import com.discard.app.ui.screens.SettingsScreen
import com.discard.app.ui.screens.SosAssistanceScreen
import com.discard.app.viewmodel.DiscardViewModel

@Composable
fun DiscardNavHost(
    viewModel: DiscardViewModel,
    isDarkTheme: Boolean = true,
    onToggleTheme: (Boolean) -> Unit = {}
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = bottomNavRoutes.any { it.route == currentRoute }
    val bookmarkedGuideIds by viewModel.bookmarkedGuideIds.collectAsState()

    val navItems = bottomNavRoutes.mapNotNull { route ->
        route.icon?.let { BottomNavItem(route.route, route.label, it) }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                DiscardBottomBar(
                    items = navItems,
                    currentRoute = currentRoute,
                    onNavigate = { targetRoute ->
                        navController.navigate(targetRoute) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = DiscardRoute.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(DiscardRoute.Home.route) {
                HomeScreen(
                    onOpenLearn = { navController.navigate(DiscardRoute.Learn.route) },
                    onOpenFlashcards = { navController.navigate(DiscardRoute.Flashcards.route) },
                    onOpenGuides = { navController.navigate(DiscardRoute.Guides.route) },
                    onOpenEmergencyInstructions = {
                        navController.navigate(DiscardRoute.EmergencyInstructions.route)
                    },
                    onOpenChecklist = { navController.navigate(DiscardRoute.Checklist.route) },
                    onOpenSearch = { navController.navigate(DiscardRoute.Search.route) },
                    onOpenEmergencyContacts = {
                        navController.navigate(DiscardRoute.EmergencyContacts.route)
                    },
                    onOpenSos = {
                        navController.navigate(DiscardRoute.Sos.route)
                    },
                    onOpenDisaster = { id ->
                        navController.navigate(DiscardRoute.DisasterDetail.createRoute(id))
                    }
                )
            }
            composable(DiscardRoute.Learn.route) {
                LearnDisastersScreen(
                    onOpenDisaster = { id ->
                        navController.navigate(DiscardRoute.DisasterDetail.createRoute(id))
                    }
                )
            }
            composable(
                route = DiscardRoute.DisasterDetail.route,
                arguments = listOf(navArgument("disasterId") { type = NavType.StringType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("disasterId") ?: ""
                val guide = DisasterGuidesData.findById(id)
                if (guide != null) {
                    LaunchedEffect(id) {
                        viewModel.recordGuideViewed(id)
                    }
                    DisasterDetailScreen(
                        guide = guide,
                        onBack = { navController.popBackStack() },
                        isBookmarked = id in bookmarkedGuideIds,
                        onToggleBookmark = { viewModel.toggleBookmark(id) }
                    )
                }
            }
            composable(DiscardRoute.Flashcards.route) {
                InteractiveFlashcardsScreen()
            }
            composable(DiscardRoute.Guides.route) {
                SafetyPreparationGuidesScreen()
            }
            composable(DiscardRoute.EmergencyInstructions.route) {
                EmergencyInstructionsScreen()
            }
            composable(DiscardRoute.Checklist.route) {
                HistoryScreen(viewModel = viewModel)
            }
            composable(DiscardRoute.Search.route) {
                SearchContentScreen(
                    onOpenDisaster = { id ->
                        navController.navigate(DiscardRoute.DisasterDetail.createRoute(id))
                    }
                )
            }
            composable(DiscardRoute.Reports.route) {
                DisasterReportsScreen()
            }
            composable(DiscardRoute.EmergencyContacts.route) {
                EmergencyContactsScreen()
            }
            composable(DiscardRoute.Sos.route) {
                SosAssistanceScreen()
            }
            composable(DiscardRoute.Settings.route) {
                SettingsScreen(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = onToggleTheme,
                    onClearLocalData = { viewModel.clearResolved() }
                )
            }
            composable(DiscardRoute.AddItem.route) {
                AddItemScreen(
                    onSave = { title, note, category ->
                        viewModel.addItem(title, note, category)
                        navController.popBackStack()
                    },
                    onCancel = { navController.popBackStack() }
                )
            }
        }
    }
}
