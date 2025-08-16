package com.vibe.skillpulse.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibe.skillpulse.ui.theme.*
import com.vibe.skillpulse.ui.theme.ThemeManager
import com.vibe.skillpulse.ui.theme.themeColors
import com.vibe.skillpulse.ui.viewmodels.AuthViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(
    onNavigateBack: () -> Unit,
    themeManager: ThemeManager,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    val isDarkTheme by themeManager.isDarkTheme.collectAsState(initial = true)
    val coroutineScope = rememberCoroutineScope()
    var linkedInConnected by remember { mutableStateOf(false) }
    var courseraConnected by remember { mutableStateOf(true) }
    
    val colors = themeColors()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.backgroundPrimary)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Text(
                    text = "←",
                    fontSize = 24.sp,
                    color = colors.textPrimary
                )
            }
            
            Text(
                text = "Profile & Settings",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            IconButton(onClick = { /* TODO: Edit profile */ }) {
                Text(
                    text = "✏️",
                    fontSize = 20.sp,
                    color = colors.textPrimary
                )
            }
        }
        
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Profile Header Card
            item {
                ProfileHeaderCard()
            }
            
            // Stats Section
            item {
                StatsSection()
            }
            
            // Account Settings
            item {
                Text(
                    text = "Account Settings",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
            }
            
            // Personal Information
            item {
                PersonalInfoSection()
            }
            
            // Notification Settings
            item {
                NotificationSettingsSection(
                    notificationsEnabled = notificationsEnabled,
                    onNotificationsChanged = { notificationsEnabled = it }
                )
            }
            
            // App Settings
            item {
                AppSettingsSection(
                    darkModeEnabled = isDarkTheme,
                    onDarkModeChanged = { isDark ->
                        coroutineScope.launch {
                            themeManager.setDarkTheme(isDark)
                        }
                    }
                )
            }
            
            // Learning Platform Integrations
            item {
                Text(
                    text = "Learning Integrations",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
            }
            
            item {
                LearningIntegrationsSection(
                    linkedInConnected = linkedInConnected,
                    courseraConnected = courseraConnected,
                    onLinkedInChanged = { linkedInConnected = it },
                    onCourseraChanged = { courseraConnected = it }
                )
            }
            
            // Skills Being Tracked
            item {
                SkillsTrackingSection()
            }
            
            // Support & About
            item {
                SupportSection()
            }
            
            // Logout Button
            item {
                LogoutButton(
                    onSignOut = {
                        authViewModel.signOut()
                        onNavigateBack()
                    }
                )
            }
            
            // Bottom spacing
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
private fun ProfileHeaderCard() {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Picture
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(colors.surfaceSecondary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "RK",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Name and Role
            Text(
                text = "Ravindra Kumar",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Text(
                text = "Android Developer",
                fontSize = 16.sp,
                color = colors.textSecondary
            )
            
            Text(
                text = "ravindra.kumar@cognizant.com",
                fontSize = 14.sp,
                color = colors.textTertiary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Department and Location
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🏢",
                        fontSize = 20.sp
                    )
                    Text(
                        text = "Android Development",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                }
                
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "📍",
                        fontSize = 20.sp
                    )
                    Text(
                        text = "Bangalore, India",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                }
                
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "📅",
                        fontSize = 20.sp
                    )
                    Text(
                        text = "Joined 2023",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun StatsSection() {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem("Level", "7", "🎯")
            StatItem("XP", "650", "⭐")
            StatItem("Courses", "12", "📚")
            StatItem("Streak", "7 days", "🔥")
        }
    }
}

@Composable
private fun StatItem(label: String, value: String, icon: String) {
    val colors = themeColors()
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = icon,
            fontSize = 24.sp
        )
        Text(
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = colors.textTertiary
        )
    }
}

@Composable
private fun PersonalInfoSection() {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Personal Information",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            InfoRow("Full Name", "Ravindra Kumar")
            InfoRow("Email", "ravindra.kumar@cognizant.com")
            InfoRow("Phone", "+91 98765 43210")
            InfoRow("Employee ID", "CT123456")
            InfoRow("Manager", "Sarah Johnson")
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    val colors = themeColors()
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = colors.textSecondary
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = colors.textPrimary
        )
    }
}

@Composable
private fun NotificationSettingsSection(
    notificationsEnabled: Boolean,
    onNotificationsChanged: (Boolean) -> Unit
) {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Notifications",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            NotificationOption(
                title = "Push Notifications",
                description = "Receive notifications about new courses and achievements",
                enabled = notificationsEnabled,
                onChanged = onNotificationsChanged
            )
            
            NotificationOption(
                title = "Email Notifications",
                description = "Get weekly progress reports via email",
                enabled = true,
                onChanged = { /* TODO */ }
            )
            
            NotificationOption(
                title = "Streak Reminders",
                description = "Daily reminders to maintain your learning streak",
                enabled = true,
                onChanged = { /* TODO */ }
            )
            
            NotificationOption(
                title = "Course Recommendations",
                description = "AI-powered course suggestions",
                enabled = true,
                onChanged = { /* TODO */ }
            )
        }
    }
}

@Composable
private fun NotificationOption(
    title: String,
    description: String,
    enabled: Boolean,
    onChanged: (Boolean) -> Unit
) {
    val colors = themeColors()
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textPrimary
            )
            Text(
                text = description,
                fontSize = 12.sp,
                color = colors.textTertiary
            )
        }
        
        Switch(
            checked = enabled,
            onCheckedChange = onChanged,
            colors = SwitchDefaults.colors(
                checkedThumbColor = colors.primary,
                checkedTrackColor = colors.primary.copy(alpha = 0.3f)
            )
        )
    }
}

@Composable
private fun AppSettingsSection(
    darkModeEnabled: Boolean,
    onDarkModeChanged: (Boolean) -> Unit
) {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "App Settings",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            NotificationOption(
                title = "Dark Mode",
                description = "Use dark theme for better experience",
                enabled = darkModeEnabled,
                onChanged = onDarkModeChanged
            )
            
            NotificationOption(
                title = "Auto-sync",
                description = "Automatically sync progress across devices",
                enabled = true,
                onChanged = { /* TODO */ }
            )
            
            NotificationOption(
                title = "Data Usage",
                description = "Optimize for lower data consumption",
                enabled = false,
                onChanged = { /* TODO */ }
            )
        }
    }
}

@Composable
private fun LearningIntegrationsSection(
    linkedInConnected: Boolean,
    courseraConnected: Boolean,
    onLinkedInChanged: (Boolean) -> Unit,
    onCourseraChanged: (Boolean) -> Unit
) {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Connect Learning Platforms",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            IntegrationOption(
                title = "LinkedIn Learning",
                description = "Sync your LinkedIn Learning progress",
                icon = "💼",
                connected = linkedInConnected,
                onConnect = onLinkedInChanged
            )
            
            IntegrationOption(
                title = "Coursera",
                description = "Import your Coursera certificates",
                icon = "🎓",
                connected = courseraConnected,
                onConnect = onCourseraChanged
            )
            
            IntegrationOption(
                title = "Udemy",
                description = "Connect your Udemy account",
                icon = "📖",
                connected = false,
                onConnect = { /* TODO */ }
            )
        }
    }
}

@Composable
private fun IntegrationOption(
    title: String,
    description: String,
    icon: String,
    connected: Boolean,
    onConnect: (Boolean) -> Unit
) {
    val colors = themeColors()
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = icon,
                fontSize = 24.sp
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = colors.textPrimary
                )
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = colors.textTertiary
                )
            }
        }
        
        if (connected) {
            Button(
                onClick = { onConnect(false) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.error
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Disconnect",
                    fontSize = 12.sp
                )
            }
        } else {
            Button(
                onClick = { onConnect(true) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.success
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Connect",
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun SkillsTrackingSection() {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Skills Being Tracked",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            val skills = listOf(
                "Android Development" to 85,
                "Kotlin Programming" to 78,
                "UI/UX Design" to 65,
                "Cloud Computing" to 45,
                "Data Science" to 30
            )
            
            skills.forEach { (skill, progress) ->
                SkillProgressItem(skill, progress)
            }
        }
    }
}

@Composable
private fun SkillProgressItem(skill: String, progress: Int) {
    val colors = themeColors()
    
    Column(
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = skill,
                fontSize = 14.sp,
                color = colors.textPrimary
            )
            Text(
                text = "$progress%",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textSecondary
            )
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        LinearProgressIndicator(
            progress = progress / 100f,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = colors.primary,
            trackColor = colors.surfaceSecondary
        )
    }
}

@Composable
private fun SupportSection() {
    val colors = themeColors()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Support & About",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            SupportOption("Help & FAQ", "❓") { /* TODO */ }
            SupportOption("Contact Support", "📧") { /* TODO */ }
            SupportOption("Privacy Policy", "🔒") { /* TODO */ }
            SupportOption("Terms of Service", "📋") { /* TODO */ }
            SupportOption("App Version", "ℹ️", "v1.0.0") { /* TODO */ }
        }
    }
}

@Composable
private fun SupportOption(
    title: String,
    icon: String,
    subtitle: String? = null,
    onClick: () -> Unit
) {
    val colors = themeColors()
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 20.sp
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                color = colors.textPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = colors.textTertiary
                )
            }
        }
        
        Text(
            text = ">",
            fontSize = 16.sp,
            color = colors.textTertiary
        )
    }
}

@Composable
private fun LogoutButton(onSignOut: () -> Unit) {
    val colors = themeColors()
    
    Button(
        onClick = onSignOut,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.error
        )
    ) {
        Text(
            text = "Logout",
            fontSize = 16.sp,
            color = colors.textPrimary
        )
    }
}
