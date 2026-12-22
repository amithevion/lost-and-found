package com.colman.lostandfound.model

object SampleItems {
    val bottle = Item(
        id = "1001",
        title = "Blue water bottle",
        phone = "050-1234567",
        location = "Library, 2nd floor",
    )
    val keys = Item(
        id = "1002",
        title = "Keys with a red tag",
        phone = "052-7654321",
        location = "Cafeteria",
        returned = true,
    )
    val charger = Item(
        id = "1003",
        title = "Black Lenovo laptop charger with a frayed cable",
        phone = "+972 54 111 2222",
        location = "Main lecture hall",
    )
    val all = listOf(bottle, keys, charger)
}
