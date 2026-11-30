package com.example.movera.screen.explorescreen

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movera.navigation.Route
import com.example.movera.screen.homescreen.HomeViewModel

fun NavGraphBuilder.exploreNavigation(navController: NavController) {
    composable(route = Route.ExploreRoute.route) {
        val viewModel: ExploreViewModel = hiltViewModel()
        val state by viewModel.exploreUiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(ExploreEvent.getPlayingMovies)
            viewModel.onEvent(ExploreEvent.getPopulaMovies)
            viewModel.onEvent(ExploreEvent.getTopMovies)
        }

        ExploreScreen(
            state = state,
            event = viewModel::onEvent
        )
    }
}