package com.colman.lostandfound.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.colman.lostandfound.model.Item
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ItemPicture
import com.colman.lostandfound.ui.ReturnedCheckbox
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

/** The row opens the item. The checkbox inside it has its own click, so it does not. */
@Composable
fun ItemRow(
    item: Item,
    onClick: () -> Unit,
    onReturnedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(
                start = MaterialTheme.spacing.s,
                top = MaterialTheme.spacing.m,
                bottom = MaterialTheme.spacing.m,
            ),
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ItemPicture()
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xs)) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = item.id,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        ReturnedCheckbox(checked = item.returned, onCheckedChange = onReturnedChange)
    }
}

@ThemePreviews
@Composable
private fun ItemRowPreview() {
    LostAndFoundTheme {
        ItemRow(SampleItems.backpack, onClick = {}, onReturnedChange = {})
    }
}

@ThemePreviews
@Composable
private fun LongItemRowPreview() {
    LostAndFoundTheme {
        ItemRow(SampleItems.longTitle, onClick = {}, onReturnedChange = {})
    }
}
