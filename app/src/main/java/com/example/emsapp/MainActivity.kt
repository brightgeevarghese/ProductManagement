package com.example.emsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.emsapp.data.AppContainer
import com.example.emsapp.data.AppDataContainer
import com.example.emsapp.nav.AppNavGraph
import com.example.emsapp.ui.theme.EmsappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appContainer = AppDataContainer(this)
        setContent {
            AppNavGraph(appContainer.itemsRepository)
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EmsappTheme {
//        Greeting("Android")
        SearchData()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchData(modifier: Modifier = Modifier) {
    //Use remember and mutableStateOf to manage the state of the search query
    var searchQuery by remember { mutableStateOf("") }
    //Data will be searched from this list of data.
    var items = listOf("Apple", "Banana", "Cherry", "Date", "Elderberry", "Fig", "Grape", "Honeydew")
    val filteredItems = items.filter { it.contains(searchQuery, ignoreCase = true) }
    //whether this search bar is expanded and showing search results
    var expanded by remember { mutableStateOf(false) }

    SearchBar(
        modifier = modifier,
        //whether this search bar is expanded and showing search results.
        expanded = expanded,
        //The callback to be invoked when this search bar's expanded state is changed.
        onExpandedChange = { expanded = it },
        inputField = {
            SearchBarDefaults.InputField(
                query = searchQuery,//the query text to be shown in the input field
                //he callback to be invoked when the input service updates the query.
                // An updated text comes as a parameter of the callback.
                onQueryChange = { searchQuery = it },
                //The callback to be invoked when the input service triggers the ImeAction.Search action.
                // The current query comes as a parameter of the callback.
                onSearch = { expanded = true },
                //The callback to be invoked when the search bar's expanded state is changed.
                onExpandedChange = { expanded = it },
                expanded = expanded,//whether the search bar is expanded and showing search results.
                placeholder = { Text("Search") }
            )
        },
        content = {
            if (filteredItems.isNotEmpty()) {
                LazyColumn {
                    items(filteredItems.size) { index ->
                        Text(text = filteredItems[index])
                    }
                }
            }
        }
    )
    BackHandler {
        if (expanded) {
            expanded = false
        }
    }
}

/***
 *         query: String,
 *  *         onQueryChange: (String) -> Unit,
 *  *         onSearch: (String) -> Unit,
 *  *         expanded: Boolean,
 *  *         onExpandedChange: (Boolean) -> Unit,
 */