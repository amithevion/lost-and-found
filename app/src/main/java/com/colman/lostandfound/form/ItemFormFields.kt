package com.colman.lostandfound.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.colman.lostandfound.R
import com.colman.lostandfound.ui.ItemPicture
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

/** The picture and the five fields that the new item and edit item screens share. */
@Composable
fun ItemFormFields(
    form: ItemForm,
    errors: FormErrors,
    onFormChange: (ItemForm) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s)) {
        ItemPicture()
        FormTextField(
            value = form.title,
            label = stringResource(R.string.item_title),
            error = errors.title,
            onValueChange = { onFormChange(form.copy(title = it)) },
        )
        FormTextField(
            value = form.id,
            label = stringResource(R.string.item_id),
            error = errors.id,
            onValueChange = { onFormChange(form.copy(id = it)) },
        )
        FormTextField(
            value = form.phone,
            label = stringResource(R.string.item_phone),
            error = errors.phone,
            onValueChange = { onFormChange(form.copy(phone = it)) },
            keyboardType = KeyboardType.Phone,
        )
        FormTextField(
            value = form.location,
            label = stringResource(R.string.item_location),
            error = errors.location,
            onValueChange = { onFormChange(form.copy(location = it)) },
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = form.returned,
                onCheckedChange = { onFormChange(form.copy(returned = it)) },
            )
            Text(stringResource(R.string.item_returned))
        }
    }
}

@Composable
private fun FormTextField(
    value: String,
    label: String,
    error: FieldError?,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label)
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            isError = error != null,
            supportingText = if (error == null) null else { { Text(errorText(error)) } },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            singleLine = true,
        )
    }
}

@Composable
private fun errorText(error: FieldError): String = when (error) {
    FieldError.Required -> stringResource(R.string.error_required)
    FieldError.IdTaken -> stringResource(R.string.error_id_taken)
    FieldError.InvalidPhone -> stringResource(R.string.error_phone)
}

@ThemePreviews
@Composable
private fun ItemFormFieldsPreview() {
    LostAndFoundTheme {
        ItemFormFields(
            form = ItemForm(id = "LF-1024", title = "Black backpack", phone = "12"),
            errors = FormErrors(
                id = FieldError.IdTaken,
                phone = FieldError.InvalidPhone,
                location = FieldError.Required,
            ),
            onFormChange = {},
        )
    }
}
