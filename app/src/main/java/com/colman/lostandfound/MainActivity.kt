package com.colman.lostandfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.colman.lostandfound.details.ItemDetailsActivity
import com.colman.lostandfound.list.ItemListScreen
import com.colman.lostandfound.model.AppData
import com.colman.lostandfound.newitem.NewItemActivity
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class MainActivity : ComponentActivity() {
    /** True from the first tap until this screen is back, so that a double tap opens one screen. */
    private var isOpening = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostAndFoundTheme {
                ItemListScreen(
                    items = AppData.store.items,
                    onItemClick = { id -> openDetails(id) },
                    onReturnedChange = { id, returned -> AppData.store.setReturned(id, returned) },
                    onNewItem = { open(Intent(this, NewItemActivity::class.java)) },
                    onUp = { finish() },
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        isOpening = false
    }

    private fun openDetails(id: String) {
        val intent = Intent(this, ItemDetailsActivity::class.java)
        open(intent.putExtra(EXTRA_ITEM_ID, id))
    }

    private fun open(intent: Intent) {
        if (isOpening) return
        isOpening = true
        startActivity(intent)
    }
}
