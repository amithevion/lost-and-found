package com.colman.lostandfound.model

object SampleItems {
    val backpack = Item(
        id = "LF-1024",
        title = "Black backpack",
        phone = "054-1234567",
        location = "Library, 2nd floor",
        returned = true,
    )
    val airPods = Item(
        id = "LF-1025",
        title = "AirPods case",
        phone = "050-7654321",
        location = "Cafeteria",
        returned = true,
    )
    val studentCard = Item(
        id = "LF-1026",
        title = "Student card",
        phone = "052-1112222",
        location = "Main lecture hall",
        returned = true,
    )
    val bottle = Item(
        id = "LF-1027",
        title = "Water bottle",
        phone = "+972 54 333 4444",
        location = "Gym",
        returned = true,
    )
    val all = listOf(backpack, airPods, studentCard, bottle)

    /** For the previews only: a title that does not fit in one line. */
    val longTitle = airPods.copy(title = "Black Lenovo laptop charger with a frayed cable and a red tag")
}
