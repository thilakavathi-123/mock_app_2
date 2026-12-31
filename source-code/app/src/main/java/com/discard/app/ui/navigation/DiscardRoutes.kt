package com.discard.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Style
import androidx.compose.ui.graphics.vector.ImageVector

sealed class DiscardRoute(val route: String, val label: String, val icon: ImageVector? = null) {
    data object Home : DiscardRoute("home", "Home", Icons.Outlined.Home)
    data object Learn : DiscardRoute("learn", "Learn", Icons.Outlined.MenuBook)
    data object Flashcards : DiscardRoute("flashcards", "Cards", Icons.Outlined.Style)
    data object Checklist : DiscardRoute("checklist", "Checklist", Icons.Outlined.Checklist)
    data object Settings : DiscardRoute("settings", "Settings", Icons.Outlined.Settings)

    // Secondary routes accessible from the dashboard
    data object Guides : DiscardRoute("guides", "Preparation Guides")
    data object EmergencyInstructions : DiscardRoute("emergency_instructions", "Emergency Instructions")
    data object Search : DiscardRoute("search", "Search")
    data object Reports : DiscardRoute("reports", "Local Reports")
    data object EmergencyContacts : DiscardRoute("emergency_contacts", "Emergency Contacts")
    data object Sos : DiscardRoute("sos", "SOS Assistance")
    data object AddItem : DiscardRoute("add_item", "Add Task")
    data object DisasterDetail : DiscardRoute("disaster_detail/{disasterId}", "Disaster Guide") {
        fun createRoute(disasterId: String): String = "disaster_detail/$disasterId"
    }
}

val bottomNavRoutes = listOf(
    DiscardRoute.Home,
    DiscardRoute.Learn,
    DiscardRoute.Flashcards,
    DiscardRoute.Checklist,
    DiscardRoute.Settings
)
