package com.example.emsapp

import android.R.attr.name
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.emsapp.viewmodel.ItemsViewModel
import androidx.compose.runtime.collectAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsScreen(
    modifier: Modifier = Modifier,
    viewModel: ItemsViewModel
) {
    val items: List<Item> by viewModel.items.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var editDialog by remember { mutableStateOf(false) }

    var query by remember { mutableStateOf("") }
    val filteredItems = items.filter { it.name.contains(query, ignoreCase = true) }
    var expanded by remember { mutableStateOf(false) }
    Scaffold(
        modifier = modifier.padding(top = 50.dp),
        topBar = {
            DockedSearchBar(
                inputField = {
                    SearchBarDefaults.InputField(
                        query = query,
                        onQueryChange = { query = it },
                        onSearch = { expanded = false },
                        expanded = false,
                        onExpandedChange = {expanded = !it},
                        placeholder = { Text("Search") }
                    )
                },
                expanded = expanded,
                onExpandedChange = {booleanData -> expanded = booleanData},
            ) {
                Text(
                    text = "Search $query",
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) {
        innerPadding ->
        LazyColumn(
            contentPadding = innerPadding,
            modifier = modifier
        ) {
            items(filteredItems.size) {
                    index ->
                ListItem(
                    headlineContent = {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(filteredItems[index].name, modifier = Modifier.weight(2f))
                            Text("${filteredItems[index].quantity}", modifier = Modifier.weight(1f))
                            Text("$${filteredItems[index].price}", modifier = Modifier.weight(1f), textAlign = TextAlign.End)
                        }
//                        Text("${filteredItems[index].name}      : ${filteredItems[index].quantity} : $${filteredItems[index].price}")
                                      },
                    trailingContent = {
                        Row {
                            IconButton(
                                onClick = {
                                    viewModel.setCurrentItem(filteredItems[index])
                                    val foundItem = viewModel.currentItem.value
                                    editDialog = true
                                    showDialog = true
                                }
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit")
                            }
                            IconButton(
                                onClick = {
                                    viewModel.deleteItem(filteredItems[index])
                                }
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete")
                            }

                        }
                    }
                )
            }
//            items(
//                count = items.size
//            ) { index ->
//                ListItem(
//                    headlineContent = { Text("${items[index].id} ${items[index].name} - ${items[index].quantity} $${items[index].price}") },
//                    trailingContent = {
//                        Row {
//                            IconButton(
//                                onClick = {
//                                    viewModel.setCurrentItem(items[index])
//                                    val foundItem = viewModel.currentItem.value
//                                    Log.d("ItemsScreen", "Found item: $foundItem")
//                                    editDialog = true
//                                    showDialog = true
//                                    Log.d("ItemsScreen", "Opened for editing: $foundItem")
//                                }
//                            ) {
//                                Icon(Icons.Default.Edit, contentDescription = "Edit")
//                            }
//                            IconButton(
//                                onClick = {
//                                    viewModel.deleteItem(items[index])
//                                }
//                            ) {
//                                Icon(Icons.Default.Delete, contentDescription = "Delete")
//                            }
//                        }
//                    }
//                )
//            }
        }
    }

    if (showDialog) {
        AddItemDialog(
            onDismiss = { showDialog = false
            editDialog = false
                        },
            onConfirm = { name, quantity, price ->
//                if (editDialog){
//                    val modifiedItem = Item(id = viewModel.currentItem.value!!.id, name = name, price = price, quantity = quantity)
//                    viewModel.editItem(modifiedItem)
//                    editDialog = false
//                    showDialog = false
//                    return@AddItemDialog
//                }
                viewModel.addItem(name, price, quantity)
                Log.d("ItemsScreen", "Item added: $name, $price, $quantity")
                showDialog = false
            }
        )

    }
    if (editDialog){
        AddItemDialog(
            onDismiss = {
                showDialog = false
                editDialog = false
            },
            onConfirm = { name, quantity, price ->
                val modifiedItem = Item(
                    id = viewModel.currentItem.value!!.id,
                    name = name,
                    price = price,
                    quantity = quantity
                )
                viewModel.editItem(modifiedItem)
                editDialog = false
                showDialog = false
            },
            initialName = viewModel.currentItem.collectAsState().value!!.name,
            initialQuantity = viewModel.currentItem.collectAsState().value!!.quantity,
            initialPrice = viewModel.currentItem.collectAsState().value!!.price
        )
//        return@AddItemDialog
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, Int, Double) -> Unit,
    initialName: String = "",
    initialQuantity: Int = 0,
    initialPrice: Double = 0.0
) {
    var name by remember { mutableStateOf(initialName) }
    var quantity by remember { mutableStateOf(initialQuantity.toString()) }
    var price by remember { mutableStateOf(initialPrice.toString()) }

    BasicAlertDialog(
        onDismissRequest = onDismiss,
    ) {
        Surface {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") }
                )
                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    label = { Text("Quantity") }
                )
                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Price") }
                )
                Row {
                    Button(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            onConfirm(name, quantity.toInt(), price.toDouble())
                        }
                    ) {
                        Text("Add")
                    }
                }
            }
        }
    }
}