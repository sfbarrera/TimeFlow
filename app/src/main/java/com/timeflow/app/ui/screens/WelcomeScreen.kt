package com.timeflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.timeflow.app.ui.components.StepDots
import com.timeflow.app.ui.components.TFPrimaryButton
import com.timeflow.app.ui.theme.TimeFlowColors

@Composable
fun WelcomeScreen(
    onStart: () -> Unit,
    onLogin: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TimeFlowColors.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Icon container
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    TimeFlowColors.GrayLight,
                    shape = RoundedCornerShape(24.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Default.Timer,
                contentDescription = "TimeFlow",
                modifier = Modifier.size(60.dp),
                tint = TimeFlowColors.Navy,
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Bienvenido a",
            style = MaterialTheme.typography.bodyLarge,
            color = TimeFlowColors.TextSecondary,
        )

        Text(
            text = "TimeFlow",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Black,
            color = TimeFlowColors.Navy,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Controla tu tiempo,\nmejora tus presentaciones",
            style = MaterialTheme.typography.bodyLarge,
            color = TimeFlowColors.TextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp,
        )

        Spacer(modifier = Modifier.height(24.dp))

        StepDots(totalSteps = 3, currentStep = 0)

        Spacer(modifier = Modifier.weight(1f))

        // Primary button
        TFPrimaryButton(
            text = "COMENZAR",
            onClick = onStart,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Login link
        Text(
            text = "Ya tengo cuenta → Iniciar sesión",
            style = MaterialTheme.typography.bodyMedium,
            color = TimeFlowColors.TextSecondary,
            modifier = Modifier.clickable(onClick = onLogin),
        )

        Spacer(modifier = Modifier.height(40.dp))
    }
}
