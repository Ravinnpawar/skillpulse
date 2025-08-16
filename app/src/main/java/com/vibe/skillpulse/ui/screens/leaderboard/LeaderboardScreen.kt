package com.vibe.skillpulse.ui.screens.leaderboard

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

@Composable
fun LeaderboardScreen(
    onNavigateBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Company-wide", "My Department")
    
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
                text = "Leaderboard",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            IconButton(onClick = { /* TODO: Share leaderboard */ }) {
                Text(
                    text = "📊",
                    fontSize = 20.sp,
                    color = TextPrimary
                )
            }
        }
        
        // Tab Row
        TabRow(
            selectedTabIndex = selectedTab,
            modifier = Modifier.padding(horizontal = 24.dp),
            containerColor = SurfacePrimary,
            contentColor = PrimaryBlue
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Current User Position Card
        CurrentUserPositionCard(
            user = getCurrentUser(),
            isCompanyWide = selectedTab == 0
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Leaderboard List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val leaderboardData = if (selectedTab == 0) {
                getCompanyWideLeaderboard()
            } else {
                getDepartmentLeaderboard()
            }
            
            items(leaderboardData) { user ->
                LeaderboardItem(
                    user = user,
                    rank = leaderboardData.indexOf(user) + 1,
                    isCurrentUser = user.id == getCurrentUser().id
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
private fun CurrentUserPositionCard(
    user: MockLeaderboardUser,
    isCompanyWide: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryBlue.copy(alpha = 0.1f)
        )
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rank
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(PrimaryBlue),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#${user.rank}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // User Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Your Position",
                    fontSize = 12.sp,
                    color = TextTertiary
                )
                Text(
                    text = user.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = "${user.department} • ${user.xp} XP",
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            }
            
            // Kudos count
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "👏",
                    fontSize = 20.sp
                )
                Text(
                    text = "${user.kudosReceived}",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun LeaderboardItem(
    user: MockLeaderboardUser,
    rank: Int,
    isCurrentUser: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCurrentUser) PrimaryBlue.copy(alpha = 0.1f) else SurfacePrimary
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rank
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        when (rank) {
                            1 -> XpGold
                            2 -> BadgeSilver
                            3 -> BadgeBronze
                            else -> SurfaceSecondary
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#$rank",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (rank <= 3) TextPrimary else TextSecondary
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Profile Picture
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(SurfaceSecondary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user.name.first().toString(),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // User Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = user.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
                Text(
                    text = user.department,
                    fontSize = 14.sp,
                    color = TextSecondary
                )
                Text(
                    text = "Level ${user.level} • ${user.xp} XP",
                    fontSize = 12.sp,
                    color = TextTertiary
                )
            }
            
            // Kudos Section
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "${user.kudosReceived}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = "kudos",
                    fontSize = 12.sp,
                    color = TextTertiary
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Send Kudos Button
                if (!isCurrentUser) {
                    Button(
                        onClick = { /* TODO: Send kudos */ },
                        modifier = Modifier.height(28.dp),
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AccentPurple
                        )
                    ) {
                        Text(
                            text = "👏",
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

// Mock data classes and functions
data class MockLeaderboardUser(
    val id: String,
    val name: String,
    val department: String,
    val xp: Int,
    val level: Int,
    val rank: Int,
    val kudosReceived: Int,
    val profileImageUrl: String? = null
)

private fun getCurrentUser(): MockLeaderboardUser {
    return MockLeaderboardUser(
        id = "current-user",
        name = "Ravindra Kumar",
        department = "Android Development",
        xp = 650,
        level = 7,
        rank = 12,
        kudosReceived = 8
    )
}

private fun getCompanyWideLeaderboard(): List<MockLeaderboardUser> {
    return listOf(
        MockLeaderboardUser("1", "Sarah Johnson", "Data Science", 2450, 15, 1, 45),
        MockLeaderboardUser("2", "Michael Chen", "Cloud Engineering", 2180, 14, 2, 38),
        MockLeaderboardUser("3", "Emily Rodriguez", "UI/UX Design", 1950, 13, 3, 42),
        MockLeaderboardUser("4", "David Kim", "DevOps", 1820, 12, 4, 29),
        MockLeaderboardUser("5", "Lisa Wang", "Frontend Development", 1750, 12, 5, 31),
        MockLeaderboardUser("6", "James Wilson", "Backend Development", 1680, 11, 6, 27),
        MockLeaderboardUser("7", "Maria Garcia", "Mobile Development", 1620, 11, 7, 33),
        MockLeaderboardUser("8", "Robert Taylor", "QA Engineering", 1580, 11, 8, 24),
        MockLeaderboardUser("9", "Jennifer Lee", "Product Management", 1520, 10, 9, 28),
        MockLeaderboardUser("10", "Christopher Brown", "Security Engineering", 1480, 10, 10, 22),
        MockLeaderboardUser("11", "Amanda Davis", "Machine Learning", 1450, 10, 11, 26),
        getCurrentUser(), // Current user at rank 12
        MockLeaderboardUser("13", "Kevin Martinez", "Android Development", 620, 6, 13, 15),
        MockLeaderboardUser("14", "Rachel Green", "iOS Development", 580, 6, 14, 18),
        MockLeaderboardUser("15", "Thomas Anderson", "Full Stack Development", 540, 5, 15, 12)
    )
}

private fun getDepartmentLeaderboard(): List<MockLeaderboardUser> {
    return listOf(
        MockLeaderboardUser("1", "Maria Garcia", "Android Development", 1620, 11, 1, 33),
        MockLeaderboardUser("2", "Kevin Martinez", "Android Development", 620, 6, 2, 15),
        getCurrentUser(), // Current user at rank 3
        MockLeaderboardUser("4", "Alex Thompson", "Android Development", 480, 5, 4, 9),
        MockLeaderboardUser("5", "Sophie Chen", "Android Development", 420, 4, 5, 11),
        MockLeaderboardUser("6", "Ryan Park", "Android Development", 380, 4, 6, 7),
        MockLeaderboardUser("7", "Nina Patel", "Android Development", 320, 3, 7, 8),
        MockLeaderboardUser("8", "Carlos Mendez", "Android Development", 280, 3, 8, 6),
        MockLeaderboardUser("9", "Zoe Williams", "Android Development", 240, 2, 9, 5),
        MockLeaderboardUser("10", "Jordan Lee", "Android Development", 200, 2, 10, 4)
    )
}

