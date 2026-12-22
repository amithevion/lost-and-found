package com.colman.lostandfound.details

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.colman.lostandfound.EXTRA_ITEM_ID
import com.colman.lostandfound.model.AppData
import com.colman.lostandfound.ui.ItemGoneScreen
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class ItemDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostAndFoundTheme {
                val item = AppData.store.find(intent.getStringExtra(EXTRA_ITEM_ID).orEmpty())
                if (item == null) {
                    ItemGoneScreen(onUp = { finish() })
                } else {
                    ItemDetailsScreen(
                        item = item,
                        onEdit = {},
                        onUp = { finish() },
                    )
                }
            }
        }
    }
}
