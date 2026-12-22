package com.colman.lostandfound.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.model.Item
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

    ScreenScaffold(title = title, modifier = modifier, onUp = onCancel) {
        Column(
            modifier = Modifier
                .widthIn(max = ContentMaxWidth)
                .fillMaxSize()
                .imePadding()
                .padding(MaterialTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
        ) {
            // weight(1f) gives the fields all the height that is left, so the buttons stay at the bottom.
            ItemFormFields(
                form = form,
                errors = errors,
                onFormChange = { form = it },
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
            ) {
                FormButton(stringResource(R.string.action_cancel), onCancel, Modifier.weight(1f))
                if (onDelete != null) {
                    FormButton(stringResource(R.string.action_delete), onDelete, Modifier.weight(1f))
                }
                FormButton(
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

/** Has less padding than usual, so that three words fit in a row on a small phone and at font size 200%. */
@Composable
private fun FormButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier,
        contentPadding = PaddingValues(MaterialTheme.spacing.s),
    ) {
        Text(text)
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
