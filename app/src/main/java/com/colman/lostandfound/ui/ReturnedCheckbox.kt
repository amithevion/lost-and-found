package com.colman.lostandfound.ui

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

/** A blue frame with a blue tick. With null as [onCheckedChange] it only shows the status. */
@Composable
fun ReturnedCheckbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val blue = MaterialTheme.colorScheme.secondary
    Checkbox(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        colors = CheckboxDefaults.colors(uncheckedColor = blue, checkmarkColor = blue).copy(
            checkedBoxColor = MaterialTheme.colorScheme.surface,
            checkedBorderColor = blue,
        ),
    )
}

@ThemePreviews
@Composable
private fun ReturnedCheckboxPreview() {
    LostAndFoundTheme { ReturnedCheckbox(checked = true, onCheckedChange = {}) }
}
