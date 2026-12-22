package com.colman.lostandfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ItemStoreTest {
    private val bottle = SampleItems.bottle
    private val keys = SampleItems.keys
    private val store = ItemStore(listOf(bottle, keys))

    @Test
    fun `a new item is added at the top`() {
        assertTrue(store.add(SampleItems.charger))
        assertEquals(listOf(SampleItems.charger, bottle, keys), store.items)
    }

    @Test
    fun `an item with a taken id is not added`() {
        assertFalse(store.add(SampleItems.charger.copy(id = bottle.id)))
        assertEquals(listOf(bottle, keys), store.items)
    }

    @Test
    fun `update changes every field and keeps the position`() {
        val changed = Item(bottle.id, "Green bottle", "03-5555555", "Gym", returned = true)
        assertTrue(store.update(bottle.id, changed))
        assertEquals(listOf(changed, keys), store.items)
    }

    @Test
    fun `changing the id moves the item to the new id`() {
        val changed = bottle.copy(id = "2000")
        assertTrue(store.update(bottle.id, changed))
        assertNull(store.find(bottle.id))
        assertEquals(changed, store.find("2000"))
        assertEquals(2, store.items.size)
    }

    @Test
    fun `changing the id to a taken id changes nothing`() {
        assertFalse(store.update(bottle.id, bottle.copy(id = keys.id)))
        assertEquals(listOf(bottle, keys), store.items)
    }

    @Test
    fun `updating a missing item changes nothing`() {
        assertFalse(store.update("missing", bottle.copy(id = "missing")))
        assertEquals(listOf(bottle, keys), store.items)
    }

    @Test
    fun `setReturned changes only the status of one item`() {
        store.setReturned(bottle.id, true)
        assertEquals(listOf(bottle.copy(returned = true), keys), store.items)
        store.setReturned(bottle.id, false)
        assertEquals(listOf(bottle, keys), store.items)
    }

    @Test
    fun `delete removes one item`() {
        store.delete(bottle.id)
        assertEquals(listOf(keys), store.items)
    }
}
