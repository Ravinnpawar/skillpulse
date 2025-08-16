package com.vibe.skillpulse.ui.screens.progress

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import java.util.*

@Composable
fun ProgressTrackingScreen(
    onNavigateBack: () -> Unit
) {
    var selectedMonth by remember { mutableStateOf(Calendar.getInstance()) }
    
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
                text = "Progress Tracking",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            IconButton(onClick = { /* TODO: Share progress */ }) {
                Text(
                    text = "📊",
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
            // Streak Summary Card
            item {
                StreakSummaryCard()
            }
            
            // Calendar Section
            item {
                Text(
                    text = "Learning Calendar",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            
            item {
                LearningCalendar(
                    selectedMonth = selectedMonth,
                    onMonthChanged = { selectedMonth = it }
                )
            }
            
            // Weekly Progress
            item {
                WeeklyProgressSection()
            }
            
            // Monthly Stats
            item {
                MonthlyStatsSection()
            }
            
            // AI Suggestions
            item {
                AiSuggestionsSection()
            }
            
            // Bottom spacing
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
private fun StreakSummaryCard() {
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
                text = "🔥 Current Streak",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StreakStat("Current", "7 days", "🔥")
                StreakStat("Longest", "15 days", "👑")
                StreakStat("Total", "45 days", "📅")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Streak progress
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Next milestone: 10 days",
                    fontSize = 14.sp,
                    color = TextSecondary
                )
                
                Text(
                    text = "70%",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = SuccessGreen
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LinearProgressIndicator(
                progress = 0.7f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = SuccessGreen,
                trackColor = SurfaceSecondary
            )
        }
    }
}

@Composable
private fun StreakStat(label: String, value: String, icon: String) {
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
            color = TextPrimary
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = TextTertiary
        )
    }
}

@Composable
private fun LearningCalendar(
    selectedMonth: Calendar,
    onMonthChanged: (Calendar) -> Unit
) {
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
            // Month Navigation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { 
                        val newMonth = selectedMonth.clone() as Calendar
                        newMonth.add(Calendar.MONTH, -1)
                        onMonthChanged(newMonth)
                    }
                ) {
                    Text(
                        text = "←",
                        fontSize = 20.sp,
                        color = TextPrimary
                    )
                }
                
                Text(
                    text = "${selectedMonth.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault())} ${selectedMonth.get(Calendar.YEAR)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                
                IconButton(
                    onClick = { 
                        val newMonth = selectedMonth.clone() as Calendar
                        newMonth.add(Calendar.MONTH, 1)
                        onMonthChanged(newMonth)
                    }
                ) {
                    Text(
                        text = "→",
                        fontSize = 20.sp,
                        color = TextPrimary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Day headers
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                val daysOfWeek = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
                daysOfWeek.forEach { day ->
                    Text(
                        text = day,
                        modifier = Modifier.weight(1f),
                        fontSize = 12.sp,
                        color = TextTertiary,
                        textAlign = TextAlign.Center
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Calendar grid
            val calendar = selectedMonth.clone() as Calendar
            calendar.set(Calendar.DAY_OF_MONTH, 1)
            
            val firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) - 1
            val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
            
            val activeDays = getActiveLearningDays(selectedMonth)
            
            repeat(6) { week ->
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    repeat(7) { dayOfWeek ->
                        val dayNumber = week * 7 + dayOfWeek - firstDayOfWeek + 1
                        
                        if (dayNumber > 0 && dayNumber <= daysInMonth) {
                            val date = selectedMonth.clone() as Calendar
                            date.set(Calendar.DAY_OF_MONTH, dayNumber)
                            val isActive = activeDays.contains(date)
                            val isToday = isToday(date)
                            
                            CalendarDay(
                                day = dayNumber,
                                isActive = isActive,
                                isToday = isToday,
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                LegendItem("Active", SuccessGreen)
                LegendItem("Today", PrimaryBlue)
                LegendItem("Inactive", SurfaceSecondary)
            }
        }
    }
}

@Composable
private fun CalendarDay(
    day: Int,
    isActive: Boolean,
    isToday: Boolean,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when {
        isToday -> PrimaryBlue
        isActive -> SuccessGreen
        else -> SurfaceSecondary
    }
    
    val textColor = when {
        isToday -> TextPrimary
        isActive -> TextPrimary
        else -> TextTertiary
    }
    
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .then(
                if (isToday) {
                    Modifier.border(2.dp, PrimaryBlue, CircleShape)
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day.toString(),
            fontSize = 12.sp,
            color = textColor,
            fontWeight = if (isToday || isActive) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun LegendItem(label: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(color)
        )
        
        Spacer(modifier = Modifier.width(4.dp))
        
        Text(
            text = label,
            fontSize = 10.sp,
            color = TextTertiary
        )
    }
}

@Composable
private fun WeeklyProgressSection() {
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
                text = "This Week's Progress",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            val weeklyData = getWeeklyProgressData()
            
            weeklyData.forEach { (day, hours, xp) ->
                WeeklyProgressItem(day, hours, xp)
                if (day != weeklyData.last().first) {
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
private fun WeeklyProgressItem(day: String, hours: Float, xp: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = day,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = TextPrimary,
            modifier = Modifier.weight(1f)
        )
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⏱️",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${hours}h",
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            }
            
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⭐",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "$xp XP",
                    fontSize = 14.sp,
                    color = XpGold,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun MonthlyStatsSection() {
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
                text = "Monthly Statistics",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MonthlyStat("Total Hours", "42.5h", "⏱️")
                MonthlyStat("XP Earned", "1,250", "⭐")
                MonthlyStat("Courses", "8", "📚")
                MonthlyStat("Badges", "3", "🏆")
            }
        }
    }
}

@Composable
private fun MonthlyStat(label: String, value: String, icon: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = icon,
            fontSize = 20.sp
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = TextTertiary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun AiSuggestionsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceSecondary
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "💡",
                    fontSize = 24.sp
                )
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Text(
                    text = "AI Suggestions",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            val suggestions = getAiSuggestions()
            
            suggestions.forEach { suggestion ->
                SuggestionItem(suggestion)
                if (suggestion != suggestions.last()) {
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun SuggestionItem(suggestion: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            fontSize = 16.sp,
            color = AccentPurple,
            modifier = Modifier.padding(top = 2.dp)
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Text(
            text = suggestion,
            fontSize = 14.sp,
            color = TextSecondary,
            lineHeight = 20.sp,
            modifier = Modifier.weight(1f)
        )
    }
}

// Helper functions
private fun getActiveLearningDays(month: Calendar): Set<Calendar> {
    // Mock data - in real app, this would come from database
    val activeDays = mutableSetOf<Calendar>()
    
    // Add some random active days for the month
    repeat(15) {
        val randomDay = (1..month.getActualMaximum(Calendar.DAY_OF_MONTH)).random()
        val date = month.clone() as Calendar
        date.set(Calendar.DAY_OF_MONTH, randomDay)
        activeDays.add(date)
    }
    
    // Ensure today is active if it's in the current month
    val today = Calendar.getInstance()
    if (today.get(Calendar.MONTH) == month.get(Calendar.MONTH) && 
        today.get(Calendar.YEAR) == month.get(Calendar.YEAR)) {
        activeDays.add(today)
    }
    
    return activeDays
}

private fun isToday(date: Calendar): Boolean {
    val today = Calendar.getInstance()
    return date.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
           date.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
           date.get(Calendar.DAY_OF_MONTH) == today.get(Calendar.DAY_OF_MONTH)
}

private fun getWeeklyProgressData(): List<Triple<String, Float, Int>> {
    return listOf(
        Triple("Mon", 2.5f, 150),
        Triple("Tue", 1.8f, 120),
        Triple("Wed", 3.2f, 200),
        Triple("Thu", 2.0f, 140),
        Triple("Fri", 1.5f, 100),
        Triple("Sat", 4.0f, 250),
        Triple("Sun", 2.5f, 180)
    )
}

private fun getAiSuggestions(): List<String> {
    return listOf(
        "Try to maintain your 7-day streak by learning for at least 30 minutes each day",
        "Your best learning time is in the evening. Consider scheduling your sessions around 7-9 PM",
        "You're close to unlocking the 'Consistency King' badge. Keep up the momentum!",
        "Based on your progress, you might enjoy the 'Cloud Architecture' course next",
        "Consider joining a study group to maintain motivation and accountability"
    )
}
