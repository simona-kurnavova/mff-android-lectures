package com.mff.githubapp.ui.screens.profile

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mff.githubapp.R
import com.mff.githubapp.ui.components.UserCard
import com.mff.githubapp.ui.theme.GithubAppTheme

@Composable
fun ProfileScreen(
    name: String
) {
    Column(
        modifier = Modifier
        .fillMaxSize()
        .padding(12.dp)
    ) {
        UserCard(
            title = name,
            subtitle = "Some random placeholder text",
            url = "https://github.com/simona-kurnavova/mff-android-lectures/tree/2025",
        )

        Text(
            modifier = Modifier.padding(top = 12.dp),
            text = stringResource(R.string.profile_repositories_list_title),
            style = MaterialTheme.typography.headlineSmall
        )
    }
}


@Preview(
    showBackground = true,
    name = "Light Mode",
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Preview(
    showBackground = true,
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ProfileScreenErrorPreview() {
    GithubAppTheme {
        ProfileScreen("Username")
    }
}