package com.colman.lostandfound.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
 * only with a valid item. [extraActions] is the place for more buttons, below Save.
 */
@Composable
fun ItemFormScreen(
    title: String,
    initialForm: ItemForm,
    isIdTaken: (String) -> Boolean,
    onSave: (Item) -> Unit,
    onUp: () -> Unit,
    modifier: Modifier = Modifier,
    extraActions: @Composable () -> Unit = {},
) {
    var form by rememberSaveable { mutableStateOf(initialForm) }
    var errors by rememberSaveable { mutableStateOf(FormErrors()) }

    ScreenScaffold(title = title, modifier = modifier, onUp = onUp) {
        Column(
            modifier = Modifier
                .widthIn(max = ContentMaxWidth)
                .fillMaxWidth()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(MaterialTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
        ) {
            ItemFormFields(form = form, errors = errors, onFormChange = { form = it })
            Button(
                onClick = {
                    when (val result = form.validate(isIdTaken)) {
                        is FormResult.Valid -> onSave(result.item)
                        is FormResult.Invalid -> errors = result.errors
                    }
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.action_save))
            }
            extraActions()
        }
    }
}

@ThemePreviews
@Composable
private fun ItemFormScreenPreview() {
    LostAndFoundTheme {
        ItemFormScreen(
            title = stringResource(R.string.app_name),
            initialForm = ItemForm(),
            isIdTaken = { false },
            onSave = {},
            onUp = {},
        )
    }
}
