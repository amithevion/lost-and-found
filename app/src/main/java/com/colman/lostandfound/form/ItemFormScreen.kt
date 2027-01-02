package com.colman.lostandfound.form

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.model.Item
import com.colman.lostandfound.ui.ActionButton
import com.colman.lostandfound.ui.ScreenScaffold
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.ContentMaxWidth
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

/**
 * The form screen that new item and edit item share. It owns the typed text, and calls [onSave]
 * only with a valid item. The Delete button shows only when there is an [onDelete].
 */
@Composable
fun ItemFormScreen(
    title: String,
    initialForm: ItemForm,
    isIdTaken: (String) -> Boolean,
    onSave: (Item) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier,
    onDelete: (() -> Unit)? = null,
) {
    var form by rememberSaveable { mutableStateOf(initialForm) }
    var errors by rememberSaveable { mutableStateOf(FormErrors()) }

    // imePadding is on the whole screen, so no space for the navigation bar is left above the
    // keyboard. The background is what shows beside the keyboard in landscape.
    ScreenScaffold(
        title = title,
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .imePadding(),
        onUp = onCancel,
    ) {
        // SpaceBetween keeps the buttons at the bottom. When there is no room, as in landscape with
        // the keyboard open, they scroll with the fields and leave the room to the typed field.
        Column(
            modifier = Modifier
                .widthIn(max = ContentMaxWidth)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            ItemFormFields(
                form = form,
                errors = errors,
                onFormChange = {
                    errors = errors.afterChange(form, it)
                    form = it
                },
                modifier = Modifier.padding(MaterialTheme.spacing.l),
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(MaterialTheme.spacing.s),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
            ) {
                ActionButton(stringResource(R.string.action_cancel), onCancel, Modifier.weight(1f))
                if (onDelete != null) {
                    ActionButton(stringResource(R.string.action_delete), onDelete, Modifier.weight(1f))
                }
                ActionButton(
                    text = stringResource(R.string.action_save),
                    onClick = {
                        when (val result = form.validate(isIdTaken)) {
                            is FormResult.Valid -> onSave(result.item)
                            is FormResult.Invalid -> errors = result.errors
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun ItemFormScreenPreview() {
    LostAndFoundTheme {
        ItemFormScreen(
            title = stringResource(R.string.edit_title),
            initialForm = ItemForm(),
            isIdTaken = { false },
            onSave = {},
            onDelete = {},
            onCancel = {},
        )
    }
}
