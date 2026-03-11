package com.timeflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.timeflow.app.data.*
import com.timeflow.app.ui.components.*
import com.timeflow.app.ui.theme.TimeFlowColors

// ════════════════════════════════════════════════════════════════════
// STEP 1: NOMBRE (Page 3)
// ════════════════════════════════════════════════════════════════════
@Composable
fun Step1NameScreen(
    presentation: Presentation,
    onNameChanged: (String) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    var name by remember { mutableStateOf(presentation.name) }

    Scaffold(
        topBar = { TFTopBar(title = "Nueva Presentación", onBack = onBack) },
        bottomBar = {
            TFBottomBar(selectedIndex = 1, onItemSelected = { })
        },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
        ) {
            StepDots(totalSteps = 6, currentStep = 0)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Paso 1 de 6",
                style = MaterialTheme.typography.bodySmall,
                color = TimeFlowColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Nombre",
                style = MaterialTheme.typography.headlineLarge,
                color = TimeFlowColors.TextPrimary,
            )
            Text(
                text = "Ingresa un nombre para identificar tu presentación",
                style = MaterialTheme.typography.bodyMedium,
                color = TimeFlowColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Nombre de la presentación",
                style = MaterialTheme.typography.titleSmall,
                color = TimeFlowColors.TextPrimary,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = name,
                onValueChange = {
                    if (it.length <= 50) {
                        name = it
                        onNameChanged(it)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Q4 Sales Review") },
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = TimeFlowColors.Navy,
                    unfocusedBorderColor = TimeFlowColors.GrayBorder,
                ),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Máximo 50 caracteres",
                style = MaterialTheme.typography.bodySmall,
                color = TimeFlowColors.TextSecondary,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End,
            )

            Spacer(modifier = Modifier.weight(1f))

            TFPrimaryButton(
                text = "SIGUIENTE",
                onClick = onNext,
                enabled = name.isNotBlank(),
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ════════════════════════════════════════════════════════════════════
// STEP 2: DURACIÓN TOTAL (Page 4)
// ════════════════════════════════════════════════════════════════════
@Composable
fun Step2DurationScreen(
    presentation: Presentation,
    onDurationChanged: (Int, Int) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    var minutes by remember { mutableIntStateOf(presentation.totalDurationMinutes) }
    var seconds by remember { mutableIntStateOf(presentation.totalDurationSeconds) }

    Scaffold(
        topBar = { TFTopBar(title = "Nueva Presentación", onBack = onBack) },
        bottomBar = { TFBottomBar(selectedIndex = 1, onItemSelected = { }) },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
        ) {
            StepDots(totalSteps = 6, currentStep = 1)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Paso 2 de 6", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)

            Spacer(modifier = Modifier.height(24.dp))

            Text("Duración Total", style = MaterialTheme.typography.headlineLarge, color = TimeFlowColors.TextPrimary)
            Text("¿Cuánto tiempo tienes asignado?", style = MaterialTheme.typography.bodyMedium, color = TimeFlowColors.TextSecondary)

            Spacer(modifier = Modifier.height(32.dp))

            // Big time display
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = TimeFlowColors.GrayLight),
                elevation = CardDefaults.cardElevation(0.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "%02d".format(minutes),
                            fontSize = 56.sp,
                            fontWeight = FontWeight.Bold,
                            color = TimeFlowColors.Navy,
                        )
                        Text("min", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)
                    }
                    Text(":", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = TimeFlowColors.Navy,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 0.dp).offset(y = (-8).dp))
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "%02d".format(seconds),
                            fontSize = 56.sp,
                            fontWeight = FontWeight.Bold,
                            color = TimeFlowColors.Navy,
                        )
                        Text("seg", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Presets
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                durationPresets.forEach { preset ->
                    val isSelected = minutes == preset && seconds == 0
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) TimeFlowColors.Navy else TimeFlowColors.White)
                            .border(1.dp, if (isSelected) TimeFlowColors.Navy else TimeFlowColors.GrayBorder, RoundedCornerShape(12.dp))
                            .clickable {
                                minutes = preset; seconds = 0
                                onDurationChanged(preset, 0)
                            }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "$preset",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = if (isSelected) TimeFlowColors.White else TimeFlowColors.TextPrimary,
                            )
                            Text(
                                "min",
                                fontSize = 11.sp,
                                color = if (isSelected) TimeFlowColors.GrayMuted else TimeFlowColors.TextSecondary,
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            TFPrimaryButton(text = "SIGUIENTE", onClick = onNext)
            Spacer(modifier = Modifier.height(8.dp))
            TFSecondaryButton(text = "ATRÁS", onClick = onBack)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ════════════════════════════════════════════════════════════════════
// STEP 3: SECCIONES (Page 5)
// ════════════════════════════════════════════════════════════════════
@Composable
fun Step3SectionsScreen(
    presentation: Presentation,
    onSectionsChanged: (List<Section>) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    var sections by remember {
        mutableStateOf(
            presentation.sections.ifEmpty {
                listOf(
                    Section(1, "Introducción", 3),
                    Section(2, "Resultados", 5),
                    Section(3, "Análisis", 4),
                    Section(4, "Q&A", 2),
                )
            }
        )
    }

    Scaffold(
        topBar = { TFTopBar(title = "Nueva Presentación", onBack = onBack) },
        bottomBar = { TFBottomBar(selectedIndex = 1, onItemSelected = { }) },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
        ) {
            StepDots(totalSteps = 6, currentStep = 2)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Paso 3 de 6", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))

            Text("Secciones", style = MaterialTheme.typography.headlineLarge, color = TimeFlowColors.TextPrimary)
            Text("Define las secciones de tu presentación", style = MaterialTheme.typography.bodyMedium, color = TimeFlowColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                sections.forEachIndexed { index, section ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = TimeFlowColors.White),
                        border = CardDefaults.outlinedCardBorder(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "${index + 1}.  ${section.name}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = TimeFlowColors.TextPrimary,
                            )
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Reordenar",
                                tint = TimeFlowColors.GrayMuted,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }

                // Add section button
                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val newSection = Section(sections.size + 1, "Sección ${sections.size + 1}", 3)
                            sections = sections + newSection
                            onSectionsChanged(sections)
                        },
                    shape = RoundedCornerShape(12.dp),
                    border = CardDefaults.outlinedCardBorder(),
                ) {
                    Text(
                        text = "+ Agregar sección",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        textAlign = TextAlign.Center,
                        color = TimeFlowColors.TextSecondary,
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            TFPrimaryButton(
                text = "SIGUIENTE",
                onClick = {
                    onSectionsChanged(sections)
                    onNext()
                },
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ════════════════════════════════════════════════════════════════════
// STEP 4: TIEMPO POR SECCIÓN (Page 6)
// ════════════════════════════════════════════════════════════════════
@Composable
fun Step4TimeScreen(
    presentation: Presentation,
    onSectionsChanged: (List<Section>) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    var sections by remember { mutableStateOf(presentation.sections) }
    val totalAssigned = sections.sumOf { it.durationMinutes }
    val totalAvailable = presentation.totalDurationMinutes
    val buffer = totalAvailable - totalAssigned
    val progress = totalAssigned.toFloat() / totalAvailable.toFloat()

    Scaffold(
        topBar = { TFTopBar(title = "Nueva Presentación", onBack = onBack) },
        bottomBar = { TFBottomBar(selectedIndex = 1, onItemSelected = { }) },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
        ) {
            StepDots(totalSteps = 6, currentStep = 3)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Paso 4 de 6", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))

            Text("Tiempo por Sección", style = MaterialTheme.typography.headlineLarge, color = TimeFlowColors.TextPrimary)

            Spacer(modifier = Modifier.height(16.dp))

            // Progress bar
            Text(
                text = "%02d:00/%02d:00 min".format(totalAssigned, totalAvailable),
                style = MaterialTheme.typography.bodySmall,
                color = TimeFlowColors.TextSecondary,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End,
            )
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = progress.coerceIn(0f, 1f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = TimeFlowColors.Navy,
                trackColor = TimeFlowColors.GrayBorder,
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Sections with +/- controls
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                sections.forEachIndexed { index, section ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = section.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = TimeFlowColors.TextPrimary,
                            modifier = Modifier.weight(1f),
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            // Minus button
                            IconButton(
                                onClick = {
                                    if (section.durationMinutes > 1) {
                                        sections = sections.toMutableList().apply {
                                            this[index] = section.copy(durationMinutes = section.durationMinutes - 1)
                                        }
                                        onSectionsChanged(sections)
                                    }
                                },
                                modifier = Modifier
                                    .size(40.dp)
                                    .border(1.dp, TimeFlowColors.GrayBorder, CircleShape),
                            ) {
                                Text("–", fontSize = 18.sp, color = TimeFlowColors.TextPrimary)
                            }
                            // Time display
                            Box(
                                modifier = Modifier
                                    .border(1.dp, TimeFlowColors.GrayBorder, RoundedCornerShape(10.dp))
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                            ) {
                                Text(
                                    text = "%d:00".format(section.durationMinutes),
                                    fontWeight = FontWeight.Bold,
                                    color = TimeFlowColors.TextPrimary,
                                )
                            }
                            // Plus button
                            IconButton(
                                onClick = {
                                    sections = sections.toMutableList().apply {
                                        this[index] = section.copy(durationMinutes = section.durationMinutes + 1)
                                    }
                                    onSectionsChanged(sections)
                                },
                                modifier = Modifier
                                    .size(40.dp)
                                    .border(1.dp, TimeFlowColors.GrayBorder, CircleShape),
                            ) {
                                Text("+", fontSize = 18.sp, color = TimeFlowColors.TextPrimary)
                            }
                        }
                    }
                }

                // Buffer info
                Text(
                    text = "Buffer: %d:00 min restante".format(buffer.coerceAtLeast(0)),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (buffer >= 0) TimeFlowColors.TextSecondary else TimeFlowColors.Error,
                )
            }

            TFPrimaryButton(text = "SIGUIENTE", onClick = { onSectionsChanged(sections); onNext() })
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ════════════════════════════════════════════════════════════════════
// STEP 5: ALERTAS (Page 7)
// ════════════════════════════════════════════════════════════════════
@Composable
fun Step5AlertsScreen(
    presentation: Presentation,
    onPresentationChanged: (Presentation) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    var p by remember { mutableStateOf(presentation) }

    Scaffold(
        topBar = { TFTopBar(title = "Nueva Presentación", onBack = onBack) },
        bottomBar = { TFBottomBar(selectedIndex = 1, onItemSelected = { }) },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
        ) {
            StepDots(totalSteps = 6, currentStep = 4)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Paso 5 de 6", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))

            Text("Alertas", style = MaterialTheme.typography.headlineLarge, color = TimeFlowColors.TextPrimary)
            Spacer(modifier = Modifier.height(24.dp))

            // Toggle rows
            AlertToggleRow("Vibración al 80%", p.alertAt80) { p = p.copy(alertAt80 = it); onPresentationChanged(p) }
            Divider(color = TimeFlowColors.GrayBorder)
            AlertToggleRow("Vibración al 100%", p.alertAt100) { p = p.copy(alertAt100 = it); onPresentationChanged(p) }
            Divider(color = TimeFlowColors.GrayBorder)
            AlertToggleRow("Cambio de sección", p.alertSectionChange) { p = p.copy(alertSectionChange = it); onPresentationChanged(p) }
            Divider(color = TimeFlowColors.GrayBorder)
            AlertToggleRow("Alerta a 1 min", p.alertAt1Min) { p = p.copy(alertAt1Min = it); onPresentationChanged(p) }

            Spacer(modifier = Modifier.height(24.dp))

            // Alert type
            Text(
                text = "Tipo de alerta:",
                style = MaterialTheme.typography.bodyMedium,
                color = TimeFlowColors.TextSecondary,
            )
            Spacer(modifier = Modifier.height(12.dp))

            AlertType.entries.forEach { type ->
                val label = when (type) {
                    AlertType.VIBRATION -> "Vibración"
                    AlertType.SOUND -> "Sonido"
                    AlertType.BOTH -> "Ambos"
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { p = p.copy(alertType = type); onPresentationChanged(p) }
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(
                        selected = p.alertType == type,
                        onClick = { p = p.copy(alertType = type); onPresentationChanged(p) },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = TimeFlowColors.Navy,
                        ),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(label, style = MaterialTheme.typography.bodyLarge, color = TimeFlowColors.TextPrimary)
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            TFPrimaryButton(text = "SIGUIENTE", onClick = onNext)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun AlertToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, color = TimeFlowColors.TextPrimary)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = TimeFlowColors.White,
                checkedTrackColor = TimeFlowColors.Navy,
                uncheckedThumbColor = TimeFlowColors.White,
                uncheckedTrackColor = TimeFlowColors.GrayMuted,
            ),
        )
    }
}

// ════════════════════════════════════════════════════════════════════
// STEP 6: CONFIRMAR (Page 8)
// ════════════════════════════════════════════════════════════════════
@Composable
fun Step6ConfirmScreen(
    presentation: Presentation,
    onCreate: () -> Unit,
    onEdit: () -> Unit,
    onBack: () -> Unit,
) {
    val alertsList = buildList {
        if (presentation.alertAt80) add("Vibración 80%")
        if (presentation.alertAt100) add("Vibración 100%")
        if (presentation.alertSectionChange) add("Cambio sección")
        if (presentation.alertAt1Min) add("Alerta 1 min")
    }.joinToString(", ")

    val alertTypeLabel = when (presentation.alertType) {
        AlertType.VIBRATION -> "Vibración"
        AlertType.SOUND -> "Sonido"
        AlertType.BOTH -> "Ambos"
    }

    val sectionsSummary = presentation.sections.joinToString(" | ") {
        "${it.name.take(5)} ${it.durationMinutes}:00'"
    }

    Scaffold(
        topBar = { TFTopBar(title = "Nueva Presentación", onBack = onBack) },
        bottomBar = { TFBottomBar(selectedIndex = 1, onItemSelected = { }) },
        containerColor = TimeFlowColors.White,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
        ) {
            StepDots(totalSteps = 6, currentStep = 5)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Paso 6 de 6", style = MaterialTheme.typography.bodySmall, color = TimeFlowColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))

            Text("Confirmar", style = MaterialTheme.typography.headlineLarge, color = TimeFlowColors.TextPrimary)
            Spacer(modifier = Modifier.height(24.dp))

            // Summary card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = TimeFlowColors.White),
                border = CardDefaults.outlinedCardBorder(),
            ) {
                Column {
                    ConfirmRow("Nombre:", presentation.name.ifEmpty { "Q4 Sales Review" })
                    Divider(color = TimeFlowColors.GrayBorder)
                    ConfirmRow("Duración:", "${presentation.totalDurationMinutes}:00 min")
                    Divider(color = TimeFlowColors.GrayBorder)
                    ConfirmRow("Secciones:", "${presentation.sections.size}")
                    Divider(color = TimeFlowColors.GrayBorder)
                    ConfirmRow("Alertas:", alertsList.ifEmpty { "Ninguna" })
                    Divider(color = TimeFlowColors.GrayBorder)
                    ConfirmRow("Tipo:", alertTypeLabel)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (sectionsSummary.isNotEmpty()) {
                Text(
                    text = sectionsSummary,
                    style = MaterialTheme.typography.bodySmall,
                    color = TimeFlowColors.TextSecondary,
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            TFPrimaryButton(text = "CREAR PRESENTACIÓN", onClick = onCreate)
            Spacer(modifier = Modifier.height(8.dp))
            TFSecondaryButton(text = "EDITAR", onClick = onEdit)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ConfirmRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TimeFlowColors.TextSecondary)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = TimeFlowColors.TextPrimary,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f).padding(start = 16.dp),
        )
    }
}
