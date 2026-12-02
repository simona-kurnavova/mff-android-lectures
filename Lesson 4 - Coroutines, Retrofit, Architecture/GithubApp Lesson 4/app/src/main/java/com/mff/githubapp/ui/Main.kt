package com.mff.githubapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mff.githubapp.R
import com.mff.githubapp.ui.screens.home.HomeScreen
import com.mff.githubapp.ui.screens.profile.ProfileScreen
import com.mff.githubapp.ui.theme.GithubAppTheme
import kotlinx.serialization.Serializable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Main() {
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(
                    text = stringResource(R.string.app_name)
                )
            })
        }
    ) { paddingValues ->
       val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = Destination.Home,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable<Destination.Home> {
                HomeScreen(
                    navigateToProfile = { name ->
                        navController.navigate(Destination.Profile(name = name))
                    }
                )
            }

            composable<Destination.Profile> { backstackEntry ->
                val name = backstackEntry.toRoute<Destination.Profile>().name
                ProfileScreen(
                    name = name
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainPreview() {
    GithubAppTheme {
        Main()
    }
}

interface Destination {
    @Serializable
    object Home : Destination

    @Serializable
    data class Profile(val name: String) : Destination
}

