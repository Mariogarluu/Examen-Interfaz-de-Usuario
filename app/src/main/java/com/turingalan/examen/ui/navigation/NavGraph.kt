package com.turingalan.examen.ui.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.turingalan.examen.ui.detail.BookDetailScreen
import com.turingalan.examen.ui.results.BookListScreen
import com.turingalan.examen.ui.search.SearchScreen

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    var showFab by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destinations.Search
        ) {
            val hostModifier = Modifier
                .consumeWindowInsets(innerPadding)
                .padding(innerPadding)
                .padding(vertical = 8.dp, horizontal = 10.dp)

            composable<Destinations.Search> {
                SideEffect { showFab = true }
                SearchScreen(
                    modifier = hostModifier,
                    onSearchClicked = {
                        navController.navigate(Destinations.Results)
                    }
                )
            }


            composable<Destinations.Results> {
                SideEffect { showFab = false }
                BookListScreen(
                    modifier = hostModifier,
                    onNavigateToDetail = { id ->
                        navController.navigate(Destinations.Details(id.toInt()))
                    },
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }

            composable<Destinations.Details> {
                SideEffect { showFab = false }
                BookDetailScreen(
                    modifier = hostModifier,
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
