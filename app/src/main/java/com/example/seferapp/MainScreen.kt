package com.example.seferapp

import android.app.Activity
import android.content.pm.ActivityInfo
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

enum class AppModule {
    Names72,
    Gates231
}

@Composable
fun MainScreen() {
    // State
    var currentModule by remember { mutableStateOf(AppModule.Names72) }
    var currentFont by remember { mutableStateOf(EsotericFont.Hebrew) }
    var isLooping by remember { mutableStateOf(false) }
    var isVRMode by remember { mutableStateOf(false) }
    var useMirror by remember { mutableStateOf(false) }
    
    // Data indices
    var currentIndex by remember { mutableStateOf(0) }
    
    // Data Source
    val dataList = remember(currentModule, useMirror) {
        when (currentModule) {
            AppModule.Names72 -> PermutationLogic.names72
            AppModule.Gates231 -> PermutationLogic.generate231Gates(useMirror)
        }
    }
    
    // Reset index when module changes
    LaunchedEffect(currentModule, useMirror) {
        currentIndex = 0
        isLooping = false
    }

    // Loop Logic (Auto-Play)
    LaunchedEffect(isLooping, currentIndex) {
        if (isLooping) {
            delay(2000L) // 2 seconds per item
            currentIndex = (currentIndex + 1) % dataList.size
        }
    }

    // VR Orientation Handling
    val context = LocalContext.current
    SideEffect {
        val activity = context as? Activity
        if (isVRMode) {
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        } else {
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }
    }

    // Main Layout
    if (isVRMode) {
        // VR Split Screen
        Row(modifier = Modifier.fillMaxSize().background(Color.Black)) {
            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                SeferContent(
                    text = dataList.getOrElse(currentIndex) { "" },
                    font = FontProvider.getFontFamily(currentFont),
                    isVR = true
                )
                // Minimal controls for VR (Optional floating)
            }
            // Divider
            Spacer(modifier = Modifier.width(2.dp).fillMaxHeight().background(Color.DarkGray))
            
            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                SeferContent(
                    text = dataList.getOrElse(currentIndex) { "" },
                    font = FontProvider.getFontFamily(currentFont),
                    isVR = true
                )
            }
            
            // Floating Exit VR Button
            FloatingActionButton(
                onClick = { isVRMode = false },
                modifier = Modifier.align(Alignment.CenterVertically).offset(x = (-32).dp) // Centered overlap
            ) {
                Text("X")
            }
        }
    } else {
        // Standard UI
        Scaffold(
            topBar = {
                SeferTopBar(
                    currentModule = currentModule,
                    onModuleChange = { currentModule = it },
                    isVRMode = isVRMode,
                    onToggleVR = { isVRMode = !isVRMode }
                )
            },
            bottomBar = {
                ControlPanel(
                    currentFont = currentFont,
                    onFontChange = { currentFont = it },
                    isLooping = isLooping,
                    onToggleLoop = { isLooping = !isLooping },
                    useMirror = useMirror,
                    onToggleMirror = { useMirror = !useMirror },
                    showMirrorOption = currentModule == AppModule.Gates231
                )
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {
                SeferContent(
                    text = dataList.getOrElse(currentIndex) { "" },
                    font = FontProvider.getFontFamily(currentFont),
                    isVR = false,
                    modifier = Modifier.align(Alignment.Center)
                )
                
                // Navigation arrows
                Row(
                    modifier = Modifier.fillMaxWidth().align(Alignment.Center),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(onClick = { if (currentIndex > 0) currentIndex-- }) { Text("<") }
                    Button(onClick = { if (currentIndex < dataList.size - 1) currentIndex++ }) { Text(">") }
                }
                
                Text(
                    text = "${currentIndex + 1} / ${dataList.size}",
                    modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun SeferContent(
    text: String,
    font: FontFamily,
    isVR: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize().background(Color(0xFF121212)) // Dark BG
    ) {
        Text(
            text = text,
            fontFamily = font,
            fontSize = if (isVR) 60.sp else 100.sp,
            color = Color(0xFFE0E0E0), // Gold/White
            textAlign = TextAlign.Center
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeferTopBar(
    currentModule: AppModule,
    onModuleChange: (AppModule) -> Unit,
    isVRMode: Boolean,
    onToggleVR: () -> Unit
) {
    TopAppBar(
        title = { Text("Sefer App") },
        actions = {
            TextButton(onClick = { onModuleChange(AppModule.Names72) }) {
                Text("72 Names", color = if (currentModule == AppModule.Names72) MaterialTheme.colorScheme.primary else Color.Gray)
            }
            TextButton(onClick = { onModuleChange(AppModule.Gates231) }) {
                Text("231 Gates", color = if (currentModule == AppModule.Gates231) MaterialTheme.colorScheme.primary else Color.Gray)
            }
            IconButton(onClick = onToggleVR) {
                Text("VR") 
            }
        }
    )
}

@Composable
fun ControlPanel(
    currentFont: EsotericFont,
    onFontChange: (EsotericFont) -> Unit,
    isLooping: Boolean,
    onToggleLoop: () -> Unit,
    useMirror: Boolean,
    onToggleMirror: () -> Unit,
    showMirrorOption: Boolean
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        // Font Selector
        var expanded by remember { mutableStateOf(false) }
        Box {
            Button(onClick = { expanded = true }) {
                Text("Font: ${currentFont.label}")
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                EsotericFont.values().forEach { font ->
                    DropdownMenuItem(
                        text = { Text(font.label) },
                        onClick = { 
                            onFontChange(font)
                            expanded = false
                        }
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = onToggleLoop,
                colors = ButtonDefaults.buttonColors(containerColor = if (isLooping) Color.Red else MaterialTheme.colorScheme.primary)
            ) {
                Text(if (isLooping) "Stop Loop" else "Auto-Play")
            }
            
            if (showMirrorOption) {
                Spacer(modifier = Modifier.width(16.dp))
                Text("Mirror")
                Switch(checked = useMirror, onCheckedChange = { onToggleMirror() })
            }
        }
    }
}
