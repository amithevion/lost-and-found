package com.colman.lostandfound.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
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
    modifier: Modifier = Modifier,
) {
    ScreenScaffold(
        title = stringResource(R.string.app_name),
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(onClick = onNewItem) {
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
            val spacing = MaterialTheme.spacing
            LazyColumn(
                modifier = Modifier.widthIn(max = ContentMaxWidth).fillMaxSize(),
                contentPadding = PaddingValues(
                    start = spacing.l,
                    top = spacing.s,
                    end = spacing.l,
                    bottom = FabSpace,
                ),
                verticalArrangement = Arrangement.spacedBy(spacing.s),
            ) {
                items(items, key = { it.id }) { item ->
                    ItemRow(
                        item = item,
                        onClick = { onItemClick(item.id) },
                        onReturnedChange = { onReturnedChange(item.id, it) },
                    )
                }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun ItemListScreenPreview() {
    LostAndFoundTheme {
        ItemListScreen(SampleItems.all, onItemClick = {}, onReturnedChange = { _, _ -> }, onNewItem = {})
    }
}

@ThemePreviews
@Composable
private fun EmptyItemListScreenPreview() {
    LostAndFoundTheme {
        ItemListScreen(emptyList(), onItemClick = {}, onReturnedChange = { _, _ -> }, onNewItem = {})
    }
}
