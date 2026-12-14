package com.example.movera.screen.detailscreen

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
import com.example.movera.screen.actormoviesscreen.ActorMoviesEvent
import com.example.movera.viewmodel.DetailEvent
import com.example.movera.viewmodel.DetailViewModel

fun NavGraphBuilder.detailNavigation(navController: NavController) {
    composable(route = Route.DetailsRoute.route,
        arguments = listOf(navArgument("movieId") { type = NavType.IntType })) { infoEntry ->
        val viewModel: DetailViewModel = hiltViewModel()
        val state by viewModel.detailUiState.collectAsState()
        val movieId = infoEntry.arguments?.getInt("movieId") ?: 0

        LaunchedEffect(movieId) {
            if (movieId != 0) {
                viewModel.onEvent(DetailEvent.GetMovieDetail(movieId))
                viewModel.onEvent(DetailEvent.GetMovieCredits(movieId))
                viewModel.onEvent(DetailEvent.GetMovieVideos(movieId))
            }
        }


        DetailScreen(
            state = state,
            event = { detailEvent ->
                when (detailEvent) {
                    is DetailEvent.BackClick -> {
                        navController.popBackStack()
                    }
                    is DetailEvent.CommentClick -> {
                        val commentMovieId = if (state.movieId != 0) state.movieId else movieId
                        navController.navigate(Route.CommentsRoute.commentsRoute(commentMovieId))
                    }
                    is DetailEvent.ActorClick -> {
                        navController.navigate(Route.ActorMoviesRoute.actorMoviesRoute(detailEvent.personId))
                    }
                    else -> {
                        viewModel.onEvent(detailEvent)
                    }
                }
            }
        )
    }
}