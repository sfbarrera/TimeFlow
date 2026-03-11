package com.timeflow.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.timeflow.app.data.*
import com.timeflow.app.ui.components.*
import com.timeflow.app.ui.theme.TimeFlowColors
import kotlinx.coroutines.delay

// ════════════════════════════════════════════════════════════════════
// COUNTDOWN SCREEN (Page 9) — 3, 2, 1 before starting
// ════════════════════════════════════════════════════════════════════
@Composable
fun CountdownScreen(
    presentationName: String,
    totalTime: String,
    sectionCount: Int,
    onFinished: () -> Unit,
    onCancel: () -> Unit,
) {
    var count by remember { mutableIntStateOf(3) }

    LaunchedEffect(Unit) {
        while (count > 0) {
            delay(1000)
            count--
        }
        delay(300)
        onFinished()
    }

    Scaffold(
        bottomBar = { TFBottomBar(selectedIndex = 0, onItemSelected = { }) },
        containerColor = TimeFlowColors.NavyDark,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(TimeFlowColors.NavyDark),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Preparado?",
                style = MaterialTheme.typography.titleMedium,
                color = TimeFlowColors.GrayText,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (count > 0) "$count" else "¡Ya!",
                fontSize = 120.sp,
                fontWeight = FontWeight.Black,
                color = TimeFlowColors.White,
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = presentationName,
                style = MaterialTheme.typography.headlineSmall,
                color = TimeFlowColors.White,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "$totalTime | $sectionCount secciones",
                style = MaterialTheme.typography.bodyMedium,
                color = TimeFlowColors.GrayText,
            )
            Spacer(modifier = Modifier.height(60.dp))
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = ButtonDefaults.outlinedButtonBorder.copy(
                    brush = androidx.compose.ui.graphics.SolidColor(TimeFlowColors.GrayText)
                ),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TimeFlowColors.White),
            ) {
                Text("CANCELAR", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
        }
    }
}

// ════════════════════════════════════════════════════════════════════
// TIMER SCREEN (Page 10) — Active presentation timer
// Handles section changes and vibration alerts internally
// ════════════════════════════════════════════════════════════════════

enum class TimerOverlay { NONE, SECTION_CHANGE, VIBRATION_80, VIBRATION_100 }

@Composable
fun TimerScreen(
    presentation: Presentation,
    onFinish: (List<SectionResult>) -> Unit,
) {
    val sections = remember {
        presentation.sections.ifEmpty {
            listOf(
                Section(1, "Introducción", 3),
                Section(2, "Resultados", 5),
                Section(3, "Análisis", 4),
                Section(4, "Q&A", 2),
            )
        }
    }
    val totalMinutes = presentation.totalDurationMinutes.takeIf { it > 0 } ?: 15

    var currentSectionIndex by remember { mutableIntStateOf(0) }
    var sectionElapsedSeconds by remember { mutableIntStateOf(0) }
    var totalElapsedSeconds by remember { mutableIntStateOf(0) }
    var isPaused by remember { mutableStateOf(false) }
    var overlay by remember { mutableStateOf(TimerOverlay.NONE) }

    // Track actual time spent per section
    val sectionActualTimes = remember { mutableStateListOf<Int>().apply { repeat(sections.size) { add(0) } } }

    // Vibration alert tracking
    var alert80Fired by remember { mutableStateOf(false) }
    var alert100Fired by remember { mutableStateOf(false) }

    val currentSection = sections[currentSectionIndex]
    val sectionTotalSeconds = currentSection.durationMinutes * 60
    val sectionRemaining = (sectionTotalSeconds - sectionElapsedSeconds).coerceAtLeast(0)
    val sectionProgress = if (sectionTotalSeconds > 0) {
        sectionElapsedSeconds.toFloat() / sectionTotalSeconds.toFloat()
    } else 0f

    // Timer tick
    LaunchedEffect(isPaused, overlay) {
        while (true) {
            delay(1000)
            if (!isPaused && overlay == TimerOverlay.NONE) {
                sectionElapsedSeconds++
                totalElapsedSeconds++
                sectionActualTimes[currentSectionIndex] = sectionElapsedSeconds

                // Check for vibration alerts
                val percent = (sectionElapsedSeconds.toFloat() / sectionTotalSeconds.toFloat() * 100).toInt()
                if (percent >= 80 && !alert80Fired && presentation.alertAt80) {
                    alert80Fired = true
                    overlay = TimerOverlay.VIBRATION_80
                }
                if (percent >= 100 && !alert100Fired && presentation.alertAt100) {
                    alert100Fired = true
                    overlay = TimerOverlay.VIBRATION_100
                }
            }
        }
    }

    // Function to advance to next section
    fun advanceSection() {
        if (currentSectionIndex < sections.size - 1) {
            // Show section change overlay
            overlay = TimerOverlay.SECTION_CHANGE
        } else {
            // Last section → finish and go to summary
            val results = sections.mapIndexed { index, sec ->
                val actualSec = sectionActualTimes[index]
                val plannedStr = "%02d:%02d".format(sec.durationMinutes, sec.durationSeconds)
                val actualStr = "%02d:%02d".format(actualSec / 60, actualSec % 60)
                val diffSec = actualSec - (sec.durationMinutes * 60 + sec.durationSeconds)
                val diffStr = if (diffSec >= 0) "+${diffSec}s" else "${diffSec}s"
                SectionResult(
                    name = sec.name,
                    planned = plannedStr,
                    actual = actualStr,
                    difference = diffStr,
                )
            }
            onFinish(results)
        }
    }

    // Function called when user taps CONTINUAR on section change overlay
    fun confirmSectionChange() {
        currentSectionIndex++
        sectionElapsedSeconds = 0
        alert80Fired = false
        alert100Fired = false
        overlay = TimerOverlay.NONE
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // ── Main Timer UI ────────────────────────────────────────
        Scaffold(
            bottomBar = { TFBottomBar(selectedIndex = 0, onItemSelected = { }) },
            containerColor = TimeFlowColors.NavyDark,
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(TimeFlowColors.NavyDark),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Sección ${currentSectionIndex + 1} de ${sections.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TimeFlowColors.GrayText,
                )
                Text(
                    text = currentSection.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = TimeFlowColors.White,
                    fontWeight = FontWeight.Bold,
                )

                Spacer(modifier = Modifier.weight(0.3f))

                // Circular timer
                Box(
                    modifier = Modifier.size(240.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 8.dp.toPx()
                        val radius = (size.minDimension - strokeWidth) / 2f
                        val center = Offset(size.width / 2f, size.height / 2f)

                        drawCircle(
                            color = TimeFlowColors.DarkCard,
                            radius = radius, center = center,
                            style = Stroke(width = strokeWidth),
                        )
                        drawArc(
                            color = Color.White,
                            startAngle = -90f,
                            sweepAngle = sectionProgress.coerceIn(0f, 1f) * 360f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                            topLeft = Offset(center.x - radius, center.y - radius),
                            size = Size(radius * 2, radius * 2),
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "%02d:%02d".format(sectionRemaining / 60, sectionRemaining % 60),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = TimeFlowColors.White,
                        )
                        Text(
                            text = "de %02d:00".format(currentSection.durationMinutes),
                            style = MaterialTheme.typography.bodySmall,
                            color = TimeFlowColors.GrayText,
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(0.3f))

                // Total progress bar
                LinearProgressIndicator(
                    progress = (totalElapsedSeconds.toFloat() / (totalMinutes * 60f)).coerceIn(0f, 1f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .height(4.dp),
                    color = TimeFlowColors.White,
                    trackColor = TimeFlowColors.DarkCard,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "%02d:%02d / %02d:00 total".format(
                        totalElapsedSeconds / 60, totalElapsedSeconds % 60, totalMinutes
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = TimeFlowColors.GrayText,
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Section pills
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    sections.forEachIndexed { index, sec ->
                        SectionPill(
                            text = sec.name.take(7),
                            isActive = index == currentSectionIndex,
                            isCompleted = index < currentSectionIndex,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    TFDarkButton(
                        text = if (isPaused) "REANUDAR" else "PAUSAR",
                        onClick = { isPaused = !isPaused },
                        modifier = Modifier.weight(1f),
                    )
                    TFDarkButton(
                        text = if (currentSectionIndex < sections.size - 1) "SIGUIENTE" else "FINALIZAR",
                        onClick = { advanceSection() },
                        modifier = Modifier.weight(1f),
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // ── OVERLAYS ─────────────────────────────────────────────

        // Vibration Alert Overlay
        if (overlay == TimerOverlay.VIBRATION_80 || overlay == TimerOverlay.VIBRATION_100) {
            val pct = if (overlay == TimerOverlay.VIBRATION_80) 80 else 100
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(TimeFlowColors.NavyDark.copy(alpha = 0.95f))
                    .clickable { overlay = TimerOverlay.NONE },
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "■ VIBRACIÓN ■",
                        color = TimeFlowColors.White,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 4.sp,
                        fontSize = 14.sp,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "$pct%",
                        fontSize = 96.sp,
                        fontWeight = FontWeight.Black,
                        color = TimeFlowColors.White,
                    )
                    Text(
                        text = "del tiempo de sección\nalcanzado",
                        style = MaterialTheme.typography.bodyLarge,
                        color = TimeFlowColors.GrayText,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(0.65f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = TimeFlowColors.DarkCard),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                "Sección: ${currentSection.name}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TimeFlowColors.GrayText,
                            )
                            Text(
                                "%d:%02d de %d:00".format(
                                    sectionElapsedSeconds / 60, sectionElapsedSeconds % 60,
                                    currentSection.durationMinutes
                                ),
                                style = MaterialTheme.typography.headlineSmall,
                                color = TimeFlowColors.White,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        "Toca para descartar",
                        style = MaterialTheme.typography.bodySmall,
                        color = TimeFlowColors.GrayText,
                    )
                }
            }
        }

        // Section Change Overlay
        if (overlay == TimerOverlay.SECTION_CHANGE) {
            val prevSection = sections[currentSectionIndex]
            val nextSection = sections.getOrNull(currentSectionIndex + 1) ?: prevSection
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(TimeFlowColors.NavyDark),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Spacer(modifier = Modifier.height(40.dp))
                    Text("Cambio de Sección", style = MaterialTheme.typography.titleMedium, color = TimeFlowColors.GrayText)
                    Spacer(modifier = Modifier.height(32.dp))

                    // Previous section (completed)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = TimeFlowColors.DarkCard),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "${prevSection.name} ✓",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TimeFlowColors.GrayText,
                            )
                            Text(
                                "%02d:%02d de %02d:00".format(
                                    sectionElapsedSeconds / 60, sectionElapsedSeconds % 60,
                                    prevSection.durationMinutes
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = TimeFlowColors.GrayText,
                            )
                        }
                    }

                    Text("→", color = TimeFlowColors.GrayText, fontSize = 24.sp, modifier = Modifier.padding(vertical = 12.dp))

                    // Next section
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = TimeFlowColors.DarkCard),
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = androidx.compose.ui.graphics.SolidColor(TimeFlowColors.GrayText)
                        ),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                nextSection.name,
                                style = MaterialTheme.typography.headlineSmall,
                                color = TimeFlowColors.White,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                "%d:00 min asignados".format(nextSection.durationMinutes),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TimeFlowColors.GrayText,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Section pills
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        sections.forEachIndexed { index, sec ->
                            SectionPill(
                                text = sec.name.take(6),
                                isActive = index == currentSectionIndex + 1,
                                isCompleted = index <= currentSectionIndex,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "%02d:%02d / %02d:00 total".format(
                            totalElapsedSeconds / 60, totalElapsedSeconds % 60, totalMinutes
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = TimeFlowColors.GrayText,
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    TFDarkButton(
                        text = "CONTINUAR",
                        onClick = { confirmSectionChange() },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

// ════════════════════════════════════════════════════════════════════
// SUMMARY SCREEN (Page 13)
// ════════════════════════════════════════════════════════════════════
@Composable
fun SummaryScreen(
    result: SessionResult,
    onSuggestions: () -> Unit,
    onNotes: () -> Unit,
    onShare: () -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        topBar = { TFTopBar(title = "Resumen", onBack = onBack) },
        bottomBar = { TFBottomBar(selectedIndex = 2, onItemSelected = { }) },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = result.presentationName,
                    style = MaterialTheme.typography.headlineMedium,
                    color = TimeFlowColors.TextPrimary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                )
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (result.isOnTime) TimeFlowColors.Success.copy(alpha = 0.1f) else TimeFlowColors.GrayLight,
                    ),
                ) {
                    Text(
                        text = if (result.isOnTime) "A tiempo" else "Excedido",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = if (result.isOnTime) TimeFlowColors.Success else TimeFlowColors.TextSecondary,
                    )
                }
            }

            Text(
                text = "${result.date} | ${result.totalActual} de ${result.totalPlanned}",
                style = MaterialTheme.typography.bodyMedium,
                color = TimeFlowColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text("Tiempo por sección", style = MaterialTheme.typography.bodyMedium, color = TimeFlowColors.Accent)
            Spacer(modifier = Modifier.height(12.dp))

            // Bar chart
            Row(
                modifier = Modifier.fillMaxWidth().height(80.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom,
            ) {
                result.sectionResults.forEach { sr ->
                    val plannedMin = sr.planned.split(":").first().toIntOrNull() ?: 3
                    val actualMin = sr.actual.split(":").first().toIntOrNull() ?: 3
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.Bottom) {
                            Box(
                                modifier = Modifier
                                    .width(16.dp)
                                    .height((plannedMin * 14).coerceAtLeast(8).dp)
                                    .background(TimeFlowColors.Navy, RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                            )
                            Box(
                                modifier = Modifier
                                    .width(16.dp)
                                    .height((actualMin * 14).coerceAtLeast(8).dp)
                                    .background(TimeFlowColors.GrayMuted, RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            result.sectionResults.forEach { sr ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(sr.name, style = MaterialTheme.typography.bodyLarge, color = TimeFlowColors.TextPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            "${sr.actual} / ${sr.planned}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = TimeFlowColors.TextPrimary,
                        )
                        Text(sr.difference, style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.Error)
                    }
                }
                Divider(color = TimeFlowColors.GrayBorder)
            }

            Spacer(modifier = Modifier.height(24.dp))
            TFPrimaryButton(text = "VER SUGERENCIAS DE MEJORA", onClick = onSuggestions)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TFSecondaryButton(text = "NOTAS", onClick = onNotes, modifier = Modifier.weight(1f))
                TFSecondaryButton(text = "COMPARTIR", onClick = onShare, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
