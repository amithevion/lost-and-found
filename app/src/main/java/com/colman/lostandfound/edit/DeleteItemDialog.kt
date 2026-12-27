package com.colman.lostandfound.edit

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ActionButton
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

/** Asks before an item is deleted. */
@Composable
fun DeleteItemDialog(itemTitle: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.edit_delete_title)) },
        text = {
            Text(
                text = stringResource(R.string.edit_delete_message, itemTitle),
                color = MaterialTheme.colorScheme.onSurface,
            )
        },
        confirmButton = {
            ActionButton(stringResource(R.string.action_delete), onConfirm)
        },
        dismissButton = {
            ActionButton(stringResource(R.string.action_cancel), onDismiss)
        },
    )
}

@ThemePreviews
@Composable
private fun DeleteItemDialogPreview() {
    LostAndFoundTheme { DeleteItemDialog(SampleItems.backpack.title, onConfirm = {}, onDismiss = {}) }
}
