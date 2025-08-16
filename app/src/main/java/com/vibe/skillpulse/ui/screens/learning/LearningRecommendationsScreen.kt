package com.vibe.skillpulse.ui.screens.learning

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibe.skillpulse.ui.theme.*

@Composable
fun LearningRecommendationsScreen(
    onNavigateToCourseDetail: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedSkillArea by remember { mutableStateOf("All") }
    var selectedTimeFilter by remember { mutableStateOf("Any") }
    
    val skillAreas = listOf("All", "Android Development", "UI/UX Design", "Cloud Computing", "Data Science", "DevOps")
    val timeFilters = listOf("Any", "Quick (< 30m)", "Short (30m - 1h)", "Medium (1h - 2h)", "Long (> 2h)")
    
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
                text = "Learning Recommendations",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            IconButton(onClick = { /* TODO: Refresh recommendations */ }) {
                Text(
                    text = "🔄",
                    fontSize = 20.sp,
                    color = TextPrimary
                )
            }
        }
        
        // Filters
        Column(
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            Text(
                text = "Filter by Skill Area",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(skillAreas.size) { index ->
                    val skillArea = skillAreas[index]
                    FilterChip(
                        selected = selectedSkillArea == skillArea,
                        onClick = { selectedSkillArea = skillArea },
                        label = { Text(skillArea) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = TextPrimary
                        )
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Filter by Time",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(timeFilters.size) { index ->
                    val timeFilter = timeFilters[index]
                    FilterChip(
                        selected = selectedTimeFilter == timeFilter,
                        onClick = { selectedTimeFilter = timeFilter },
                        label = { Text(timeFilter) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = TextPrimary
                        )
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // AI Recommendations Section
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AI Recommendations",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                
                TextButton(
                    onClick = { /* TODO: Ask AI for new recommendations */ }
                ) {
                    Text(
                        text = "Ask AI",
                        color = AccentPurple,
                        fontSize = 14.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Course Cards
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CourseCard(
                    title = "Advanced Kotlin Development",
                    description = "Master coroutines, Flow, and advanced Kotlin features for better Android apps",
                    skillArea = "Android Development",
                    xpReward = 150,
                    timeRequired = "2h 30m",
                    difficulty = "INTERMEDIATE",
                    relevanceScore = 95,
                    onClick = { onNavigateToCourseDetail("kotlin-advanced") }
                )
                
                CourseCard(
                    title = "UI/UX Design Principles",
                    description = "Learn modern design patterns, accessibility, and user experience best practices",
                    skillArea = "UI/UX Design",
                    xpReward = 120,
                    timeRequired = "1h 45m",
                    difficulty = "BEGINNER",
                    relevanceScore = 88,
                    onClick = { onNavigateToCourseDetail("uiux-design") }
                )
                
                CourseCard(
                    title = "Cloud Architecture Fundamentals",
                    description = "Understanding microservices, containerization, and cloud deployment strategies",
                    skillArea = "Cloud Computing",
                    xpReward = 200,
                    timeRequired = "3h 15m",
                    difficulty = "ADVANCED",
                    relevanceScore = 92,
                    onClick = { onNavigateToCourseDetail("cloud-architecture") }
                )
                
                CourseCard(
                    title = "Data Science Basics",
                    description = "Introduction to data analysis, visualization, and machine learning concepts",
                    skillArea = "Data Science",
                    xpReward = 180,
                    timeRequired = "2h 45m",
                    difficulty = "INTERMEDIATE",
                    relevanceScore = 85,
                    onClick = { onNavigateToCourseDetail("data-science") }
                )
                
                CourseCard(
                    title = "DevOps Pipeline Automation",
                    description = "Learn CI/CD, infrastructure as code, and automated testing practices",
                    skillArea = "DevOps",
                    xpReward = 160,
                    timeRequired = "2h 15m",
                    difficulty = "INTERMEDIATE",
                    relevanceScore = 90,
                    onClick = { onNavigateToCourseDetail("devops-automation") }
                )
            }
        }
    }
}

@Composable
private fun CourseCard(
    title: String,
    description: String,
    skillArea: String,
    xpReward: Int,
    timeRequired: String,
    difficulty: String,
    relevanceScore: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfacePrimary
        ),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Header with title and relevance score
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = skillArea,
                        fontSize = 14.sp,
                        color = AccentPurple,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "$relevanceScore%",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = SuccessGreen
                    )
                    Text(
                        text = "Relevant",
                        fontSize = 12.sp,
                        color = TextTertiary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Description
            Text(
                text = description,
                fontSize = 14.sp,
                color = TextSecondary,
                lineHeight = 20.sp
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Course details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left side - XP and time
                Column {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "⭐",
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$xpReward XP",
                                fontSize = 14.sp,
                                color = XpGold,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "⏱️",
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = timeRequired,
                                fontSize = 14.sp,
                                color = TextSecondary
                            )
                        }
                    }
                }
                
                // Right side - difficulty and start button
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Difficulty badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                when (difficulty) {
                                    "BEGINNER" -> SuccessGreen.copy(alpha = 0.2f)
                                    "INTERMEDIATE" -> WarningOrange.copy(alpha = 0.2f)
                                    "ADVANCED" -> ErrorRed.copy(alpha = 0.2f)
                                    else -> TextTertiary.copy(alpha = 0.2f)
                                }
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = difficulty,
                            fontSize = 12.sp,
                            color = when (difficulty) {
                                "BEGINNER" -> SuccessGreen
                                "INTERMEDIATE" -> WarningOrange
                                "ADVANCED" -> ErrorRed
                                else -> TextTertiary
                            },
                            fontWeight = FontWeight.Medium
                        )
                    }
                    
                    // Start button
                    Button(
                        onClick = onClick,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryBlue
                        )
                    ) {
                        Text(
                            text = "Start Now",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
