package com.colman.lostandfound.edit

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

/** A delete button that asks before it calls [onDelete]. */
@Composable
fun DeleteItemButton(itemTitle: String, onDelete: () -> Unit, modifier: Modifier = Modifier) {
    var showDialog by rememberSaveable { mutableStateOf(false) }

    OutlinedButton(
        onClick = { showDialog = true },
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
    ) {
        Text(stringResource(R.string.action_delete))
    }
    if (showDialog) {
        DeleteItemDialog(itemTitle, onConfirm = onDelete, onDismiss = { showDialog = false })
    }
}

@Composable
private fun DeleteItemDialog(itemTitle: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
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
private fun DeleteItemButtonPreview() {
    LostAndFoundTheme { DeleteItemButton(SampleItems.bottle.title, onDelete = {}) }
}

@ThemePreviews
@Composable
private fun DeleteItemDialogPreview() {
    LostAndFoundTheme { DeleteItemDialog(SampleItems.bottle.title, onConfirm = {}, onDismiss = {}) }
}
