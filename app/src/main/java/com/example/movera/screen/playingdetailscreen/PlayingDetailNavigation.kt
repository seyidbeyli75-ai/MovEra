package com.example.movera.screen.playingdetailscreen

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movera.navigation.Route
import com.example.movera.screen.homescreen.HomeEvent
import com.example.movera.screen.topdetailscreen.TopDetailEvent


fun NavGraphBuilder.playingdetailNavigation(navController: NavController) {
    composable(route = Route.PlayingDetailRoute.route) {
        val viewModel: PlayingDetailViewModel = hiltViewModel()
        val state by viewModel.playingDetailUiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(PlayingDetailEvent.getPlayingMovies)
            viewModel.onEvent(PlayingDetailEvent.getPopulaMovies)
            viewModel.onEvent(PlayingDetailEvent.getTopMovies)
        }

        PlayingDetailScreen(
            state = state,
            event = { playingDetailEvent ->
                when (playingDetailEvent) {

                    is PlayingDetailEvent.HomeClick -> {
                        navController.navigate(Route.HomeRoute.route)
                    }

                    else -> {}
                }
            }
        )
    }
}