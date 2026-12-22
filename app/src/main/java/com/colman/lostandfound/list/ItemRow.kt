package com.colman.lostandfound.list

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.R
import com.colman.lostandfound.model.Item
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

/** The card opens the item. The checkbox inside it has its own click, so it does not. */
@Composable
fun ItemRow(
    item: Item,
    onClick: () -> Unit,
    onReturnedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(MaterialTheme.spacing.m),
            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painterResource(R.drawable.item_picture),
                contentDescription = null,
                modifier = Modifier.size(56.dp).clip(MaterialTheme.shapes.small),
            )
            Column(Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.list_item_id, item.id),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Checkbox(checked = item.returned, onCheckedChange = onReturnedChange)
        }
    }
}

@ThemePreviews
@Composable
private fun ItemRowPreview() {
    LostAndFoundTheme {
        ItemRow(SampleItems.keys, onClick = {}, onReturnedChange = {})
    }
}

@ThemePreviews
@Composable
private fun LongItemRowPreview() {
    LostAndFoundTheme {
        ItemRow(SampleItems.charger, onClick = {}, onReturnedChange = {})
    }
}
