package com.practicum.playlist_maker_android_akimovilya.ui.navigation

import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.practicum.playlist_maker_android_akimovilya.R
import com.practicum.playlist_maker_android_akimovilya.domain.model.Track
import com.practicum.playlist_maker_android_akimovilya.ui.main.MainScreen
import com.practicum.playlist_maker_android_akimovilya.ui.search.DetailsScreen
import com.practicum.playlist_maker_android_akimovilya.ui.search.SearchScreen
import com.practicum.playlist_maker_android_akimovilya.ui.setting.SettingsScreen
import com.practicum.playlist_maker_android_akimovilya.ui.view_model.SearchViewModel
import java.util.Locale

private const val DETAILS_ROUTE = "details/{trackJson}"

enum class PlaylistScreen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings")
}

@Composable
fun PlaylistHost(
    navController: NavHostController,
    gson: Gson,
    searchViewModel: SearchViewModel
) {
    val context = LocalContext.current

    val toastTemplate = stringResource(R.string.toast_button_pressed)
    val playlistsTitle = stringResource(R.string.menu_playlists)
    val favoritesTitle = stringResource(R.string.menu_favorites)

    val navigateToSearch: () -> Unit = {
        navController.navigate(PlaylistScreen.SEARCH.route) {
            launchSingleTop = true
        }
    }

    val navigateToSettings: () -> Unit = {
        navController.navigate(PlaylistScreen.SETTINGS.route) {
            launchSingleTop = true
        }
    }

    val navigateBack: () -> Unit = {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = PlaylistScreen.MAIN.route
    ) {
        composable(PlaylistScreen.MAIN.route) {
            MainScreen(
                onSearchClick = navigateToSearch,
                onPlaylistClick = {
                    Toast.makeText(
                        context,
                        String.format(Locale.getDefault(), toastTemplate, playlistsTitle),
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onFavoritesClick = {
                    Toast.makeText(
                        context,
                        String.format(Locale.getDefault(), toastTemplate, favoritesTitle),
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onSettingsClick = navigateToSettings
            )
        }

        composable(PlaylistScreen.SEARCH.route) {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("details/$trackJson")
                },
                navigateBack = navigateBack
            )
        }

        composable(
            route = DETAILS_ROUTE,
            arguments = listOf(
                navArgument("trackJson") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")

            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                DetailsScreen(track = track)
            }
        }

        composable(PlaylistScreen.SETTINGS.route) {
            SettingsScreen(onBackClick = navigateBack)
        }
    }
}
