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
import com.mff.githubapp.R
import com.mff.githubapp.ui.components.UserCard
import com.mff.githubapp.ui.theme.GithubAppTheme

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
        UserCard(
            title = "Hello World",
            subtitle = "This is expanded part of the card",
            url = "https://github.com/simona-kurnavova/mff-android-lectures/tree/2025",
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MainPreview() {
    GithubAppTheme {
        Main()
    }
}

