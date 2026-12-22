package com.colman.lostandfound.model

data class Item(
    val id: String,
    val title: String,
    val phone: String,
    val location: String,
    val returned: Boolean = false,
)
