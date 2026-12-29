package com.colman.lostandfound.edit

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.EXTRA_ITEM_ID
import com.colman.lostandfound.R
import com.colman.lostandfound.RESULT_ITEM_DELETED
import com.colman.lostandfound.form.ItemFormScreen
import com.colman.lostandfound.form.toForm
import com.colman.lostandfound.model.AppData
import com.colman.lostandfound.model.Item
import com.colman.lostandfound.ui.ItemGoneScreen
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class EditItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Read once, not in setContent: after a save or a delete the old id is gone from the
        // store, and the screen would show "no longer exists" while it closes.
        val original = AppData.store.find(intent.getStringExtra(EXTRA_ITEM_ID).orEmpty())
        setContent {
            LostAndFoundTheme {
                if (original == null) {
                    ItemGoneScreen(onUp = { finish() })
                } else {
                    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }
                    ItemFormScreen(
                        title = stringResource(R.string.edit_title),
                        initialForm = original.toForm(),
                        isIdTaken = { it != original.id && AppData.store.find(it) != null },
                        onSave = { save(original.id, it) },
                        onCancel = { finish() },
                        onDelete = { showDeleteDialog = true },
                    )
                    if (showDeleteDialog) {
                        DeleteItemDialog(
                            itemTitle = original.title,
                            onConfirm = { delete(original.id) },
                            onDismiss = { showDeleteDialog = false },
                        )
                    }
                }
            }
        }
    }

    private fun save(originalId: String, item: Item) {
        if (AppData.store.update(originalId, item)) {
            setResult(RESULT_OK, Intent().putExtra(EXTRA_ITEM_ID, item.id))
            finish()
        } else {
            Toast.makeText(this, R.string.error_not_saved, Toast.LENGTH_SHORT).show()
        }
    }

    private fun delete(id: String) {
        AppData.store.delete(id)
        setResult(RESULT_ITEM_DELETED)
        finish()
    }
}
