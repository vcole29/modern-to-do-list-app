package com.vcole.moderntodolist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.vcole.moderntodolist.data.ItemsRepositoryImpl
import com.vcole.moderntodolist.data.ToDoListDatabase
import com.vcole.moderntodolist.ui.home.HomeDestination
import com.vcole.moderntodolist.ui.home.HomeScreen
import com.vcole.moderntodolist.ui.item.ItemDetailsDestination
import com.vcole.moderntodolist.ui.item.ItemDetailsScreen
import com.vcole.moderntodolist.ui.item.ItemEditDestination
import com.vcole.moderntodolist.ui.item.ItemEditScreen
import com.vcole.moderntodolist.ui.item.ItemEntryDestination
import com.vcole.moderntodolist.ui.item.ItemEntryScreen

/**
 * Navigation graph for the Modern ToDo List app.
 */
@Composable
fun ToDoListNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Create database + repository ONCE for navigation graph
    val database = ToDoListDatabase.getDatabase(context)
    val itemsRepository = ItemsRepositoryImpl(database.itemDao())

    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {

        // Home
        composable(route = HomeDestination.route) {
            HomeScreen(
                navigateToItemEntry = {
                    navController.navigate(ItemEntryDestination.route)
                },
                navigateToItemDetails = { itemId ->
                    navController.navigate("${ItemDetailsDestination.route}/$itemId")
                }
            )
        }

        // Item Entry
        composable(route = ItemEntryDestination.route) {
            ItemEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }

        // Item Details
        composable(
            route = ItemDetailsDestination.routeWithArgs,
            arguments = listOf(
                navArgument(ItemDetailsDestination.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments
                ?.getInt(ItemDetailsDestination.itemIdArg)
                ?: throw IllegalStateException("itemId missing")

            ItemDetailsScreen(
                itemId = itemId,
                itemsRepository = itemsRepository,
                navigateToEditItem = { editItemId ->
                    navController.navigate("${ItemEditDestination.route}/$editItemId")
                },
                navigateBack = { navController.navigateUp() }
            )
        }

        // Item Edit
        composable(
            route = ItemEditDestination.routeWithArgs,
            arguments = listOf(
                navArgument(ItemEditDestination.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments
                ?.getInt(ItemEditDestination.itemIdArg)
                ?: throw IllegalStateException("itemId missing")

            ItemEditScreen(
                itemId = itemId,
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
