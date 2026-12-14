package com.epicX67.s60v5ip.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.AppShortcut
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

import com.epicX67.s60v5ip.ui.screens.HomeScreen
import com.epicX67.s60v5ip.ui.screens.IconsScreen
import com.epicX67.s60v5ip.ui.screens.ApplyScreen
import com.epicX67.s60v5ip.ui.screens.RequestScreen
import com.epicX67.s60v5ip.ui.screens.AboutScreen

sealed interface TopLevelRoute {
    val icon: ImageVector
    val label: String
}

@Serializable
data object HomeRoute : TopLevelRoute {
    override val icon = Icons.Rounded.Home
    override val label = "Home"
}

@Serializable
data object IconsRoute : TopLevelRoute {
    override val icon = Icons.Rounded.AppShortcut
    override val label = "Icons"
}

@Serializable
data object ApplyRoute : TopLevelRoute {
    override val icon = Icons.Rounded.CheckCircle
    override val label = "Apply"
}

@Serializable
data object RequestRoute : TopLevelRoute {
    override val icon = Icons.AutoMirrored.Rounded.Help
    override val label = "Request"
}

@Serializable
data object AboutRoute : TopLevelRoute {
    override val icon = Icons.Rounded.Info
    override val label = "About"
}

val TOP_LEVEL_ROUTES: List<TopLevelRoute> = listOf(HomeRoute, IconsRoute, ApplyRoute, RequestRoute, AboutRoute)

@Composable
fun MainScreen() {
    val topLevelBackStack = remember { TopLevelBackStack<Any>(HomeRoute) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                TOP_LEVEL_ROUTES.forEach { topLevelRoute ->
                    val isSelected = topLevelRoute == topLevelBackStack.topLevelKey
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            topLevelBackStack.addTopLevel(topLevelRoute)
                        },
                        icon = {
                            Icon(
                                imageVector = topLevelRoute.icon,
                                contentDescription = topLevelRoute.label
                            )
                        },
                        label = {
                            Text(topLevelRoute.label)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = topLevelBackStack.backStack,
            onBack = { topLevelBackStack.removeLast() },
            entryProvider = entryProvider {
                entry<HomeRoute> { HomeScreen(Modifier.padding(innerPadding)) }
                entry<IconsRoute> { IconsScreen(Modifier.padding(innerPadding)) }
                entry<ApplyRoute> { ApplyScreen(Modifier.padding(innerPadding)) }
                entry<RequestRoute> { RequestScreen(Modifier.padding(innerPadding)) }
                entry<AboutRoute> { AboutScreen(Modifier.padding(innerPadding)) }
            }
        )
    }
}

class TopLevelBackStack<T : Any>(startKey: T) {
    // Maintain a stack for each top level route
    private var topLevelStacks: LinkedHashMap<T, SnapshotStateList<T>> = linkedMapOf(
        startKey to mutableStateListOf(startKey)
    )

    // Expose the current top level route for consumers
    var topLevelKey by mutableStateOf(startKey)
        private set

    // Expose the back stack so it can be rendered by the NavDisplay
    val backStack = mutableStateListOf(startKey)

    private fun updateBackStack() =
        backStack.apply {
            clear()
            addAll(topLevelStacks.flatMap { it.value })
        }

    fun addTopLevel(key: T) {
        // If the top level doesn't exist, add it
        if (topLevelStacks[key] == null) {
            topLevelStacks[key] = mutableStateListOf(key)
        } else {
            // Otherwise just move it to the end of the stacks
            topLevelStacks.apply {
                remove(key)?.let {
                    put(key, it)
                }
            }
        }
        topLevelKey = key
        updateBackStack()
    }

    fun add(key: T) {
        topLevelStacks[topLevelKey]?.add(key)
        updateBackStack()
    }

    fun removeLast() {
        val removedKey = topLevelStacks[topLevelKey]?.removeLastOrNull()
        // If the removed key was a top level key, remove the associated top level stack
        topLevelStacks.remove(removedKey)
        topLevelKey = topLevelStacks.keys.last()
        updateBackStack()
    }
}