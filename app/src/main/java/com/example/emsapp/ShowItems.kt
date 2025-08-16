package com.example.emsapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.emsapp.data.AppDataContainer
import com.example.emsapp.data.ItemsRepository
import com.example.emsapp.viewmodel.ItemsViewModel

@Composable
fun ShowItems(modifier: Modifier = Modifier) {
    val repository: ItemsRepository = AppDataContainer(context = LocalContext.current).itemsRepository
    val viewModel = ItemsViewModel(repository)
    val items by viewModel.items.collectAsState()
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = modifier
        ) {
            items(items) { item ->
                ListItem(
                    headlineContent = { Text(text = item.name) }
                )
            }

        }
        FloatingActionButton(
            modifier = modifier.align(alignment = Alignment.BottomEnd),
            onClick = {

            }
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null
            )
        }
    }
}