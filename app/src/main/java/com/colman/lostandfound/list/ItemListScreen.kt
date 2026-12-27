package com.colman.lostandfound.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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

/** Room for the floating button, so that it never covers the last row's checkbox. */
private val FabSpace = 88.dp

@Composable
fun ItemListScreen(
    items: List<Item>,
    onItemClick: (String) -> Unit,
    onReturnedChange: (String, Boolean) -> Unit,
    onNewItem: () -> Unit,
    onUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ScreenScaffold(
        title = stringResource(R.string.list_title),
        onUp = onUp,
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewItem,
                modifier = Modifier.size(48.dp),
                shape = MaterialTheme.shapes.small,
                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                contentColor = MaterialTheme.colorScheme.onSurface,
                elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp, 0.dp, 0.dp),
            ) {
                Icon(
                    painterResource(R.drawable.ic_add),
                    contentDescription = stringResource(R.string.new_title),
                )
            }
        },
    ) {
        if (items.isEmpty()) {
            Text(
                text = stringResource(R.string.list_empty),
                modifier = Modifier.padding(MaterialTheme.spacing.xl),
                style = MaterialTheme.typography.bodyLarge,
            )
        } else {
            LazyColumn(Modifier.widthIn(max = ContentMaxWidth).fillMaxSize()) {
                items(items, key = { it.id }) { item ->
                    ItemRow(
                        item = item,
                        onClick = { onItemClick(item.id) },
                        onReturnedChange = { onReturnedChange(item.id, it) },
                    )
                    RowLine()
                }
                item { Spacer(Modifier.height(FabSpace)) }
            }
        }
    }
}

/** The thin line between two rows. */
@Composable
private fun RowLine() {
    Box(
        Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(MaterialTheme.colorScheme.outline),
    )
}

@ThemePreviews
@Composable
private fun ItemListScreenPreview() {
    LostAndFoundTheme {
        ItemListScreen(
            items = SampleItems.all,
            onItemClick = {},
            onReturnedChange = { _, _ -> },
            onNewItem = {},
            onUp = {},
        )
    }
}

@ThemePreviews
@Composable
private fun EmptyItemListScreenPreview() {
    LostAndFoundTheme {
        ItemListScreen(
            items = emptyList(),
            onItemClick = {},
            onReturnedChange = { _, _ -> },
            onNewItem = {},
            onUp = {},
        )
    }
}
