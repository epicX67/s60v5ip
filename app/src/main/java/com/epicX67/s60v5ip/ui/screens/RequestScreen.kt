package com.epicX67.s60v5ip.ui.screens

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.net.Uri
import androidx.core.net.toUri
import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class AppItem(
    val appName: String,
    val packageName: String,
    val activityName: String,
    val icon: android.graphics.drawable.Drawable
)

@Composable
fun RequestScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var installedApps by remember { mutableStateOf<List<AppItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    val selectedApps = remember { mutableStateListOf<AppItem>() }

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val pm = context.packageManager
            val intent = Intent(Intent.ACTION_MAIN, null).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
            }

            val resolveInfoList = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.queryIntentActivities(
                    intent,
                    PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_ALL.toLong())
                )
            } else {
                @Suppress("DEPRECATION")
                pm.queryIntentActivities(intent, 0)
            }

            val apps = resolveInfoList.mapNotNull { resolveInfo ->
                val activityInfo = resolveInfo.activityInfo
                // Filter out our own app just in case, and potentially system apps.
                // Usually launcher apps are user apps, but let's filter if it's a pure system app without updates.
                val appInfo = activityInfo.applicationInfo
                val isSystemApp = (appInfo.flags and ApplicationInfo.FLAG_SYSTEM) != 0 &&
                                  (appInfo.flags and ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 0

                if (!isSystemApp) {
                    AppItem(
                        appName = resolveInfo.loadLabel(pm).toString(),
                        packageName = activityInfo.packageName,
                        activityName = activityInfo.name,
                        icon = resolveInfo.loadIcon(pm)
                    )
                } else {
                    null
                }
            }.sortedBy { it.appName.lowercase() }

            installedApps = apps
            isLoading = false
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(installedApps, key = { "${it.packageName}/${it.activityName}" }) { app ->
                    val isSelected = selectedApps.contains(app)
                    AppListItem(
                        app = app,
                        isSelected = isSelected,
                        onToggle = {
                            if (isSelected) {
                                selectedApps.remove(app)
                            } else {
                                selectedApps.add(app)
                            }
                        }
                    )
                }
            }

            ExtendedFloatingActionButton(
                onClick = {
                    if (selectedApps.isNotEmpty()) {
                        sendIconRequestEmail(context, selectedApps)
                    } else {
                        android.widget.Toast.makeText(context, "Please select at least one app", android.widget.Toast.LENGTH_SHORT).show()
                    }
                },
                icon = { Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send Request") },
                text = { Text(if (selectedApps.isNotEmpty()) "Send Request (${selectedApps.size})" else "Select Apps") },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun AppListItem(
    app: AppItem,
    isSelected: Boolean,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggle),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val bitmap = remember(app.icon) { app.icon.toBitmap().asImageBitmap() }
            Image(
                bitmap = bitmap,
                contentDescription = app.appName,
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = app.appName,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = app.packageName,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = app.activityName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Checkbox(
                checked = isSelected,
                onCheckedChange = null // Handled by Card click
            )
        }
    }
}

private fun sendIconRequestEmail(context: Context, apps: List<AppItem>) {
    val subject = "S60 Icon Pack - Icon Request"
    val emailTo = "epicx67.support@gmail.com"

    val body = buildString {
        appendLine("Please add support for the following apps:")
        appendLine()
        for (app in apps) {
            appendLine("App Name: ${app.appName}")
            appendLine("Package Name: ${app.packageName}")
            appendLine("Activity Name: ${app.activityName}")
            appendLine("<item component=\"ComponentInfo{${app.packageName}/${app.activityName}}\" drawable=\"ic_s60_${app.packageName.replace('.', '_')}\" />")
            appendLine()
        }
    }

    val mailtoUri = "mailto:$emailTo?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}".toUri()
    val intent = Intent(Intent.ACTION_SENDTO, mailtoUri).apply {
        putExtra(Intent.EXTRA_EMAIL, arrayOf(emailTo))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
    }

    try {
        context.startActivity(Intent.createChooser(intent, "Send request via..."))
    } catch (_: Exception) {
        android.widget.Toast.makeText(
            context,
            "No email app found to send the request",
            android.widget.Toast.LENGTH_SHORT,
        ).show()
    }
}
