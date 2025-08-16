package com.vibe.skillpulse.ui.screens.gamification

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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

@Composable
fun GamificationScreen(
    onNavigateBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPrimary)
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
                    color = TextPrimary
                )
            }
            
            Text(
                text = "Gamification",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            IconButton(onClick = { /* TODO: Share achievements */ }) {
                Text(
                    text = "🏆",
                    fontSize = 20.sp,
                    color = TextPrimary
                )
            }
        }
        
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // XP Progress Section
            item {
                XpProgressCard()
            }
            
            // Badge Gallery Section
            item {
                Text(
                    text = "Badge Gallery",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            
            // Badge Categories
            item {
                BadgeCategories()
            }
            
            // Badge Grid
            items(getMockBadges()) { badge ->
                BadgeCard(badge = badge)
            }
            
            // XP History Section
            item {
                XpHistorySection()
            }
            
            // Motivational AI Quote
            item {
                MotivationalQuoteCard()
            }
            
            // Bottom spacing
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
private fun XpProgressCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Your Progress",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Level and XP
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Level 7",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                    Text(
                        text = "650 / 700 XP",
                        fontSize = 14.sp,
                        color = TextSecondary
                    )
                }
                
                Text(
                    text = "⭐ 650",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = XpGold
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Progress bar
            LinearProgressIndicator(
                progress = 0.93f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = PrimaryBlue,
                trackColor = SurfaceSecondary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "50 XP to next level",
                fontSize = 12.sp,
                color = TextTertiary
            )
        }
    }
}

@Composable
private fun BadgeCategories() {
    val categories = listOf("All", "Skill", "Streak", "Achievement")
    var selectedCategory by remember { mutableStateOf("All") }
    
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            FilterChip(
                selected = selectedCategory == category,
                onClick = { selectedCategory = category },
                label = { Text(category) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = PrimaryBlue,
                    selectedLabelColor = TextPrimary
                )
            )
        }
    }
}

@Composable
private fun BadgeCard(badge: MockBadge) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (badge.isUnlocked) SurfacePrimary else SurfaceSecondary
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Badge Icon
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (badge.isUnlocked) {
                            when (badge.rarity) {
                                "COMMON" -> SuccessGreen.copy(alpha = 0.2f)
                                "RARE" -> PrimaryBlue.copy(alpha = 0.2f)
                                "EPIC" -> AccentPurple.copy(alpha = 0.2f)
                                "LEGENDARY" -> XpGold.copy(alpha = 0.2f)
                                else -> SurfaceTertiary
                            }
                        } else {
                            SurfaceTertiary
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badge.icon,
                    fontSize = 32.sp,
                    color = if (badge.isUnlocked) {
                        when (badge.rarity) {
                            "COMMON" -> SuccessGreen
                            "RARE" -> PrimaryBlue
                            "EPIC" -> AccentPurple
                            "LEGENDARY" -> XpGold
                            else -> TextTertiary
                        }
                    } else {
                        TextTertiary
                    }
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Badge Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = badge.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (badge.isUnlocked) TextPrimary else TextTertiary
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = badge.description,
                    fontSize = 14.sp,
                    color = if (badge.isUnlocked) TextSecondary else TextTertiary,
                    lineHeight = 18.sp
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Rarity badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                when (badge.rarity) {
                                    "COMMON" -> SuccessGreen.copy(alpha = 0.2f)
                                    "RARE" -> PrimaryBlue.copy(alpha = 0.2f)
                                    "EPIC" -> AccentPurple.copy(alpha = 0.2f)
                                    "LEGENDARY" -> XpGold.copy(alpha = 0.2f)
                                    else -> SurfaceTertiary
                                }
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = badge.rarity,
                            fontSize = 10.sp,
                            color = when (badge.rarity) {
                                "COMMON" -> SuccessGreen
                                "RARE" -> PrimaryBlue
                                "EPIC" -> AccentPurple
                                "LEGENDARY" -> XpGold
                                else -> TextTertiary
                            },
                            fontWeight = FontWeight.Medium
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(8.dp))
                    
                    // XP requirement
                    Text(
                        text = "${badge.xpRequired} XP",
                        fontSize = 12.sp,
                        color = if (badge.isUnlocked) SuccessGreen else TextTertiary
                    )
                }
            }
            
            // Lock/Unlock indicator
            if (!badge.isUnlocked) {
                Text(
                    text = "🔒",
                    fontSize = 20.sp,
                    color = TextTertiary
                )
            }
        }
    }
}

@Composable
private fun XpHistorySection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfacePrimary
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "XP History",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Recent XP gains
            getMockXpHistory().forEach { xpEntry ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = xpEntry.source,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                        Text(
                            text = xpEntry.date,
                            fontSize = 12.sp,
                            color = TextTertiary
                        )
                    }
                    
                    Text(
                        text = "+${xpEntry.amount} XP",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SuccessGreen
                    )
                }
                
                if (xpEntry != getMockXpHistory().last()) {
                    Divider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = SurfaceSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun MotivationalQuoteCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceSecondary
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "💡",
                fontSize = 32.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "AI Motivation",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "You're making excellent progress! Your consistent learning streak shows real dedication. Keep up this momentum and you'll unlock the 'Epic Learner' badge soon!",
                fontSize = 14.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )
        }
    }
}

// Mock data classes and functions
data class MockBadge(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val xpRequired: Int,
    val isUnlocked: Boolean,
    val category: String,
    val rarity: String
)

data class MockXpEntry(
    val source: String,
    val amount: Int,
    val date: String
)

private fun getMockBadges(): List<MockBadge> {
    return listOf(
        MockBadge(
            id = "first-course",
            name = "First Steps",
            description = "Complete your first course",
            icon = "🎯",
            xpRequired = 50,
            isUnlocked = true,
            category = "Achievement",
            rarity = "COMMON"
        ),
        MockBadge(
            id = "streak-7",
            name = "Week Warrior",
            description = "Maintain a 7-day learning streak",
            icon = "🔥",
            xpRequired = 100,
            isUnlocked = true,
            category = "Streak",
            rarity = "RARE"
        ),
        MockBadge(
            id = "android-master",
            name = "Android Master",
            description = "Complete 10 Android development courses",
            icon = "🤖",
            xpRequired = 500,
            isUnlocked = false,
            category = "Skill",
            rarity = "EPIC"
        ),
        MockBadge(
            id = "streak-30",
            name = "Consistency King",
            description = "Maintain a 30-day learning streak",
            icon = "👑",
            xpRequired = 1000,
            isUnlocked = false,
            category = "Streak",
            rarity = "LEGENDARY"
        ),
        MockBadge(
            id = "ai-enthusiast",
            name = "AI Enthusiast",
            description = "Complete 5 AI-related courses",
            icon = "🧠",
            xpRequired = 300,
            isUnlocked = false,
            category = "Skill",
            rarity = "RARE"
        ),
        MockBadge(
            id = "social-learner",
            name = "Social Learner",
            description = "Share 5 courses with colleagues",
            icon = "🤝",
            xpRequired = 150,
            isUnlocked = false,
            category = "Achievement",
            rarity = "COMMON"
        )
    )
}

private fun getMockXpHistory(): List<MockXpEntry> {
    return listOf(
        MockXpEntry("Advanced Kotlin Development", 150, "Today"),
        MockXpEntry("Daily Login Bonus", 10, "Today"),
        MockXpEntry("UI/UX Design Principles", 120, "Yesterday"),
        MockXpEntry("Learning Streak Bonus", 25, "Yesterday"),
        MockXpEntry("Cloud Architecture Fundamentals", 200, "2 days ago")
    )
}

