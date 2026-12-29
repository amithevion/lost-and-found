package com.colman.lostandfound.details

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.colman.lostandfound.EXTRA_ITEM_ID
import com.colman.lostandfound.RESULT_ITEM_DELETED
import com.colman.lostandfound.edit.EditItemActivity
import com.colman.lostandfound.model.AppData
import com.colman.lostandfound.ui.ItemGoneScreen
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class ItemDetailsActivity : ComponentActivity() {
    /** True from the first tap on Edit until this screen is back, so that a double tap opens one. */
    private var isOpening = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostAndFoundTheme {
                // Not only the Intent's id: editing can change it while this screen is open.
                var itemId by rememberSaveable {
                    mutableStateOf(intent.getStringExtra(EXTRA_ITEM_ID).orEmpty())
                }
                val editItem = rememberLauncherForActivityResult(
                    ActivityResultContracts.StartActivityForResult(),
                ) { result ->
                    when (result.resultCode) {
                        Activity.RESULT_OK -> itemId = result.data?.getStringExtra(EXTRA_ITEM_ID) ?: itemId
                        RESULT_ITEM_DELETED -> finish()
                    }
                }
                val item = AppData.store.find(itemId)
                if (item == null) {
                    ItemGoneScreen(onUp = { finish() })
                } else {
                    ItemDetailsScreen(
                        item = item,
                        onEdit = {
                            if (!isOpening) {
                                isOpening = true
                                val intent = Intent(this, EditItemActivity::class.java)
                                editItem.launch(intent.putExtra(EXTRA_ITEM_ID, item.id))
                            }
                        },
                        onUp = { finish() },
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        isOpening = false
    }
}
