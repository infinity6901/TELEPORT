package com.infinity.teleport

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Canvas = Color(0xFF101211)
private val Panel = Color(0xFF191D1B)
private val PanelLine = Color(0xFF303632)
private val Bone = Color(0xFFF1F0E9)
private val Quiet = Color(0xFF9A9F99)
private val Signal = Color(0xFFD7F36A)
private val Warning = Color(0xFFE2B878)

private enum class Destination(val label: String, val index: String) {
    HOME("Overview", "01"),
    DEVICES("Devices", "02"),
    SETTINGS("Settings", "03")
}

@Composable
fun TeleportApp() {
    var destination by rememberSaveable { mutableIntStateOf(0) }
    var showPairingInfo by remember { mutableStateOf(false) }

    androidx.compose.material3.Scaffold(
        containerColor = Canvas,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            BottomNavigation(
                selected = destination,
                onSelect = { destination = it }
            )
        }
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding())
        ) {
            when (destination) {
                0 -> OverviewScreen(onPair = { showPairingInfo = true })
                1 -> DevicesScreen(onPair = { showPairingInfo = true })
                else -> SettingsScreen()
            }
        }
    }

    if (showPairingInfo) {
        AlertDialog(
            onDismissRequest = { showPairingInfo = false },
            containerColor = Panel,
            titleContentColor = Bone,
            textContentColor = Quiet,
            title = { Text("Pairing is not available yet") },
            text = {
                Text("The Windows host and secure pairing flow are still being built. This screen will not pretend a computer has been connected.")
            },
            confirmButton = {
                TextButton(onClick = { showPairingInfo = false }) {
                    Text("Understood", color = Signal)
                }
            }
        )
    }
}

@Composable
private fun ScreenFrame(content: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 18.dp,
                bottom = 28.dp
            ),
        verticalArrangement = Arrangement.spacedBy(30.dp)
    ) { content() }
}

@Composable
private fun BrandHeader(eyebrow: String = "PERSONAL COMPUTER, REMOTE") {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(
                "T E L E P O R T",
                color = Bone,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.1.sp
            )
            Text(eyebrow, color = Quiet, fontSize = 9.sp, letterSpacing = 1.45.sp)
        }
        Surface(
            shape = CircleShape,
            color = Panel,
            border = BorderStroke(1.dp, PanelLine),
            modifier = Modifier.size(38.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("T", color = Signal, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
private fun OverviewScreen(onPair: () -> Unit) {
    ScreenFrame {
        BrandHeader()
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                "Your computer.\nWithin reach.",
                color = Bone,
                fontSize = 37.sp,
                lineHeight = 43.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = (-1.4).sp
            )
            Text(
                "A considered command centre for the machine on your desk.",
                color = Quiet,
                fontSize = 14.sp,
                lineHeight = 21.sp
            )
        }
        ConnectionPanel(onPair = onPair)
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionLabel("THE CONNECTION")
            InfoRow("01", "Private by design", "Your devices connect through an authenticated pairing flow.")
            Hairline()
            InfoRow("02", "Local-first", "Designed for your network, with remote access through your own trusted route.")
            Hairline()
            InfoRow("03", "One clear status", "No simulated telemetry. Live system details appear only when a host is connected.")
        }
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("FOUNDATION BUILD", color = Quiet, fontSize = 9.sp, letterSpacing = 1.5.sp)
            Text("VERSION 0.1.0", color = Quiet, fontSize = 9.sp, letterSpacing = 1.5.sp)
        }
    }
}

@Composable
private fun ConnectionPanel(onPair: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = Panel,
        border = BorderStroke(1.dp, PanelLine)
    ) {
        Column(
            Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(Modifier.size(7.dp).clip(CircleShape).background(Warning))
                    Text("OFFLINE", color = Warning, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.5.sp)
                }
                Text("NO HOST ADDED", color = Quiet, fontSize = 9.sp, letterSpacing = 1.2.sp)
            }
            Column(
                Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MonitorMark()
                Text("Nothing connected.", color = Bone, fontSize = 19.sp, fontWeight = FontWeight.Medium)
                Text(
                    "Add your Windows computer to see its status and access its tools here.",
                    color = Quiet,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick = onPair,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(5.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Signal, contentColor = Canvas)
            ) {
                Text("Add a computer", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Text("+", fontSize = 18.sp, fontWeight = FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun MonitorMark() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier
                .size(width = 94.dp, height = 59.dp)
                .clip(RoundedCornerShape(5.dp))
                .background(Color(0xFF252C27)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                Modifier
                    .padding(7.dp)
                    .fillMaxSize()
                    .clip(RoundedCornerShape(2.dp))
                    .background(Canvas),
                contentAlignment = Alignment.Center
            ) {
                Text("T", color = Signal, fontSize = 22.sp, fontWeight = FontWeight.Light)
            }
        }
        Box(Modifier.padding(top = 2.dp).size(width = 26.dp, height = 4.dp).background(PanelLine))
        Box(Modifier.size(width = 44.dp, height = 3.dp).clip(RoundedCornerShape(2.dp)).background(PanelLine))
    }
}

@Composable
private fun SectionLabel(label: String) {
    Text(label, color = Quiet, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.7.sp)
}

@Composable
private fun InfoRow(number: String, title: String, detail: String) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(number, color = Signal, fontSize = 10.sp, letterSpacing = 1.sp)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = Bone, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(detail, color = Quiet, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun Hairline() {
    Box(Modifier.fillMaxWidth().height(1.dp).background(PanelLine))
}

@Composable
private fun DevicesScreen(onPair: () -> Unit) {
    ScreenFrame {
        BrandHeader("YOUR MACHINES")
        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Devices", color = Bone, fontSize = 34.sp, fontWeight = FontWeight.Light, letterSpacing = (-1).sp)
            Text("Computers you trust will live here.", color = Quiet, fontSize = 14.sp)
        }
        Surface(
            Modifier.fillMaxWidth(),
            color = Panel,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, PanelLine)
        ) {
            Column(
                Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("—", color = Signal, fontSize = 28.sp, fontWeight = FontWeight.Light)
                Text("Your device list is empty", color = Bone, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                Text(
                    "When pairing is available, each computer will have a clear identity, connection state and access details.",
                    color = Quiet,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
                TextButton(onClick = onPair, contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)) {
                    Text("Add a computer  +", color = Signal, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionLabel("DEVICE MANAGEMENT")
            InfoRow("01", "Recognisable devices", "Name each host and know exactly which machine you are reaching.")
            Hairline()
            InfoRow("02", "Explicit trust", "Pairing and revocation will be deliberate actions, not silent background access.")
        }
    }
}

@Composable
private fun SettingsScreen() {
    ScreenFrame {
        BrandHeader("PREFERENCES & INFORMATION")
        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Settings", color = Bone, fontSize = 34.sp, fontWeight = FontWeight.Light, letterSpacing = (-1).sp)
            Text("The details behind your connection.", color = Quiet, fontSize = 14.sp)
        }
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            SectionLabel("APPLICATION")
            SettingsRow("Version", "0.1.0")
            Hairline()
            SettingsRow("Build", "Foundation")
            Hairline()
            SettingsRow("Platform", "Android")
        }
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            SectionLabel("SECURITY")
            SettingsRow("Pairing", "Not available yet")
            Hairline()
            SettingsRow("Transport", "Not configured")
            Hairline()
            SettingsRow("Permissions", "No host access granted")
        }
        Surface(
            Modifier.fillMaxWidth(),
            color = Panel,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, PanelLine)
        ) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("Built to stay out of your way.", color = Bone, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                Text(
                    "TELEPORT is being developed in layers. Connection, security and control features will appear when they are implemented and tested.",
                    color = Quiet,
                    fontSize = 12.sp,
                    lineHeight = 19.sp
                )
            }
        }
    }
}

@Composable
private fun SettingsRow(label: String, value: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Bone, fontSize = 13.sp)
        Text(value, color = Quiet, fontSize = 12.sp)
    }
}

@Composable
private fun BottomNavigation(selected: Int, onSelect: (Int) -> Unit) {
    Surface(color = Canvas, tonalElevation = 0.dp) {
        Column {
            Hairline()
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 13.dp)
                    .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Destination.entries.forEachIndexed { index, item ->
                    val active = selected == index

                    Column(
                        Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(5.dp))
                            .clickable { onSelect(index) }
                            .padding(vertical = 9.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        NavigationGlyph(
                            destination = item,
                            tint = if (active) Signal else Quiet
                        )
                        Text(
                            item.label,
                            color = if (active) Bone else Quiet,
                            fontSize = 12.sp,
                            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                            letterSpacing = (-0.15).sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NavigationGlyph(destination: Destination, tint: Color) {
    androidx.compose.foundation.Canvas(Modifier.size(24.dp)) {
        val stroke = androidx.compose.ui.graphics.drawscope.Stroke(
            width = 1.7.dp.toPx(),
            cap = androidx.compose.ui.graphics.StrokeCap.Round,
            join = androidx.compose.ui.graphics.StrokeJoin.Round
        )
        val w = size.width
        val h = size.height
        when (destination) {
            Destination.HOME -> {
                val roof = androidx.compose.ui.graphics.Path().apply {
                    moveTo(w * 0.13f, h * 0.46f)
                    lineTo(w * 0.5f, h * 0.15f)
                    lineTo(w * 0.87f, h * 0.46f)
                }
                drawPath(roof, tint, style = stroke)
                drawRoundRect(
                    tint,
                    topLeft = androidx.compose.ui.geometry.Offset(w * 0.24f, h * 0.43f),
                    size = androidx.compose.ui.geometry.Size(w * 0.52f, h * 0.43f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx()),
                    style = stroke
                )
                drawLine(tint, androidx.compose.ui.geometry.Offset(w * 0.46f, h * 0.86f), androidx.compose.ui.geometry.Offset(w * 0.46f, h * 0.62f), strokeWidth = stroke.width)
                drawLine(tint, androidx.compose.ui.geometry.Offset(w * 0.46f, h * 0.62f), androidx.compose.ui.geometry.Offset(w * 0.60f, h * 0.62f), strokeWidth = stroke.width)
            }
            Destination.DEVICES -> {
                drawRoundRect(
                    tint,
                    topLeft = androidx.compose.ui.geometry.Offset(w * 0.10f, h * 0.16f),
                    size = androidx.compose.ui.geometry.Size(w * 0.80f, h * 0.57f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx()),
                    style = stroke
                )
                drawLine(tint, androidx.compose.ui.geometry.Offset(w * 0.50f, h * 0.73f), androidx.compose.ui.geometry.Offset(w * 0.50f, h * 0.88f), strokeWidth = stroke.width)
                drawLine(tint, androidx.compose.ui.geometry.Offset(w * 0.32f, h * 0.88f), androidx.compose.ui.geometry.Offset(w * 0.68f, h * 0.88f), strokeWidth = stroke.width)
            }
            Destination.SETTINGS -> {
                val center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f)
                for (i in 0 until 8) {
                    val angle = Math.PI * i / 4.0
                    val inner = 0.31f
                    val outer = 0.43f
                    drawLine(
                        tint,
                        androidx.compose.ui.geometry.Offset(
                            center.x + (kotlin.math.cos(angle) * w * inner).toFloat(),
                            center.y + (kotlin.math.sin(angle) * h * inner).toFloat()
                        ),
                        androidx.compose.ui.geometry.Offset(
                            center.x + (kotlin.math.cos(angle) * w * outer).toFloat(),
                            center.y + (kotlin.math.sin(angle) * h * outer).toFloat()
                        ),
                        strokeWidth = stroke.width
                    )
                }
                drawCircle(tint, radius = w * 0.29f, center = center, style = stroke)
                drawCircle(tint, radius = w * 0.09f, center = center, style = stroke)
            }
        }
    }
}
