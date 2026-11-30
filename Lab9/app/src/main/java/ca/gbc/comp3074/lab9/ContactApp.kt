package ca.gbc.comp3074.lab9

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ca.gbc.comp3074.lab9.ui.ContactDetailsScreen
import ca.gbc.comp3074.lab9.ui.ContactListScreen

@Composable
fun ContactApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "contacts"
    ) {
        composable("contacts") {
            ContactListScreen(
                onContactClick = { userId ->
                    navController.navigate(
                        "details/$userId"
                    )
                }
            )
        }
        composable(
            route = "details/{userId}"
        ) {
            ContactDetailsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
