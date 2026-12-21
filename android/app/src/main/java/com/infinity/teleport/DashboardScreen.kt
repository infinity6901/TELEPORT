package com.infinity.teleport

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private val Accent = Color(0xFFB8A0FF)
private val Mint = Color(0xFF8EDCC1)
private val Amber = Color(0xFFFFC980)

private data class Destination(val label: String, val glyph: String)

@Composable
fun TeleportApp() {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showPairingInfo by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            TeleportNavigationBar(selectedTab = selectedTab, onSelect = { selectedTab = it })
        }
    ) { innerPadding ->
        when (selectedTab) {
            0 -> HomeDashboard(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = innerPadding.calculateBottomPadding()),
                onPairClick = { showPairingInfo = true }
            )
            else -> PlaceholderDestination(
                index = selectedTab,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = innerPadding.calculateBottomPadding())
            )
        }
    }

    if (showPairingInfo) {
        AlertDialog(
            onDismissRequest = { showPairingInfo = false },
            title = { Text("PC pairing is coming next") },
            text = {
                Text("This build is the visual foundation. Secure discovery and pairing will be connected in a later phase. No connection has been started.")
            },
            confirmButton = {
                TextButton(onClick = { showPairingInfo = false }) { Text("Got it") }
            },
            containerColor = MaterialTheme.colorScheme.surface
        )
    }
}

@Composable
private fun TeleportNavigationBar(selectedTab: Int, onSelect: (Int) -> Unit) {
    val items = listOf(
        Destination("Home", "⌂"),
        Destination("Controls", "⌁"),
        Destination("Files", "▤"),
        Destination("Settings", "⚙")
    )
    NavigationBar(
        containerColor = Color(0xFF17151A),
        contentColor = MaterialTheme.colorScheme.onSurface,
        windowInsets = WindowInsets.navigationBars
    ) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onSelect(index) },
                icon = {
                    Text(
                        item.glyph,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Normal
                    )
                },
                label = { Text(item.label, maxLines = 1, overflow = TextOverflow.Clip) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Accent,
                    selectedTextColor = Accent,
                    indicatorColor = Color(0xFF30283F),
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun HomeDashboard(modifier: Modifier = Modifier, onPairClick: () -> Unit) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 14.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        Header()
        ConnectionCard(onPairClick = onPairClick)
        SectionHeading(title = "SYSTEM OVERVIEW", trailing = "DEMO DATA")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(
                modifier = Modifier.weight(1f),
                glyph = "◉",
                label = "CPU",
                value = "24%",
                detail = "8-core processor",
                progress = 0.24f,
                tint = Accent
            )
            MetricCard(
                modifier = Modifier.weight(1f),
                glyph = "▥",
                label = "MEMORY",
                value = "6.2 GB",
                detail = "of 16 GB",
                progress = 0.39f,
                tint = Mint
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(
                modifier = Modifier.weight(1f),
                glyph = "▧",
                label = "GPU",
                value = "12%",
                detail = "Dedicated graphics",
                progress = 0.12f,
                tint = Color(0xFF91C8FF)
            )
            MetricCard(
                modifier = Modifier.weight(1f),
                glyph = "◷",
                label = "THERMAL",
                value = "42°",
                detail = "System temperature",
                progress = 0.42f,
                tint = Amber
            )
        }
        SectionHeading(title = "QUICK ACCESS", trailing = "4 SHORTCUTS")
        QuickAccessGrid()
        FooterNote()
    }
}

@Composable
private fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                "TELEPORT",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                "YOUR PC, WITH YOU.",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Surface(
            shape = CircleShape,
            color = Color(0xFF24212A),
            modifier = Modifier.size(44.dp).border(1.dp, Color(0xFF39343F), CircleShape)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("S", color = Accent, style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}

@Composable
private fun ConnectionCard(onPairClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF211D29)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF393044))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    Box(
                        modifier = Modifier.size(9.dp).clip(CircleShape).background(Amber)
                    )
                    Text(
                        "NOT CONNECTED",
                        style = MaterialTheme.typography.labelLarge,
                        color = Amber
                    )
                }
                Text("01 / 01", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Surface(
                    modifier = Modifier.size(54.dp),
                    shape = RoundedCornerShape(17.dp),
                    color = Color(0xFF332B42)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("▣", color = Accent, style = MaterialTheme.typography.headlineMedium)
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text("Your Windows PC", style = MaterialTheme.typography.titleLarge)
                    Text("No computer paired yet", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Button(
                onClick = onPairClick,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent,
                    contentColor = Color(0xFF21163D)
                )
            ) {
                Text("＋   Pair a computer", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SectionHeading(title: String, trailing: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(trailing, style = MaterialTheme.typography.labelLarge, color = Accent)
    }
}

@Composable
private fun MetricCard(
    modifier: Modifier = Modifier,
    glyph: String,
    label: String,
    value: String,
    detail: String,
    progress: Float,
    tint: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF302C35))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                Text(glyph, color = tint, style = MaterialTheme.typography.titleMedium)
                Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(value, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(detail, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Box(
                modifier = Modifier.fillMaxWidth().height(5.dp).clip(CircleShape).background(Color(0xFF35313A))
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(progress.coerceIn(0f, 1f)).height(5.dp).clip(CircleShape).background(tint)
                )
            }
        }
    }
}

@Composable
private fun QuickAccessGrid() {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickAction(Modifier.weight(1f), "⌗", "Touchpad", "Control your cursor")
            QuickAction(Modifier.weight(1f), "♫", "Media", "Playback & volume")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickAction(Modifier.weight(1f), "▤", "File transfer", "Move files securely")
            QuickAction(Modifier.weight(1f), "⌘", "Power", "Sleep & shutdown")
        }
    }
}

@Composable
private fun QuickAction(modifier: Modifier, glyph: String, title: String, subtitle: String) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF302C35))
    ) {
        Row(
            modifier = Modifier.padding(13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = Color(0xFF30283F), modifier = Modifier.size(38.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Text(glyph, color = Accent, style = MaterialTheme.typography.titleLarge)
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun FooterNote() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("BUILT FOR YOUR DESK. READY FOR EVERYWHERE.", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun PlaceholderDestination(index: Int, modifier: Modifier = Modifier) {
    val destination = listOf("Home", "Controls", "Files", "Settings")[index]
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("TELEPORT", style = MaterialTheme.typography.displaySmall)
        Spacer(Modifier.height(8.dp))
        Text(destination, style = MaterialTheme.typography.headlineMedium, color = Accent)
        Spacer(Modifier.height(10.dp))
        Text(
            "This space is reserved for the $destination experience. The visual foundation is being built before PC connectivity is enabled.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
