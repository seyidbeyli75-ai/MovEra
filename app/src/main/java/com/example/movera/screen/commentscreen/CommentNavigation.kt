package com.example.movera.screen.commentscreen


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

fun NavGraphBuilder.commentsNavigation(navController: NavController) {
    composable(
        route = Route.CommentsRoute.route,
        arguments = listOf(navArgument("movieId") { type = NavType.IntType })
    ) { informEntry ->
        val viewModel: CommentsViewModel = hiltViewModel()
        val state by viewModel.commentsUiState.collectAsState()
        val movieId = informEntry.arguments?.getInt("movieId") ?: 0

        LaunchedEffect(movieId) {
            if (movieId != 0) {
                viewModel.onEvent(CommentsEvent.LoadComments(movieId))
            }
        }

        CommentScreen(
            state = state,
            event = { commentsEvent ->
                when (commentsEvent) {
                    is CommentsEvent.BackClick -> {
                        navController.popBackStack()
                    }

                    else -> {
                        viewModel.onEvent(commentsEvent)
                    }
                }
            }
        )
    }
}