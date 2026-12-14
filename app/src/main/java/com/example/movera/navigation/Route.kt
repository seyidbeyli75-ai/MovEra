package com.example.movera.navigation

sealed class Route(val  route: String) {
    data object StartRoute : Route("startRoute")
    data object SplashRoute : Route("splashRoute")
    data object LetRoute : Route("letRoute")

    data object LoginRoute : Route("loginRoute")
    data object SignRoute : Route("signRoute")
    data object ExploreRoute : Route("exploreRoute")
    data object PlayingDetailRoute : Route("playingDetailRoute")
    data object TopDetailRoute : Route("topDetailRoute")


    data object HomeRoute: Route("homeRoute")
    data object CreateRoute: Route("createRoute")
    data object DownloadRoute : Route("downloadRoute")
    data object ProfileRoute : Route("profileRoute")
    data object MyListRoute : Route("myListRoute")
    data object DetailsRoute : Route("details/{movieId}") {
        fun createRoute(movieId: Int): String = "details/$movieId"
    }
    data object ActorMoviesRoute : Route("actor_movies/{personId}") {
        fun actorMoviesRoute(personId: Int): String = "actor_movies/$personId"
    }

    data object CommentsRoute : Route("comments/{movieId}") {
        fun commentsRoute(movieId: Int) = "comments/$movieId"
    }



    data object ForgotRoute: Route("forgotRoute")
    data object FillingProfileRoute: Route("fillingProfileRoute")




}