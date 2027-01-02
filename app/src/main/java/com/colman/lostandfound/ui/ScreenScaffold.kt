package com.colman.lostandfound.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

/** The frame of every screen: a top bar and centred content. Without [onUp] there is no back arrow. */
@OptIn(ExperimentalMaterial3Api::class) // TopAppBar
@Composable
fun ScreenScaffold(
    title: String,
    modifier: Modifier = Modifier,
    onUp: (() -> Unit)? = null,
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable () -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onUp != null) {
                        IconButton(onClick = onUp) {
                            Icon(
                                painterResource(R.drawable.ic_arrow_back),
                                contentDescription = stringResource(R.string.action_back),
                            )
                        }
                    }
                },
            )
        },
        floatingActionButton = floatingActionButton,
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            content()
        }
    }
}

@ThemePreviews
@Composable
private fun ScreenScaffoldPreview() {
    LostAndFoundTheme {
        ScreenScaffold(title = stringResource(R.string.app_name), onUp = {}) {}
    }
}
