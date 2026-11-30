package com.example.movera.screen.topdetailscreen

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movera.navigation.Route
import com.example.movera.screen.homescreen.HomeEvent


fun NavGraphBuilder.topdetailNavigation(navController: NavController) {
    composable(route = Route.TopDetailRoute.route) {
        val viewModel: TopDetailViewModel = hiltViewModel()
        val state by viewModel.topDetailUiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(TopDetailEvent.getPlayingMovies)
            viewModel.onEvent(TopDetailEvent.getPopulaMovies)
            viewModel.onEvent(TopDetailEvent.getTopMovies)
        }

        TopDetailScreen(
            state = state,
            event = { topDetailEvent ->
                when (topDetailEvent) {

                    is TopDetailEvent.HomeClick -> {
                        navController.navigate(Route.HomeRoute.route)
                    }

                    else -> {}
                }
            }
        )
    }
}