package com.example.movera.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.movera.R
import com.example.movera.customComponent.BottomItem
import com.example.movera.customComponent.CustomBottomBar
import com.example.movera.screen.actormoviesscreen.actorMoviesNavigation
import com.example.movera.screen.commentscreen.commentsNavigation
import com.example.movera.screen.createscreen.createNavigation
import com.example.movera.screen.detailscreen.detailNavigation
import com.example.movera.screen.explorescreen.exploreNavigation
import com.example.movera.screen.fillprofilescreen.fillprofileNavigation
import com.example.movera.screen.forgotscreen.forgotNavigation
import com.example.movera.screen.homescreen.homeNavigation
import com.example.movera.screen.letscreen.letNavigation
import com.example.movera.screen.loginscreen.loginNavigation
import com.example.movera.screen.mylistscreen.myListNavigation
import com.example.movera.screen.playingdetailscreen.playingdetailNavigation
import com.example.movera.screen.signscreen.signNavigation
import com.example.movera.screen.splashscreen.splashNavigation
import com.example.movera.screen.startscreen.startNavigation
import com.example.movera.screen.topdetailscreen.topdetailNavigation

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val bottomItems = listOf(
        BottomItem(Route.HomeRoute.route, "Home", R.drawable.ic_home),
        BottomItem(Route.ExploreRoute.route, "Explore", R.drawable.ic_explore),
        BottomItem(Route.MyListRoute.route, "My List", R.drawable.ic_my_list),
        BottomItem(Route.DownloadRoute.route, "Download", R.drawable.ic_download),
        BottomItem(Route.ProfileRoute.route, "Profile", R.drawable.ic_profile)
    )

    val allowedBottomRoutes = setOf(
        Route.HomeRoute.route,
        Route.ExploreRoute.route,
        Route.MyListRoute.route
    )
    val showBottomBar = currentRoute in allowedBottomRoutes

    Scaffold(
        containerColor = Color.Black,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                CustomBottomBar(
                    items = bottomItems,
                    currentRoute = currentRoute,
                    onItemClick = { route ->
                        if (route in allowedBottomRoutes && currentRoute != route) {
                            navController.navigate(route) {
                                popUpTo(Route.HomeRoute.route) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ){ contentPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.StartRoute.route,
            modifier = Modifier.padding(contentPadding)
        ) {
            startNavigation(navController)
            splashNavigation(navController)
            detailNavigation(navController)
            forgotNavigation(navController)
            letNavigation(navController)
            createNavigation(navController)
            actorMoviesNavigation(navController)
            commentsNavigation(navController)



            //newpasswordNavigation(navController)

            fillprofileNavigation(navController)
            composable(route = Route.DownloadRoute.route) { Text("Download", color = Color.White) }
            composable(route = Route.ProfileRoute.route) { Text("Profile", color = Color.White) }

             signNavigation(navController)
            topdetailNavigation(navController)
            myListNavigation(navController)

            playingdetailNavigation(navController)
            exploreNavigation(navController)


            loginNavigation(navController)
           // registerNavigation(navController)
            homeNavigation(navController)
        }
    }
}