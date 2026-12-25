package com.echoo.social

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val EchoPurple = Color(0xFF8B7CFF)
private val EchoBackground = Color(0xFF101018)
private val EchoSurface = Color(0xFF1B1B27)
private val EchoMuted = Color(0xFFAAA9B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EchooApp() }
    }
}

private data class FeedPost(
    val author: String,
    val handle: String,
    val time: String,
    val message: String,
    val likes: Int,
    val replies: Int,
    val reposts: Int
)

@Composable
private fun EchooApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showSettings by remember { androidx.compose.runtime.mutableStateOf(false) }
    val posts = remember {
        mutableStateListOf(
            FeedPost("Mariam", "@mariam", "12 min", "A fresh start, a new space to share what matters. Welcome to Social Echo!", 24, 6, 3),
            FeedPost("Omar", "@omar_dev", "38 min", "What are you building today? Drop your projects below.", 18, 4, 5),
            FeedPost("Echoo Team", "@echoo", "1 hr", "Your voice deserves to be heard. This is the beginning.", 42, 9, 8)
        )
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = EchoPurple,
        background = EchoBackground,
        surface = EchoSurface,
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = EchoBackground) {
            Column(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> FeedScreen(posts)
                    1 -> SimpleScreen("Discover", "Find people and conversations.")
                    2 -> SimpleScreen("Messages", "Your private conversations will appear here.")
                    else -> if (showSettings) SettingsScreen(onBack = { showSettings = false }) else ProfileScreen(onOpenSettings = { showSettings = true })
                }
                NavigationBar(containerColor = EchoSurface, contentColor = Color.White) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0; showSettings = false },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1; showSettings = false },
                        icon = { Icon(Icons.Default.Search, contentDescription = "Discover") },
                        label = { Text("Discover") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2; showSettings = false },
                        icon = { Icon(Icons.Default.ChatBubbleOutline, contentDescription = "Messages") },
                        label = { Text("Chats") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3; showSettings = false },
                        icon = { Icon(Icons.Default.PersonOutline, contentDescription = "Profile") },
                        label = { Text("Profile") }
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedScreen(posts: List<FeedPost>) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Social Echo", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Your world. Your voice.", color = EchoMuted, fontSize = 12.sp)
            }
            Box(
                modifier = Modifier.size(42.dp).clip(CircleShape).background(EchoPurple),
                contentAlignment = Alignment.Center
            ) {
                Text("E", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }
        Divider(color = Color(0xFF30303D))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            placeholder = { Text("Search Social Echo", color = EchoMuted) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = EchoMuted) },
            singleLine = true,
            shape = RoundedCornerShape(16.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(5) { index ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier.size(48.dp).clip(CircleShape)
                            .background(if (index == 0) EchoPurple else Color(0xFF353346)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (index == 0) Icon(Icons.Default.Add, contentDescription = "Add story")
                        else Text(listOf("M", "O", "S", "A")[index - 1], fontWeight = FontWeight.Bold)
                    }
                    Text(if (index == 0) "Your story" else listOf("Mariam", "Omar", "Sara", "Ali")[index - 1], fontSize = 10.sp, color = EchoMuted)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(posts) { post -> PostCard(post) }
        }
    }
}

@Composable
private fun PostCard(post: FeedPost) {
    var liked by remember { androidx.compose.runtime.mutableStateOf(false) }
    var reposted by remember { androidx.compose.runtime.mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        colors = CardDefaults.cardColors(containerColor = EchoSurface),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(42.dp).clip(CircleShape).background(Color(0xFF39364F)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(post.author.take(1), color = EchoPurple, fontWeight = FontWeight.Bold)
                }
                Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                    Text(post.author, color = Color.White, fontWeight = FontWeight.SemiBold)
                    Text("${post.handle} · ${post.time}", color = EchoMuted, fontSize = 12.sp)
                }
                Text("•••", color = EchoMuted)
            }
            Text(post.message, color = Color(0xFFF0EFF7), modifier = Modifier.padding(top = 14.dp, bottom = 16.dp), lineHeight = 22.sp)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { liked = !liked }) {
                    Icon(Icons.Default.Favorite, contentDescription = "Like", tint = if (liked) Color(0xFFFF6B91) else EchoMuted, modifier = Modifier.size(18.dp))
                    Text(" ${post.likes + if (liked) 1 else 0}", color = EchoMuted, fontSize = 12.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ChatBubbleOutline, contentDescription = "Replies", tint = EchoMuted, modifier = Modifier.size(18.dp))
                    Text(" ${post.replies}", color = EchoMuted, fontSize = 12.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { reposted = !reposted }) {
                    Icon(Icons.Default.Repeat, contentDescription = "Repost", tint = if (reposted) EchoPurple else EchoMuted, modifier = Modifier.size(18.dp))
                    Text(" ${post.reposts + if (reposted) 1 else 0}", color = EchoMuted, fontSize = 12.sp)
                }
                Text("Share", color = EchoMuted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun SimpleScreen(title: String, subtitle: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = EchoMuted)
        Spacer(Modifier.height(18.dp))
        Text("Social Echo · Preview", color = EchoPurple, fontSize = 12.sp)
    }
}


@Composable
private fun ProfileScreen(onOpenSettings: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Profile", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Your profile and account settings.", color = EchoMuted)
        Spacer(Modifier.height(22.dp))
        Button(onClick = onOpenSettings, colors = ButtonDefaults.buttonColors(containerColor = EchoPurple)) {
            Icon(Icons.Default.Settings, contentDescription = null)
            Text("  Settings")
        }
    }
}

@Composable
private fun SettingsScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.clickable(onClick = onBack).padding(8.dp))
            Text("Settings", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 8.dp))
        }
        Divider(color = Color(0xFF30303D))
        Column(Modifier.weight(1f).fillMaxWidth().padding(24.dp)) {
            Text("Account", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Text("Manage your Echoo account and preferences.", color = EchoMuted)
        }
        Divider(color = Color(0xFF30303D))
        Text("Made By Eng Anas Helmy", color = EchoMuted, fontSize = 13.sp, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 18.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}
