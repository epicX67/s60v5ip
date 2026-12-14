package com.epicX67.s60v5ip.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.HourglassEmpty
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

data class IconEntry(
    val name: String,
    val drawableRes: Int? = null,
)

private val popularYetToComeNames = listOf(
    "Instagram",
    "Facebook",
    "Messenger",
    "X (Twitter)",
    "TikTok",
    "Snapchat",
    "Discord",
    "Reddit",
    "Netflix",
    "Prime Video",
    "Disney+",
    "Twitch",
    "Google Photos",
    "LinkedIn",
    "Pinterest",
    "Uber",
    "PayPal",
    "Slack",
    "Zoom",
    "Shazam",
)

val allIcons: List<IconEntry> by lazy {
    val available = GeneratedIcons.available
    val availableNamesLower = available.map { it.name.lowercase() }.toSet()
    val yetToCome = popularYetToComeNames
        .filter { it.lowercase() !in availableNamesLower }
        .map { IconEntry(name = it, drawableRes = null) }
    available + yetToCome
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconsScreen(modifier: Modifier = Modifier) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredIcons = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            allIcons
        } else {
            allIcons.filter { (name, _) -> name.contains(searchQuery, ignoreCase = true) }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        SearchBar(
            inputField = {
                SearchBarDefaults.InputField(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    onSearch = { },
                    expanded = false,
                    onExpandedChange = { },
                    placeholder = { Text("Search icons") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Search") },
                )
            },
            expanded = false,
            onExpandedChange = { },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            content = {},
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(100.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp),
        ) {
            items(filteredIcons, key = { it.name }) { item ->
                Card(
                    modifier = Modifier.aspectRatio(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        if (item.drawableRes != null) {
                            Image(
                                painter = painterResource(id = item.drawableRes),
                                contentDescription = item.name,
                                modifier = Modifier.size(48.dp),
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.HourglassEmpty,
                                contentDescription = "Yet to come",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.size(32.dp),
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Yet to come",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                                textAlign = TextAlign.Center,
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}
