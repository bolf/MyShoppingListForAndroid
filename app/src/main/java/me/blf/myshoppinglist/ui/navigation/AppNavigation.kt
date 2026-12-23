package me.blf.myshoppinglist.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArtTrack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import me.blf.myshoppinglist.ui.screen.purchasing.PurchasingsScreen
import me.blf.myshoppinglist.ui.screen.store.StoresScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Purchasings : Screen("purchasings", "Покупки", Icons.Default.ShoppingCart)
    data object ShoppingItems : Screen("shoppingItems", "Товары", Icons.Default.ArtTrack)
    data object ShoppingItemsCategories :
        Screen("shoppingItemsCategories", "Категории товаров", Icons.Default.Category)
    data object Stores : Screen("stores", "Магазины", Icons.Default.Storefront)
}

@Composable
fun MyShoppingListModalNavigationDrawer() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val screens = listOf(
        Screen.Purchasings, Screen.ShoppingItems, Screen.ShoppingItemsCategories, Screen.Stores
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val currentScreen = screens.find { screen ->
        currentDestination?.hierarchy?.any { it.route == screen.route } == true
    } ?: Screen.Purchasings

    ModalNavigationDrawer(
        drawerState = drawerState, drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Мои покупки : Навигация",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 12.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp))
                screens.forEach { screen ->
                    val isSelected = currentDestination?.hierarchy?.any {
                        it.route == screen.route
                    } == true
                    NavigationDrawerItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.title) },
                        selected = isSelected,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }) {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text(currentScreen.title) }, navigationIcon = {
                    IconButton(onClick = { scope.launch { drawerState.open() } }) {
                        Icon(Icons.Default.Menu, contentDescription = "Меню")
                    }
                })
            }) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Purchasings.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Purchasings.route) {
                    PurchasingsScreen()
                }
                composable(Screen.ShoppingItems.route) {
                    ScreenContent("Экран: Товары")
                }
                composable(Screen.ShoppingItemsCategories.route) {
                    ScreenContent("Экран: Категории товаров")
                }
                composable(Screen.Stores.route) {
                    StoresScreen()
                }
            }
        }
    }
}

@Composable
private fun ScreenContent(text: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = text, style = MaterialTheme.typography.headlineSmall)
    }
}
