package com.example.emsapp.nav

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.ui.rememberSceneSetupNavEntryDecorator
import com.example.emsapp.HomeScreen
import com.example.emsapp.ItemsScreen
import com.example.emsapp.data.ItemsRepository
import com.example.emsapp.viewmodel.ItemsViewModel


@Composable
fun AppNavGraph(itemsRepository: ItemsRepository) {
    //create a backstack
    val backStack: NavBackStack = rememberNavBackStack<AppNavKey>(AppNavKey.Home)
    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry(AppNavKey.Home) {
                HomeScreen(onNavigateToItems = { backStack.add(AppNavKey.Items) })
            }
            entry(AppNavKey.Items) {
                val viewModel: ItemsViewModel = viewModel {
                    ItemsViewModel(itemsRepository)
                }
                ItemsScreen(viewModel = viewModel)
            }
        }
    )
}