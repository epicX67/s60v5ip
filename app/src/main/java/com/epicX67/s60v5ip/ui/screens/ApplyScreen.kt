package com.epicX67.s60v5ip.ui.screens

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Launch
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class LauncherInfo(
    val name: String,
    val packageName: String,
    val alternatePackages: List<String> = emptyList(),
    val applyAction: (Context, String) -> Intent?
)

val supportedLaunchers = listOf(
    LauncherInfo("Nova", "com.teslacoilsw.launcher") { _, pkg ->
        Intent("com.teslacoilsw.launcher.APPLY_ICON_THEME").apply {
            setPackage("com.teslacoilsw.launcher")
            putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_TYPE", "GO")
            putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_PACKAGE", pkg)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    },
    LauncherInfo("Smart", "ginlemon.flowerfree") { _, pkg ->
        Intent("ginlemon.smartlauncher.setGSLTHEME").apply {
            putExtra("package", pkg)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    },
    LauncherInfo("Action", "com.actionlauncher.playstore") { _, pkg ->
        Intent("com.actionlauncher.playstore.APPLY_ICON_THEME").apply {
            putExtra("com.actionlauncher.playstore.extra.ICON_THEME_PACKAGE", pkg)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    },
    LauncherInfo("Lawnchair", "app.lawnchair.play", listOf("app.lawnchair")) { _, _ -> null },
    LauncherInfo("Niagara", "bitpit.launcher") { _, _ -> null },
    LauncherInfo("Apex", "com.anddoes.launcher") { _, pkg ->
        Intent("com.anddoes.launcher.SET_THEME").apply {
            putExtra("com.anddoes.launcher.THEME_PACKAGE_NAME", pkg)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    }
)

fun applyLauncher(context: Context, launcher: LauncherInfo) {
    val applyIntent = launcher.applyAction(context, context.packageName)
    var success = false

    if (applyIntent != null) {
        try {
            context.startActivity(applyIntent)
            success = true
        } catch (_: Exception) {
            // Failed to launch apply intent
        }
    }

    if (!success) {
        // Try opening the app or fallback to Play Store
        val launchIntent = (listOf(launcher.packageName) + launcher.alternatePackages)
            .firstNotNullOfOrNull { pkg -> context.packageManager.getLaunchIntentForPackage(pkg) }
        if (launchIntent != null) {
            context.startActivity(launchIntent)
        } else {
            try {
                val intent = Intent(Intent.ACTION_VIEW, "market://details?id=${launcher.packageName}".toUri())
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            } catch (_: Exception) {
                val intent = Intent(Intent.ACTION_VIEW, "https://play.google.com/store/apps/details?id=${launcher.packageName}".toUri())
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }
            Toast.makeText(context, "${launcher.name} Launcher not installed", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun ApplyScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Apply Theme",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        Text(
            text = "Select a launcher to apply the icon pack.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            items(supportedLaunchers) { launcher ->
                LauncherCard(launcher = launcher) {
                    applyLauncher(context, launcher)
                }
            }
        }
    }
}

@Composable
fun LauncherCard(launcher: LauncherInfo, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        shape = MaterialTheme.shapes.large
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Launch,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = launcher.name,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
