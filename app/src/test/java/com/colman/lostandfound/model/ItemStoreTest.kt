package com.colman.lostandfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ItemStoreTest {
    private val backpack = SampleItems.backpack
    private val airPods = SampleItems.airPods
    private val store = ItemStore(listOf(backpack, airPods))

    @Test
    fun `a new item is added at the top`() {
        assertTrue(store.add(SampleItems.studentCard))
        assertEquals(listOf(SampleItems.studentCard, backpack, airPods), store.items)
    }

    @Test
    fun `an item with a taken id is not added`() {
        assertFalse(store.add(SampleItems.studentCard.copy(id = backpack.id)))
        assertEquals(listOf(backpack, airPods), store.items)
    }

    @Test
    fun `update changes every field and keeps the position`() {
        val changed = Item(backpack.id, "Green backpack", "03-5555555", "Gym", returned = false)
        assertTrue(store.update(backpack.id, changed))
        assertEquals(listOf(changed, airPods), store.items)
    }

    @Test
    fun `changing the id moves the item to the new id`() {
        val changed = backpack.copy(id = "2000")
        assertTrue(store.update(backpack.id, changed))
        assertNull(store.find(backpack.id))
        assertEquals(changed, store.find("2000"))
        assertEquals(2, store.items.size)
    }

    @Test
    fun `changing the id to a taken id changes nothing`() {
        assertFalse(store.update(backpack.id, backpack.copy(id = airPods.id)))
        assertEquals(listOf(backpack, airPods), store.items)
    }

    @Test
    fun `updating a missing item changes nothing`() {
        assertFalse(store.update("missing", backpack.copy(id = "missing")))
        assertEquals(listOf(backpack, airPods), store.items)
    }

    @Test
    fun `setReturned changes only the status of one item`() {
        store.setReturned(backpack.id, false)
        assertEquals(listOf(backpack.copy(returned = false), airPods), store.items)
        store.setReturned(backpack.id, true)
        assertEquals(listOf(backpack, airPods), store.items)
    }

    @Test
    fun `delete removes one item`() {
        store.delete(backpack.id)
        assertEquals(listOf(airPods), store.items)
    }
}
