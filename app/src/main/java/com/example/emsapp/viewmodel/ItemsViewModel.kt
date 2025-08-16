package com.example.emsapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.emsapp.Item
import com.example.emsapp.data.ItemsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ItemsViewModel(
    private val itemsRepository: ItemsRepository
): ViewModel() {
    val items = itemsRepository.getAllItemsStream()
        .stateIn(
            scope = viewModelScope, // Collection runs as long as the ViewModel is alive.
            //Starts collecting when at least one UI subscriber exists.
            //Stops collecting 5 seconds after the last subscriber disappears (grace period).
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList() //Initial value shown before the first emission.
        )
    private val _currentItem = MutableStateFlow<Item?>(null)
    val currentItem = _currentItem.asStateFlow()

    fun addItem(name: String, price: Double, quantity: Int) {
        Log.d("ItemsViewModel", "Adding item: $name, $price, $quantity")
        viewModelScope.launch {
            Log.d("ItemsViewModel", "Adding item: $name, $price, $quantity")
            itemsRepository.insertItem(Item(name = name, price = price, quantity = quantity))
        }
    }
    fun deleteItem(item: Item) {
        viewModelScope.launch {
            itemsRepository.deleteItem(item)
        }
    }
    fun editItem(item: Item) {
        viewModelScope.launch {
            itemsRepository.updateItem(item)
        }

    }

    fun setCurrentItem(item: Item) {
        _currentItem.value = item
    }
    
    fun findItem(id: Int) {
        viewModelScope.launch {
            itemsRepository.getItemStream(id).collect {
                _currentItem.value = it
            }
        }
        currentItem
    }
}