package com.example.movera.screen.mylistscreen


import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movera.navigation.Route

fun NavGraphBuilder.myListNavigation(navController: NavController) {
    composable(route = Route.MyListRoute.route) {
        val viewModel: MyListViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        MyListScreen(
            state = state,
            event = { myListEvent ->
                when (myListEvent) {
                    is MyListEvent.BackClick -> {
                        navController.popBackStack()
                    }
                    is MyListEvent.MovieClick -> {
                        navController.navigate(Route.DetailsRoute.createRoute(myListEvent.movieId))
                    }
                    else -> {
                        viewModel.onEvent(myListEvent)
                    }
                }
            }
        )
    }
}