package com.timeflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.timeflow.app.ui.components.*
import com.timeflow.app.ui.theme.TimeFlowColors

@Composable
fun HomeScreen(
    onPresent: () -> Unit,
    onNewPresentation: () -> Unit,
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            TFBottomBar(
                selectedIndex = selectedTab,
                onItemSelected = {
                    selectedTab = it
                    if (it == 1) onNewPresentation()
                },
            )
        },
        containerColor = TimeFlowColors.Background,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        text = "TimeFlow",
                        style = MaterialTheme.typography.titleSmall,
                        color = TimeFlowColors.TextSecondary,
                    )
                    Text(
                        text = "Bienvenido, Andrés",
                        style = MaterialTheme.typography.headlineLarge,
                        color = TimeFlowColors.TextPrimary,
                    )
                    Text(
                        text = "Tu próxima presentación",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TimeFlowColors.TextSecondary,
                    )
                }
                // Settings icon
                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .size(48.dp)
                        .background(TimeFlowColors.White, CircleShape),
                ) {
                    Icon(
                        Icons.Default.Timer,
                        contentDescription = "Timer",
                        tint = TimeFlowColors.Navy,
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Next presentation card (dark)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = TimeFlowColors.Navy),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Q4 Sales Review",
                        style = MaterialTheme.typography.headlineSmall,
                        color = TimeFlowColors.White,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "15 min | 4 secciones | Hoy 3PM",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TimeFlowColors.GrayMuted,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onPresent,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TimeFlowColors.White,
                            contentColor = TimeFlowColors.Navy,
                        ),
                    ) {
                        Text(
                            text = "PRESENTAR",
                            fontWeight = FontWeight.Bold,
                            letterSpacing = androidx.compose.ui.unit.TextUnit(1.5f, androidx.compose.ui.unit.TextUnitType.Sp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Stats grid 2x2
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                StatCard(label = "Sesiones", value = "24", modifier = Modifier.weight(1f))
                StatCard(label = "Prom. Tiempo", value = "14:32", modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                StatCard(label = "% A tiempo", value = "78%", modifier = Modifier.weight(1f))
                StatCard(label = "Racha", value = "5", modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Recent sessions
            Text(
                text = "Sesiones recientes",
                style = MaterialTheme.typography.titleMedium,
                color = TimeFlowColors.TextPrimary,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(12.dp))

            SessionCard(
                name = "Q4 Sales Review",
                duration = "15:32",
                isOnTime = false,
            )
            Spacer(modifier = Modifier.height(8.dp))
            SessionCard(
                name = "Team Standup",
                duration = "12:03",
                isOnTime = true,
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
