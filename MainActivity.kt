package com.glassui.s24ultra

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassui.s24ultra.widgets.GlassBatteryWidgetProvider
import com.glassui.s24ultra.widgets.GlassCalendarWidgetProvider
import com.glassui.s24ultra.widgets.GlassClockWidgetProvider
import com.glassui.s24ultra.widgets.GlassNoteWidgetProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                GlassUiHomeScreen()
            }
        }
    }
}

@Composable
fun GlassUiHomeScreen() {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var currentStyle by remember { mutableStateOf(GlassPrefs.getStyle(context)) }
    var noteText by remember { mutableStateOf(GlassPrefs.getNoteText(context)) }

    val backdrop = Brush.linearGradient(
        colors = listOf(Color(0xFF0E172A), Color(0xFF1D3557), Color(0xFF3A2D6B))
    )

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xCC0F172A),
                contentColor = Color.White
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Rounded.Widgets, contentDescription = "Widgets") },
                    label = { Text("Glass Widgets") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Rounded.Apps, contentDescription = "Icon Pack") },
                    label = { Text("Glass Icons") }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backdrop)
                .padding(innerPadding)
        ) {
            if (selectedTab == 0) {
                WidgetsTab(
                    context = context,
                    currentStyle = currentStyle,
                    onStyleChange = {
                        currentStyle = it
                        GlassPrefs.setStyle(context, it)
                        Toast.makeText(context, "Updated all widgets to ${it.label}", Toast.LENGTH_SHORT).show()
                    },
                    noteText = noteText,
                    onNoteSave = {
                        noteText = it
                        GlassPrefs.setNoteText(context, it)
                        Toast.makeText(context, "Focus Note widget updated", Toast.LENGTH_SHORT).show()
                    }
                )
            } else {
                IconPackTab(context = context)
            }
        }
    }
}

@Composable
fun WidgetsTab(
    context: Context,
    currentStyle: GlassStyle,
    onStyleChange: (GlassStyle) -> Unit,
    noteText: String,
    onNoteSave: (String) -> Unit
) {
    var draftNote by remember(noteText) { mutableStateOf(noteText) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 20.dp, bottom = 28.dp)
    ) {
        item {
            Text(
                text = "GlassUI for S24 Ultra",
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
            Text(
                text = "Smooth iPhone-style transparent widgets. Zero ads, zero permissions.",
                fontSize = 14.sp,
                color = Color(0xCCFFFFFF)
            )
        }

        item {
            GlassCard {
                Text("Glass Transparency Style", fontWeight = FontWeight.SemiBold, color = Color.White)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    GlassStyle.entries.forEach { style ->
                        val active = style == currentStyle
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (active) Color(0x4DFFFFFF) else Color(0x1AFFFFFF))
                                .border(
                                    1.dp,
                                    if (active) Color.White else Color(0x40FFFFFF),
                                    RoundedCornerShape(16.dp)
                                )
                                .clickable { onStyleChange(style) }
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = style.label.replace(" Glass", ""),
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }

        item {
            GlassCard {
                Text("One-Tap Add to Home Screen", fontWeight = FontWeight.SemiBold, color = Color.White)
                Spacer(Modifier.height(10.dp))
                val widgets = listOf(
                    "Glass Clock & Date" to GlassClockWidgetProvider::class.java,
                    "Glass Battery Meter" to GlassBatteryWidgetProvider::class.java,
                    "Glass Focus Note" to GlassNoteWidgetProvider::class.java,
                    "Glass Calendar Strip" to GlassCalendarWidgetProvider::class.java
                )
                widgets.forEach { (title, clazz) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(title, color = Color.White, fontSize = 15.sp)
                        FilledTonalButton(
                            onClick = { pinWidgetToHome(context, clazz) },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color(0x40FFFFFF),
                                contentColor = Color.White
                            )
                        ) {
                            Text("Add")
                        }
                    }
                }
            }
        }

        item {
            GlassCard {
                Text("Edit Focus Note Widget", fontWeight = FontWeight.SemiBold, color = Color.White)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = draftNote,
                    onValueChange = { draftNote = it },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color(0x66FFFFFF)
                    )
                )
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = { onNoteSave(draftNote) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0x55FFFFFF), contentColor = Color.White)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Save to Widget")
                }
            }
        }
    }
}

@Composable
fun IconPackTab(context: Context) {
    val iconDrawables = remember {
        listOf(
            R.drawable.ic_glass_phone, R.drawable.ic_glass_messages, R.drawable.ic_glass_camera,
            R.drawable.ic_glass_gallery, R.drawable.ic_glass_settings, R.drawable.ic_glass_clock,
            R.drawable.ic_glass_calendar, R.drawable.ic_glass_calculator, R.drawable.ic_glass_browser,
            R.drawable.ic_glass_mail, R.drawable.ic_glass_music, R.drawable.ic_glass_video,
            R.drawable.ic_glass_maps, R.drawable.ic_glass_notes, R.drawable.ic_glass_files,
            R.drawable.ic_glass_store, R.drawable.ic_glass_weather, R.drawable.ic_glass_contacts,
            R.drawable.ic_glass_social, R.drawable.ic_glass_chat
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Transparent Glass Icon Pack",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
        GlassCard {
            Text("Apply in Samsung Good Lock (Theme Park)", fontWeight = FontWeight.SemiBold, color = Color.White)
            Spacer(Modifier.height(6.dp))
            Text(
                text = "1. Open Good Lock → Theme Park → Icon → Create New
" +
                    "2. Tap 'Iconpack' at the top and choose 'GlassUI'
" +
                    "3. Tap Save (top right) and Apply to your S24 Ultra home screen.
" +
                    "All other apps automatically get the transparent glass mask!",
                color = Color(0xDDFFFFFF),
                fontSize = 13.sp,
                lineHeight = 19.sp
            )
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { launchGoodLockThemePark(context) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0x55FFFFFF), contentColor = Color.White)
            ) {
                Text("Open Good Lock Theme Park")
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(iconDrawables) { resId ->
                Image(
                    painter = painterResource(id = resId),
                    contentDescription = null,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }
        }
    }
}

@Composable
fun GlassCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0x24FFFFFF))
            .border(1.dp, Color(0x55FFFFFF), RoundedCornerShape(24.dp))
            .padding(16.dp),
        content = content
    )
}

private fun pinWidgetToHome(context: Context, providerClass: Class<*>) {
    val manager = AppWidgetManager.getInstance(context)
    val provider = ComponentName(context, providerClass)
    if (manager.isRequestPinAppWidgetSupported) {
        manager.requestPinAppWidget(provider, null, null)
    } else {
        Toast.makeText(context, "Long-press your Home Screen → Widgets → GlassUI", Toast.LENGTH_LONG).show()
    }
}

private fun launchGoodLockThemePark(context: Context) {
    val pm = context.packageManager
    val themeParkIntent = pm.getLaunchIntentForPackage("com.samsung.android.themedesigner")
        ?: pm.getLaunchIntentForPackage("com.samsung.android.goodlock")
    if (themeParkIntent != null) {
        themeParkIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(themeParkIntent)
    } else {
        Toast.makeText(
            context,
            "Install Good Lock & Theme Park from Samsung Galaxy Store, or select GlassUI in any launcher's Icon Pack settings.",
            Toast.LENGTH_LONG
        ).show()
    }
}
