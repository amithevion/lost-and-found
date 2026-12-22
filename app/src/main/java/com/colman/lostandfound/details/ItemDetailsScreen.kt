package com.colman.lostandfound.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.R
import com.colman.lostandfound.model.Item
import com.colman.lostandfound.model.SampleItems
import com.colman.lostandfound.ui.ScreenScaffold
import com.colman.lostandfound.ui.ThemePreviews
import com.colman.lostandfound.ui.theme.ContentMaxWidth
import com.colman.lostandfound.ui.theme.LostAndFoundTheme
import com.colman.lostandfound.ui.theme.spacing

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
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(MaterialTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.l),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painterResource(R.drawable.item_picture),
                contentDescription = null,
                modifier = Modifier.size(160.dp).clip(MaterialTheme.shapes.large),
            )
            Card(Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(MaterialTheme.spacing.l),
                    verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
                ) {
                    DetailField(stringResource(R.string.item_title), item.title)
                    DetailField(stringResource(R.string.item_id), item.id)
                    DetailField(stringResource(R.string.item_phone), item.phone)
                    DetailField(stringResource(R.string.item_location), item.location)
                    DetailField(
                        label = stringResource(R.string.details_status),
                        value = stringResource(
                            if (item.returned) R.string.item_returned else R.string.details_not_returned,
                        ),
                    )
                }
            }
            Button(onClick = onEdit, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.action_edit))
            }
        }
    }
}

@Composable
private fun DetailField(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}

@ThemePreviews
@Composable
private fun ItemDetailsScreenPreview() {
    LostAndFoundTheme {
        ItemDetailsScreen(SampleItems.charger, onEdit = {}, onUp = {})
    }
}
