package com.colman.lostandfound.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.R
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

/** The one static picture that every item uses. */
@Composable
fun ItemPicture(modifier: Modifier = Modifier) {
    Image(
        painterResource(R.drawable.item_picture),
        contentDescription = null,
        modifier = modifier.size(64.dp),
    )
}

@ThemePreviews
@Composable
private fun ItemPicturePreview() {
    LostAndFoundTheme { ItemPicture() }
}
