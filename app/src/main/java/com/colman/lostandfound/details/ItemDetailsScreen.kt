package com.colman.lostandfound.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.R
import com.colman.lostandfound.model.Item
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ActionButton
import com.colman.lostandfound.ui.ItemPicture
import com.colman.lostandfound.ui.ReturnedCheckbox
import com.colman.lostandfound.ui.ScreenScaffold
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.ContentMaxWidth
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

private val EditButtonMinWidth = 160.dp

@Composable
fun ItemDetailsScreen(
    item: Item,
    onEdit: () -> Unit,
    onUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ScreenScaffold(
        title = stringResource(R.string.details_title),
        modifier = modifier,
        onUp = onUp,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = ContentMaxWidth)
                .fillMaxSize(),
        ) {
            // weight(1f) gives the fields all the height that is left, so Edit stays at the bottom.
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(MaterialTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
            ) {
                ItemPicture()
                DetailField(stringResource(R.string.item_title), item.title)
                DetailField(stringResource(R.string.item_id), item.id)
                DetailField(stringResource(R.string.item_phone), item.phone)
                DetailField(stringResource(R.string.item_location), item.location)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // null: this screen only shows the status. It changes in the list or in edit.
                    ReturnedCheckbox(checked = item.returned, onCheckedChange = null)
                    Text(stringResource(R.string.item_returned))
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(MaterialTheme.spacing.s),
                horizontalArrangement = Arrangement.End,
            ) {
                ActionButton(
                    text = stringResource(R.string.action_edit),
                    onClick = onEdit,
                    modifier = Modifier.widthIn(min = EditButtonMinWidth),
                )
            }
        }
    }
}

@Composable
private fun DetailField(label: String, value: String) {
    Text(stringResource(R.string.details_field, label, value))
}

@ThemePreviews
@Composable
private fun ItemDetailsScreenPreview() {
    LostAndFoundTheme {
        ItemDetailsScreen(SampleItems.backpack, onEdit = {}, onUp = {})
    }
}
