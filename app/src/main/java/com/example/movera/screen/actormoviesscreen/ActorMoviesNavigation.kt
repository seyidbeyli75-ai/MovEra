package com.example.movera.screen.actormoviesscreen

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.movera.navigation.Route

fun NavGraphBuilder.actorMoviesNavigation(navController: NavController) {
    composable(route = Route.ActorMoviesRoute.route,
        arguments = listOf(navArgument("personId") { type = NavType.IntType })) { informEntry ->
        val viewModel: ActorMoviesViewModel = hiltViewModel()
        val state by viewModel.actorMoviesUiState.collectAsState()
        val personId = informEntry.arguments?.getInt("personId") ?: 0

        LaunchedEffect(personId) {
            if (personId != 0) {

                viewModel.onEvent(ActorMoviesEvent.LoadActorMovies(personId))
            }
        }

        ActorMoviesScreen(
            state = state,
            event = { actorMoviesEvent ->
                when (actorMoviesEvent) {
                    is ActorMoviesEvent.BackClick -> {
                        navController.popBackStack()
                    }

                    else -> {
                        viewModel.onEvent(actorMoviesEvent)
                    }
                }
            }
        )
    }
}