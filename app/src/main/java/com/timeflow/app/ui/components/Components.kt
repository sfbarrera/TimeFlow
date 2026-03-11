package com.timeflow.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.timeflow.app.ui.theme.TimeFlowColors

// ── Primary Button (Navy filled) ────────────────────────────────────
@Composable
fun TFPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = TimeFlowColors.Navy,
            contentColor = TimeFlowColors.White,
            disabledContainerColor = TimeFlowColors.GrayBorder,
            disabledContentColor = TimeFlowColors.GrayMuted,
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            letterSpacing = 1.5.sp,
        )
    }
}

// ── Secondary Button (Outlined) ─────────────────────────────────────
@Composable
fun TFSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(14.dp),
        border = ButtonDefaults.outlinedButtonBorder,
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = TimeFlowColors.TextPrimary,
        ),
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            letterSpacing = 1.sp,
        )
    }
}

// ── Dark Mode Button (for timer screens) ────────────────────────────
@Composable
fun TFDarkButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = TimeFlowColors.DarkCard,
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = TimeFlowColors.White,
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            letterSpacing = 1.sp,
        )
    }
}

// ── Step Dots (Onboarding / Wizard) ─────────────────────────────────
@Composable
fun StepDots(
    totalSteps: Int,
    currentStep: Int,
    modifier: Modifier = Modifier,
    activeColor: Color = TimeFlowColors.Navy,
    inactiveColor: Color = TimeFlowColors.GrayMuted,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        repeat(totalSteps) { index ->
            Box(
                modifier = Modifier
                    .size(if (index <= currentStep) 10.dp else 8.dp)
                    .clip(CircleShape)
                    .background(
                        if (index <= currentStep) activeColor else inactiveColor
                    )
            )
        }
    }
}

// ── Stat Card (Dashboard) ───────────────────────────────────────────
@Composable
fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = TimeFlowColors.White,
        ),
        border = CardDefaults.outlinedCardBorder(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = TimeFlowColors.TextSecondary,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = TimeFlowColors.TextPrimary,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

// ── Session Card (Recent sessions list) ─────────────────────────────
@Composable
fun SessionCard(
    name: String,
    duration: String,
    isOnTime: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = TimeFlowColors.White),
        border = CardDefaults.outlinedCardBorder(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TimeFlowColors.TextPrimary,
                )
                Text(
                    text = duration,
                    style = MaterialTheme.typography.bodySmall,
                    color = TimeFlowColors.TextSecondary,
                )
            }
            Text(
                text = if (isOnTime) "A tiempo" else "Excedido",
                style = MaterialTheme.typography.bodySmall,
                color = if (isOnTime) TimeFlowColors.Success else TimeFlowColors.TextSecondary,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

// ── Section Pill (Timer screen section breadcrumbs) ─────────────────
@Composable
fun SectionPill(
    text: String,
    isActive: Boolean,
    isCompleted: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val backgroundColor = when {
        isActive -> TimeFlowColors.DarkCard
        else -> Color.Transparent
    }
    val textColor = when {
        isActive -> TimeFlowColors.White
        else -> TimeFlowColors.GrayText
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .border(
                width = if (!isActive) 1.dp else 0.dp,
                color = if (!isActive) TimeFlowColors.GrayText.copy(alpha = 0.3f) else Color.Transparent,
                shape = RoundedCornerShape(20.dp),
            )
            .padding(horizontal = 14.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (isCompleted) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null,
                    modifier = Modifier.size(12.dp),
                    tint = textColor,
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = text,
                fontSize = 12.sp,
                color = textColor,
                fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal,
            )
        }
    }
}

// ── Bottom Navigation Bar ───────────────────────────────────────────
data class BottomNavItem(
    val icon: ImageVector,
    val label: String,
)

val bottomNavItems = listOf(
    BottomNavItem(Icons.Filled.Home, "Inicio"),
    BottomNavItem(Icons.Filled.EditNote, "Crear"),
    BottomNavItem(Icons.Filled.Timer, "Historial"),
    BottomNavItem(Icons.Filled.Settings, "Ajustes"),
)

@Composable
fun TFBottomBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(
        modifier = modifier,
        containerColor = TimeFlowColors.White,
        tonalElevation = 0.dp,
    ) {
        bottomNavItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onItemSelected(index) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        modifier = Modifier.size(24.dp),
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TimeFlowColors.Navy,
                    unselectedIconColor = TimeFlowColors.GrayMuted,
                    indicatorColor = Color.Transparent,
                ),
            )
        }
    }
}

// ── Top App Bar with back navigation ────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TFTopBar(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = TimeFlowColors.TextPrimary,
            )
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ChevronLeft,
                    contentDescription = "Atrás",
                    modifier = Modifier.size(28.dp),
                    tint = TimeFlowColors.TextPrimary,
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = TimeFlowColors.White,
        ),
        modifier = modifier,
    )
}
