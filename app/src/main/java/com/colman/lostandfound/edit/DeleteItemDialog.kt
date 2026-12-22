package com.colman.lostandfound.edit

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

/** Asks before an item is deleted. */
@Composable
fun DeleteItemDialog(itemTitle: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.edit_delete_title)) },
        text = { Text(stringResource(R.string.edit_delete_message, itemTitle)) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(stringResource(R.string.action_delete)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.action_cancel)) }
        },
    )
}

@ThemePreviews
@Composable
private fun DeleteItemDialogPreview() {
    LostAndFoundTheme { DeleteItemDialog(SampleItems.backpack.title, onConfirm = {}, onDismiss = {}) }
}
