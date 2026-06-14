package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Colors

val PrimaryBlue = Color(0xFF415A77)
val LightBlue = Color(0xFFC1CAD6)
val BackgroundGray = Color(0xFFF5F5F5)
val CardWhite = Color(0xFFFFFFFF)
val DueRed = Color(0xFFFFCDD2)
val GradedGreen = Color(0xFFC8E6C9)
val ActiveBlue = Color(0xFFBBDEFB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavigation()
            }
        }
    }
}

//Navigation

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("notifications") { NotificationsScreen(navController) }
        composable("classdetails") { ClassDetailsScreen(navController) }
    }
}

// Nav bar

@Composable
fun BottomNavBar(navController: NavController) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    NavigationBar(containerColor = CardWhite) {
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Filled.DateRange, contentDescription = "Calendar") },
            label = { Text("Calendar") }
        )
        NavigationBarItem(
            selected = currentRoute == "classdetails",
            onClick = { navController.navigate("classdetails") },
            icon = { Icon(Icons.Filled.List, contentDescription = "Classes") },
            label = { Text("Classes") }
        )
        NavigationBarItem(
            selected = currentRoute == "notifications",
            onClick = { navController.navigate("notifications") },
            icon = { Icon(Icons.Filled.Notifications, contentDescription = "Notifications") },
            label = { Text("Notifs") }
        )
    }
}

// Notification cards

@Composable
fun NotificationCard(courseName: String, message: String, isDue: Boolean) {
    val bgColor = if (isDue) DueRed else GradedGreen
    val icon = if (isDue) Icons.Filled.Warning else Icons.Filled.CheckCircle
    val iconTint = if (isDue) Color(0xFFB71C1C) else Color(0xFF1B5E20)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = iconTint,
                modifier = Modifier.padding(end = 12.dp))
            Column {
                Text(courseName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(message, fontSize = 12.sp)
            }
        }
    }
}

//Material rows

@Composable
fun MaterialRow(title: String, isActive: Boolean = false) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) ActiveBlue else CardWhite
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Info, contentDescription = null,
                tint = if (isActive) Color(0xFF1565C0) else Color.Gray,
                modifier = Modifier.padding(end = 12.dp))
            Text(title, fontSize = 14.sp,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal)
        }
    }
}

// Home screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Assignum", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = { BottomNavBar(navController) },
        containerColor = BackgroundGray
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Good Morning, Name",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp))

            // 2x2 Button Grid
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { navController.navigate("notifications") },
                    modifier = Modifier.weight(1f).height(80.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.Notifications, contentDescription = null)
                        Text("Notifications", fontSize = 12.sp)
                    }
                }
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f).height(80.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = LightBlue)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.Star, contentDescription = null)
                        Text("Grades", fontSize = 12.sp)
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f).height(80.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = LightBlue)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.List, contentDescription = null)
                        Text("Classes", fontSize = 12.sp)
                    }
                }
                Button(
                    onClick = { navController.navigate("classdetails") },
                    modifier = Modifier.weight(1f).height(80.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.Info, contentDescription = null)
                        Text("Materials", fontSize = 12.sp)
                    }
                }
            }

            // Progress Section
            Text("Progress", fontSize = 16.sp, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf("CSS - 101" to 0.7f, "CSS - 105" to 0.4f, "PHY - 101" to 0.55f)
                        .forEach { (course, progress) ->
                            Text(course, fontSize = 14.sp)
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier.fillMaxWidth(),
                                color = PrimaryBlue
                            )
                        }
                }
            }
        }
    }
}

// Notifications

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(navController: NavController) {
    val notifications = listOf(
        Triple("CSS - 101 Module 4", "Due on Monday", true),
        Triple("CSS - 101 Quiz 4", "Quiz Graded", false),
        Triple("CSS - 101 Module 5", "Due on Friday", true),
        Triple("PHY - 101 Quiz 2", "Quiz Graded", false),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("home") }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back",
                            tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = { BottomNavBar(navController) },
        containerColor = BackgroundGray
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(notifications) { (course, message, isDue) ->
                NotificationCard(course, message, isDue)
            }
        }
    }
}

// class details

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassDetailsScreen(navController: NavController) {
    val materials = listOf(
        "CSS - 101 Week 1" to false,
        "CSS - 101 Week 2" to false,
        "CSS - 101 Week 3" to false,
        "Module 5: Write simple code in Python" to true,
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Materials", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("home") }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back",
                            tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = { BottomNavBar(navController) },
        containerColor = BackgroundGray
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(materials) { (title, isActive) ->
                MaterialRow(title, isActive)
            }
        }
    }
}

// preview

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MaterialTheme { HomeScreen(rememberNavController()) }
}

@Preview(showBackground = true)
@Composable
fun NotificationsPreview() {
    MaterialTheme { NotificationsScreen(rememberNavController()) }
}

@Preview(showBackground = true)
@Composable
fun ClassDetailsPreview() {
    MaterialTheme { ClassDetailsScreen(rememberNavController()) }
}