import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputDirectory
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction
import java.io.File

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrains.kotlin.plugin.serialization)
}

android {
    namespace = "com.epicX67.s60v5ip"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.epicX67.s60v5ip"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
            optimization {
                enable = true
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.serialization.core)
    testImplementation(libs.androidx.core)
    testImplementation(libs.androidx.junit)
    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.runner)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}

abstract class SyncS60IconPackXmlTask : DefaultTask() {
    @get:InputDirectory
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val drawableDir: DirectoryProperty

    @get:InputFile
    @get:PathSensitive(PathSensitivity.NONE)
    abstract val appfilterFile: RegularFileProperty

    @get:OutputFile
    abstract val drawableXmlFile: RegularFileProperty

    @get:OutputFile
    abstract val assetsAppfilterFile: RegularFileProperty

    @TaskAction
    fun sync() {
        val iconNames = drawableDir.get().asFile.listFiles()
            ?.asSequence()
            ?.filter { it.isFile && it.name.startsWith("ic_s60_") }
            ?.map { it.nameWithoutExtension }
            ?.filter { it != "ic_s60_logo" }
            ?.distinct()
            ?.sorted()
            ?.toList()
            ?: emptyList()

        val drawableXml = buildString {
            appendLine("<?xml version=\"1.0\" encoding=\"utf-8\"?>")
            appendLine("<resources>")
            appendLine("    <category title=\"S60 Icons\" />")
            for (resName in iconNames) {
                appendLine("    <item drawable=\"$resName\" />")
            }
            appendLine("</resources>")
        }
        val dXml = drawableXmlFile.get().asFile
        dXml.parentFile?.mkdirs()
        if (!dXml.exists() || dXml.readText(Charsets.UTF_8) != drawableXml) {
            dXml.writeText(drawableXml, Charsets.UTF_8)
        }

        val srcAppfilter = appfilterFile.get().asFile
        val dstAppfilter = assetsAppfilterFile.get().asFile
        dstAppfilter.parentFile?.mkdirs()
        val appfilterText = srcAppfilter.readText(Charsets.UTF_8)
        if (!dstAppfilter.exists() || dstAppfilter.readText(Charsets.UTF_8) != appfilterText) {
            dstAppfilter.writeText(appfilterText, Charsets.UTF_8)
        }
    }
}

abstract class GenerateS60IconsTask : DefaultTask() {
    @get:InputDirectory
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val drawableDir: DirectoryProperty

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val displayOverrides = mapOf(
            "aamar_kolkata_metro" to "Aamar Kolkata Metro",
            "adobe_acrobat" to "Adobe Acrobat",
            "amazon_shopping" to "Amazon Shopping",
            "androidauto" to "Android Auto",
            "applemusic" to "Apple Music",
            "axismobile" to "Axis Mobile",
            "calender" to "Calendar",
            "canarabank" to "Canara Bank",
            "cheq" to "CheQ",
            "classroom" to "Google Classroom",
            "cred" to "CRED",
            "duckduckgo" to "DuckDuckGo",
            "duomobile" to "Duo Mobile",
            "fdroid" to "F-Droid",
            "fmradio" to "FM Radio",
            "folder_secure" to "Secure Folder",
            "gdoc" to "Google Docs",
            "gdrive" to "Google Drive",
            "github" to "GitHub",
            "google_newsstand" to "Google News",
            "google_find_device" to "Find My Device",
            "google_tv" to "Google TV",
            "hdfc_bank" to "HDFC Bank",
            "icici_bank" to "ICICI Bank",
            "idfc_first_bank" to "IDFC FIRST Bank",
            "internet" to "Browser / Chrome",
            "maps" to "Google Maps",
            "mediaplayer" to "Media Player",
            "musicplayer" to "Music Player",
            "mx" to "MX Player",
            "notes_alt" to "Notes (Alt)",
            "notes_multimedia" to "Google Keep",
            "okta" to "Okta Verify",
            "onenote" to "OneNote",
            "phonepe" to "PhonePe",
            "playstore" to "Google Play Store",
            "pnb_one" to "PNB ONE",
            "railone" to "RailOne",
            "shein" to "SHEIN",
            "siminfo" to "SIM Info",
            "translate" to "Google Translate",
            "unionbank" to "Union Bank",
            "vlc" to "VLC",
            "whatsapp" to "WhatsApp",
            "where_is_my_train" to "Where is My Train",
            "yono_sbi" to "YONO SBI",
            "youtube" to "YouTube",
            "youtube_music" to "YouTube Music",
        )

        val iconNames = drawableDir.get().asFile.listFiles()
            ?.asSequence()
            ?.filter { it.isFile && it.name.startsWith("ic_s60_") }
            ?.map { it.nameWithoutExtension }
            ?.filter { it != "ic_s60_logo" && it != "ic_s60_app" }
            ?.distinct()
            ?.sorted()
            ?.toList()
            ?: emptyList()

        val ktOutDir = File(outputDir.get().asFile, "com/epicX67/s60v5ip/ui/screens")
        ktOutDir.mkdirs()

        val entries = iconNames.map { resName ->
            val slug = resName.removePrefix("ic_s60_")
            val label = displayOverrides[slug] ?: slug.split("_")
                .filter { it.isNotEmpty() }
                .joinToString(" ") { part ->
                    part.replaceFirstChar { c -> c.uppercaseChar() }
                }
            label to resName
        }.sortedBy { it.first.lowercase() }

        val ktSource = buildString {
            appendLine("package com.epicX67.s60v5ip.ui.screens")
            appendLine()
            appendLine("import com.epicX67.s60v5ip.R")
            appendLine()
            appendLine("object GeneratedIcons {")
            appendLine("    val available: List<IconEntry> = listOf(")
            for ((label, resName) in entries) {
                val escapedLabel = label.replace("\"", "\\\"")
                appendLine("        IconEntry(\"$escapedLabel\", R.drawable.$resName),")
            }
            appendLine("    )")
            appendLine("}")
        }
        File(ktOutDir, "GeneratedIcons.kt").writeText(ktSource, Charsets.UTF_8)
    }
}

val syncS60IconPackXml = tasks.register<SyncS60IconPackXmlTask>("syncS60IconPackXml") {
    drawableDir.set(layout.projectDirectory.dir("src/main/res/drawable"))
    appfilterFile.set(layout.projectDirectory.file("src/main/res/xml/appfilter.xml"))
    drawableXmlFile.set(layout.projectDirectory.file("src/main/res/xml/drawable.xml"))
    assetsAppfilterFile.set(layout.projectDirectory.file("src/main/assets/appfilter.xml"))
}

tasks.named("preBuild").configure {
    dependsOn(syncS60IconPackXml)
}

androidComponents {
    onVariants { variant ->
        val taskName = "generate${variant.name.replaceFirstChar { it.uppercaseChar() }}S60Icons"
        val taskProvider = tasks.register<GenerateS60IconsTask>(taskName) {
            drawableDir.set(layout.projectDirectory.dir("src/main/res/drawable"))
            outputDir.set(layout.buildDirectory.dir("generated/source/s60Icons/${variant.name}"))
        }
        variant.sources.java?.addGeneratedSourceDirectory(taskProvider, GenerateS60IconsTask::outputDir)
    }
}

