package com.example.movera.screen.homescreen

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movera.navigation.Route


fun NavGraphBuilder.homeNavigation(navController: NavController) {
    composable(route = Route.HomeRoute.route) {
        val viewModel: HomeViewModel = hiltViewModel()
        val state by viewModel.homeUiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(HomeEvent.getPlayingMovies)
            viewModel.onEvent(HomeEvent.getPopulaMovies)
            viewModel.onEvent(HomeEvent.getTopMovies)
        }

        HomeScreen(
            state = state,

            event = { homeEvent ->
                when (homeEvent) {
                    is HomeEvent.TopDetailClick -> {
                        navController.navigate(Route.TopDetailRoute.route)
                    }

                    is HomeEvent.MovieClick -> {
                        navController.navigate(
                            Route.DetailsRoute.route.replace("{movieId}", homeEvent.movieId.toString())
                        )
                    }
                    is HomeEvent.PlayingDetailClick -> {
                        navController.navigate(Route.PlayingDetailRoute.route)
                    }

                    else -> {}
                }
            }
        )
    }
}