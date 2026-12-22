package com.colman.lostandfound.newitem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.R
import com.colman.lostandfound.form.ItemForm
import com.colman.lostandfound.form.ItemFormScreen
import com.colman.lostandfound.model.AppData
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class NewItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostAndFoundTheme {
                ItemFormScreen(
                    title = stringResource(R.string.new_title),
                    initialForm = ItemForm(),
                    isIdTaken = { AppData.store.find(it) != null },
                    onSave = { item ->
                        AppData.store.add(item)
                        finish()
                    },
                    onCancel = { finish() },
                )
            }
        }
    }
}
