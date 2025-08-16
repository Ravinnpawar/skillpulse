package com.vibe.skillpulse.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibe.skillpulse.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun ThemeToggleButton(
    isDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = themeColors()
    val coroutineScope = rememberCoroutineScope()
    
    Card(
        modifier = modifier
            .size(48.dp)
            .clickable {
                coroutineScope.launch {
                    onThemeChanged(!isDarkTheme)
                }
            },
        shape = CircleShape,
        colors = CardDefaults.cardColors(
            containerColor = colors.surfaceSecondary
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (isDarkTheme) "🌙" else "☀️",
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun ThemeToggleCard(
    isDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = themeColors()
    val coroutineScope = rememberCoroutineScope()
    
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isDarkTheme) "🌙" else "☀️",
                    fontSize = 24.sp
                )
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = if (isDarkTheme) "Dark Theme" else "Light Theme",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.textPrimary
                    )
                    Text(
                        text = if (isDarkTheme) "Switch to light mode" else "Switch to dark mode",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                }
            }
            
            Switch(
                checked = isDarkTheme,
                onCheckedChange = { isDark ->
                    coroutineScope.launch {
                        onThemeChanged(isDark)
                    }
                },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = colors.primary,
                    checkedTrackColor = colors.primary.copy(alpha = 0.3f)
                )
            )
        }
    }
}

