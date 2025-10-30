package com.example.navigationapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.navigationapp.data.model.Item
import com.example.navigationapp.ui.screen.DetailScreen
import com.example.navigationapp.ui.screen.HomeScreen
import com.example.navigationapp.ui.screen.ProfileScreen
import kotlinx.serialization.json.Json

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = AppScreens.HOME_SCREEN,
        modifier = modifier
    ) {
        composable(AppScreens.HOME_SCREEN) {
            HomeScreen(navController = navController)
        }
        composable(AppScreens.PROFILE_SCREEN) {
            ProfileScreen()
        }
        composable(
            route = "${AppScreens.DETAIL_SCREEN}/{itemJson}",
            arguments = listOf(navArgument("itemJson") { type = NavType.StringType })
        ) { backStackEntry ->
            // Ambil string JSON dari argumen
            val itemJson = backStackEntry.arguments?.getString("itemJson")
            // Ubah kembali string JSON menjadi objek Item
            val item = itemJson?.let { Json.decodeFromString<Item>(it) }
            DetailScreen(item = item)
        }
    }
}
