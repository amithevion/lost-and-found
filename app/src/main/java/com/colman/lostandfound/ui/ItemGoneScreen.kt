package com.colman.lostandfound.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

/** Shown when no item has the id. The memory is empty after Android kills the process. */
@Composable
fun ItemGoneScreen(onUp: () -> Unit, modifier: Modifier = Modifier) {
    ScreenScaffold(
        title = stringResource(R.string.details_title),
        modifier = modifier,
        onUp = onUp,
    ) {
        Text(
            text = stringResource(R.string.item_gone),
            modifier = Modifier.padding(MaterialTheme.spacing.xl),
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@ThemePreviews
@Composable
private fun ItemGoneScreenPreview() {
    LostAndFoundTheme { ItemGoneScreen(onUp = {}) }
}
