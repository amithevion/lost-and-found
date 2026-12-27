package com.colman.lostandfound.form

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.R
import com.colman.lostandfound.ui.ItemPicture
import com.colman.lostandfound.ui.ReturnedCheckbox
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
    Column(modifier) {
        ItemPicture()
        Spacer(Modifier.height(MaterialTheme.spacing.s))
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
        // The whole row is the target, so the box itself needs no click.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = FieldMinHeight)
                .toggleable(value = form.returned, role = Role.Checkbox) {
                    onFormChange(form.copy(returned = it))
                },
            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ReturnedCheckbox(checked = form.returned, onCheckedChange = null)
            Text(stringResource(R.string.item_returned))
        }
    }
}

/** At least 48 dp, so that a field is easy to tap. */
private val FieldMinHeight = 48.dp

/** A label, and beside it a field with a line at its start and a line under it. */
@Composable
private fun FormTextField(
    value: String,
    label: String,
    error: FieldError?,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    val colors = MaterialTheme.colorScheme
    val lineColor = if (error == null) colors.secondary else colors.error
    Row(
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f).heightIn(min = FieldMinHeight),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.onSurface),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            singleLine = true,
            cursorBrush = SolidColor(colors.primary),
            decorationBox = { textField -> FieldLines(lineColor, textField) },
        )
    }
    if (error != null) {
        Text(
            text = errorText(error),
            style = MaterialTheme.typography.bodySmall,
            color = colors.error,
        )
    }
}

@Composable
private fun FieldLines(color: Color, textField: @Composable () -> Unit) {
    Box(contentAlignment = Alignment.CenterStart) {
        Box(Modifier.fillMaxWidth()) {
            Box(Modifier.padding(horizontal = MaterialTheme.spacing.xs)) { textField() }
            // matchParentSize: the lines follow the height of the text, also at font size 200%.
            Box(Modifier.matchParentSize()) {
                Box(Modifier.fillMaxHeight().width(1.dp).background(color))
                Box(
                    Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(color),
                )
            }
        }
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
