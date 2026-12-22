package com.colman.lostandfound.model

import androidx.compose.runtime.mutableStateListOf

/**
 * The in-memory "database". The id is the only identity of an item, so it must stay unique.
 * The list is observable: a screen that reads [items] redraws when an item changes.
 */
class ItemStore(initialItems: List<Item> = emptyList()) {
    private val _items = mutableStateListOf<Item>().apply { addAll(initialItems) }
    val items: List<Item> get() = _items

    fun find(id: String): Item? = _items.firstOrNull { it.id == id }

    /** Returns false, and changes nothing, if the id is taken. */
    fun add(item: Item): Boolean {
        if (find(item.id) != null) return false
        _items.add(0, item)
        return true
    }

    /**
     * Replaces the item that had [originalId]. The new item may have a different id.
     * Returns false, and changes nothing, if there is no such item or the new id is taken.
     */
    fun update(originalId: String, item: Item): Boolean {
        val index = _items.indexOfFirst { it.id == originalId }
        if (index == -1) return false
        if (item.id != originalId && find(item.id) != null) return false
        _items[index] = item
        return true
    }

    fun setReturned(id: String, returned: Boolean) {
        val item = find(id) ?: return
        update(id, item.copy(returned = returned))
    }

    fun delete(id: String) {
        _items.removeAll { it.id == id }
    }
}

/** The one store that the four Activities share. It lives as long as the process. */
object AppData {
    val store = ItemStore(SampleItems.all)
}
