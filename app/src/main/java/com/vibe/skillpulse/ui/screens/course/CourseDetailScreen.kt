package com.vibe.skillpulse.ui.screens.course

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
fun CourseDetailScreen(
    courseId: String,
    onNavigateBack: () -> Unit,
    onStartCourse: (String) -> Unit
) {
    // Mock course data - in real app this would come from ViewModel
    val course = getMockCourse(courseId)
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPrimary)
            .verticalScroll(rememberScrollState())
    ) {
        // Header with back button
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
                text = "Course Details",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            IconButton(onClick = { /* TODO: Share course */ }) {
                Text(
                    text = "📤",
                    fontSize = 20.sp,
                    color = TextPrimary
                )
            }
        }
        
        // Course Header Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfacePrimary
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                // Course title and skill area
                Text(
                    text = course.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = course.skillArea,
                    fontSize = 16.sp,
                    color = AccentPurple,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Course stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CourseStat("XP Reward", "${course.xpReward} XP", XpGold)
                    CourseStat("Duration", course.timeRequired, TextSecondary)
                    CourseStat("Difficulty", course.difficulty, getDifficultyColor(course.difficulty))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Course Description
        Column(
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            Text(
                text = "Description",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = course.description,
                fontSize = 16.sp,
                color = TextSecondary,
                lineHeight = 24.sp
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Learning Objectives
        Column(
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            Text(
                text = "What You'll Learn",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            course.learningObjectives.forEach { objective ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "•",
                        fontSize = 16.sp,
                        color = SuccessGreen,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = objective,
                        fontSize = 14.sp,
                        color = TextSecondary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // AI Tip Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfaceSecondary
            )
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🤖",
                    fontSize = 32.sp
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "AI Tip",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = course.aiTip,
                        fontSize = 14.sp,
                        color = TextSecondary,
                        lineHeight = 20.sp
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Prerequisites
        if (course.prerequisites.isNotEmpty()) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                Text(
                    text = "Prerequisites",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                course.prerequisites.forEach { prerequisite ->
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "✓",
                            fontSize = 16.sp,
                            color = SuccessGreen,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = prerequisite,
                            fontSize = 14.sp,
                            color = TextSecondary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // Start Course Button
        Button(
            onClick = { onStartCourse(courseId) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryBlue
            )
        ) {
            Text(
                text = "Start Course",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun CourseStat(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = TextTertiary
        )
    }
}

private fun getDifficultyColor(difficulty: String): androidx.compose.ui.graphics.Color {
    return when (difficulty) {
        "BEGINNER" -> SuccessGreen
        "INTERMEDIATE" -> WarningOrange
        "ADVANCED" -> ErrorRed
        else -> TextTertiary
    }
}

// Mock data function
private fun getMockCourse(courseId: String): MockCourse {
    return when (courseId) {
        "kotlin-advanced" -> MockCourse(
            title = "Advanced Kotlin Development",
            skillArea = "Android Development",
            description = "Master advanced Kotlin features including coroutines, Flow, and modern Android development patterns. This comprehensive course covers everything from basic coroutines to complex reactive programming patterns used in production Android apps.",
            xpReward = 150,
            timeRequired = "2h 30m",
            difficulty = "INTERMEDIATE",
            learningObjectives = listOf(
                "Understand coroutines and their lifecycle",
                "Master Flow and StateFlow for reactive programming",
                "Implement advanced Kotlin features like sealed classes",
                "Build scalable Android architecture with Kotlin",
                "Debug and optimize Kotlin code effectively"
            ),
            prerequisites = listOf(
                "Basic Kotlin knowledge",
                "Understanding of Android fundamentals",
                "Experience with Java programming"
            ),
            aiTip = "Completing this course moves you 20% closer to your Android Developer certification goal. Based on your learning history, you'll find the coroutines section particularly valuable."
        )
        "uiux-design" -> MockCourse(
            title = "UI/UX Design Principles",
            skillArea = "UI/UX Design",
            description = "Learn the fundamentals of user interface and user experience design. This course covers design thinking, user research, wireframing, prototyping, and usability testing.",
            xpReward = 120,
            timeRequired = "1h 45m",
            difficulty = "BEGINNER",
            learningObjectives = listOf(
                "Understand design thinking methodology",
                "Conduct effective user research",
                "Create wireframes and prototypes",
                "Apply accessibility principles",
                "Test and iterate on designs"
            ),
            prerequisites = listOf(),
            aiTip = "This course aligns perfectly with your interest in mobile app design. The accessibility section will be especially relevant for your current project."
        )
        "cloud-architecture" -> MockCourse(
            title = "Cloud Architecture Fundamentals",
            skillArea = "Cloud Computing",
            description = "Explore cloud computing concepts, microservices architecture, containerization with Docker, and deployment strategies. Learn to design scalable and resilient cloud applications.",
            xpReward = 200,
            timeRequired = "3h 15m",
            difficulty = "ADVANCED",
            learningObjectives = listOf(
                "Design microservices architecture",
                "Implement containerization with Docker",
                "Deploy applications to cloud platforms",
                "Implement CI/CD pipelines",
                "Monitor and scale cloud applications"
            ),
            prerequisites = listOf(
                "Basic programming knowledge",
                "Understanding of web technologies",
                "Familiarity with Linux command line"
            ),
            aiTip = "This advanced course will significantly boost your cloud skills. Given your background, focus on the microservices section for maximum impact."
        )
        else -> MockCourse(
            title = "Introduction to Programming",
            skillArea = "Programming",
            description = "A beginner-friendly introduction to programming concepts and logic.",
            xpReward = 100,
            timeRequired = "1h 30m",
            difficulty = "BEGINNER",
            learningObjectives = listOf(
                "Understand basic programming concepts",
                "Write simple programs",
                "Debug code effectively"
            ),
            prerequisites = listOf(),
            aiTip = "Great starting point for your programming journey!"
        )
    }
}

data class MockCourse(
    val title: String,
    val skillArea: String,
    val description: String,
    val xpReward: Int,
    val timeRequired: String,
    val difficulty: String,
    val learningObjectives: List<String>,
    val prerequisites: List<String>,
    val aiTip: String
)

