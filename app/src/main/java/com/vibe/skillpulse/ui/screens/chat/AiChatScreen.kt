package com.vibe.skillpulse.ui.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibe.skillpulse.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AiChatScreen(
    onNavigateBack: () -> Unit
) {
    var messageText by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(getInitialMessages()) }
    var isTyping by remember { mutableStateOf(false) }
    
    val listState = rememberLazyListState()
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val coroutineScope = rememberCoroutineScope()
    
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
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "AI Mentor",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = "Always here to help",
                    fontSize = 12.sp,
                    color = TextTertiary
                )
            }
            
            IconButton(onClick = { /* TODO: Clear chat */ }) {
                Text(
                    text = "🗑️",
                    fontSize = 20.sp,
                    color = TextPrimary
                )
            }
        }
        
        // Quick Actions
        QuickActionsSection(
            onActionClick = { action ->
                val newMessage = ChatMessage(
                    id = System.currentTimeMillis().toString(),
                    text = action,
                    isUser = true,
                    timestamp = System.currentTimeMillis()
                )
                messages = messages + newMessage
                
                // Simulate AI response
                isTyping = true
                coroutineScope.launch {
                    delay(1500)
                    val aiResponse = getAiResponse(action)
                    val aiMessage = ChatMessage(
                        id = (System.currentTimeMillis() + 1).toString(),
                        text = aiResponse,
                        isUser = false,
                        timestamp = System.currentTimeMillis()
                    )
                    messages = messages + aiMessage
                    isTyping = false
                    listState.animateScrollToItem(messages.size - 1)
                }
            }
        )
        
        // Chat Messages
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                ChatMessageItem(message = message)
            }
            
            if (isTyping) {
                item {
                    TypingIndicator()
                }
            }
        }
        
        // Input Section
        ChatInputSection(
            messageText = messageText,
            onMessageTextChange = { messageText = it },
            onSendMessage = {
                if (messageText.isNotBlank()) {
                    val newMessage = ChatMessage(
                        id = System.currentTimeMillis().toString(),
                        text = messageText,
                        isUser = true,
                        timestamp = System.currentTimeMillis()
                    )
                    messages = messages + newMessage
                    
                    // Simulate AI response
                    isTyping = true
                    coroutineScope.launch {
                        delay(1500)
                        val aiResponse = getAiResponse(messageText)
                        val aiMessage = ChatMessage(
                            id = (System.currentTimeMillis() + 1).toString(),
                            text = aiResponse,
                            isUser = false,
                            timestamp = System.currentTimeMillis()
                        )
                        messages = messages + aiMessage
                        isTyping = false
                        listState.animateScrollToItem(messages.size - 1)
                    }
                    
                    messageText = ""
                    focusManager.clearFocus()
                }
            },
            focusRequester = focusRequester
        )
    }
    
    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }
}

@Composable
private fun QuickActionsSection(
    onActionClick: (String) -> Unit
) {
    val quickActions = listOf(
        "Recommend a 7-day skill plan",
        "Help me choose my next course",
        "Explain a programming concept",
        "Review my learning progress",
        "Suggest career development tips"
    )
    
    LazyColumn(
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(quickActions) { action ->
            QuickActionButton(
                text = action,
                onClick = { onActionClick(action) }
            )
        }
    }
}

@Composable
private fun QuickActionButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = SurfaceSecondary
        )
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            color = TextPrimary,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun ChatMessageItem(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!message.isUser) {
            // AI Avatar
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(AccentPurple),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🤖",
                    fontSize = 16.sp
                )
            }
            
            Spacer(modifier = Modifier.width(8.dp))
        }
        
        // Message Bubble
        Column(
            modifier = Modifier.widthIn(max = 280.dp),
            horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start
        ) {
            Card(
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = if (message.isUser) 16.dp else 4.dp,
                    bottomEnd = if (message.isUser) 4.dp else 16.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (message.isUser) PrimaryBlue else SurfacePrimary
                )
            ) {
                Text(
                    text = message.text,
                    fontSize = 14.sp,
                    color = if (message.isUser) TextPrimary else TextPrimary,
                    modifier = Modifier.padding(12.dp),
                    lineHeight = 20.sp
                )
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = formatTimestamp(message.timestamp),
                fontSize = 10.sp,
                color = TextTertiary
            )
        }
        
        if (message.isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            
            // User Avatar
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(PrimaryBlue),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "RK",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
        }
    }
}

@Composable
private fun TypingIndicator() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        // AI Avatar
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(AccentPurple),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🤖",
                fontSize = 16.sp
            )
        }
        
        Spacer(modifier = Modifier.width(8.dp))
        
        // Typing dots
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfacePrimary
            )
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                repeat(3) { index ->
                    TypingDot(delay = index * 200L)
                }
            }
        }
    }
}

@Composable
private fun TypingDot(delay: Long) {
    var isVisible by remember { mutableStateOf(false) }
    
    LaunchedEffect(delay) {
        delay(delay)
        while (true) {
            isVisible = true
            delay(500)
            isVisible = false
            delay(500)
        }
    }
    
    Box(
        modifier = Modifier
            .size(8.dp)
            .clip(CircleShape)
            .background(
                if (isVisible) TextSecondary else TextTertiary
            )
    )
}

@Composable
private fun ChatInputSection(
    messageText: String,
    onMessageTextChange: (String) -> Unit,
    onSendMessage: () -> Unit,
    focusRequester: FocusRequester
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfacePrimary
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = messageText,
                onValueChange = onMessageTextChange,
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester),
                placeholder = {
                    Text(
                        text = "Ask your AI mentor anything...",
                        fontSize = 14.sp,
                        color = TextTertiary
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                    unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                    focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                    unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSendMessage() }),
                maxLines = 4
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            IconButton(
                onClick = onSendMessage,
                enabled = messageText.isNotBlank()
            ) {
                Text(
                    text = "📤",
                    fontSize = 20.sp,
                    color = if (messageText.isNotBlank()) PrimaryBlue else TextTertiary
                )
            }
        }
    }
}

// Data classes and helper functions
data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: Long
)

private fun getInitialMessages(): List<ChatMessage> {
    return listOf(
        ChatMessage(
            id = "1",
            text = "Hello! I'm your AI mentor. I'm here to help you with your learning journey. I can recommend courses, explain concepts, review your progress, and provide career guidance. What would you like to know?",
            isUser = false,
            timestamp = System.currentTimeMillis() - 60000
        )
    )
}

private fun getAiResponse(userMessage: String): String {
    return when {
        userMessage.contains("7-day", ignoreCase = true) -> {
            "Here's a personalized 7-day skill plan for you:\n\n" +
            "📅 Day 1-2: Complete 'Advanced Kotlin Development' (2h 30m)\n" +
            "📅 Day 3-4: Focus on 'UI/UX Design Principles' (1h 45m)\n" +
            "📅 Day 5: Practice with 'Data Science Basics' (2h 45m)\n" +
            "📅 Day 6-7: Review and complete 'DevOps Pipeline Automation' (2h 15m)\n\n" +
            "This plan will earn you 610 XP and unlock 2 new badges! 🏆"
        }
        userMessage.contains("next course", ignoreCase = true) -> {
            "Based on your current progress and interests, I recommend:\n\n" +
            "🎯 **Cloud Architecture Fundamentals**\n" +
            "• Perfect for your Android development background\n" +
            "• 200 XP reward\n" +
            "• 3h 15m duration\n" +
            "• 92% relevance score\n\n" +
            "This course will help you understand backend systems and make you a more well-rounded developer!"
        }
        userMessage.contains("programming", ignoreCase = true) -> {
            "I'd be happy to explain any programming concept! Here are some popular topics:\n\n" +
            "• **Coroutines & Async Programming**\n" +
            "• **Design Patterns**\n" +
            "• **Clean Architecture**\n" +
            "• **Testing Strategies**\n" +
            "• **Performance Optimization**\n\n" +
            "Which concept would you like me to explain in detail?"
        }
        userMessage.contains("progress", ignoreCase = true) -> {
            "Here's your learning progress summary:\n\n" +
            "📊 **Current Stats:**\n" +
            "• Level 7 (650/700 XP)\n" +
            "• 12 courses completed\n" +
            "• 7-day learning streak\n" +
            "• 2 badges unlocked\n\n" +
            "🎯 **Top Skills:**\n" +
            "• Android Development: 85%\n" +
            "• Kotlin Programming: 78%\n" +
            "• UI/UX Design: 65%\n\n" +
            "You're making excellent progress! Keep up the great work! 🚀"
        }
        userMessage.contains("career", ignoreCase = true) -> {
            "Here are some career development tips based on your profile:\n\n" +
            "🎯 **Short-term (3-6 months):**\n" +
            "• Complete advanced Android courses\n" +
            "• Build a portfolio project\n" +
            "• Learn cloud technologies\n\n" +
            "🚀 **Long-term (1-2 years):**\n" +
            "• Consider becoming a Tech Lead\n" +
            "• Explore mobile architecture roles\n" +
            "• Develop full-stack capabilities\n\n" +
            "Would you like me to create a detailed career roadmap for you?"
        }
        else -> {
            "That's an interesting question! I can help you with:\n\n" +
            "• Course recommendations\n" +
            "• Learning path planning\n" +
            "• Technical explanations\n" +
            "• Progress tracking\n" +
            "• Career guidance\n\n" +
            "Feel free to ask me anything specific about your learning journey!"
        }
    }
}

private fun formatTimestamp(timestamp: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    
    return when {
        diff < 60000 -> "Just now"
        diff < 3600000 -> "${diff / 60000}m ago"
        diff < 86400000 -> "${diff / 3600000}h ago"
        else -> "${diff / 86400000}d ago"
    }
}

