package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HomeScreen() }
    }
}

// Home page

@Preview(showBackground = true)
@Composable
fun HomeScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Good Morning, Name", fontSize = 20.sp, modifier = Modifier.padding(bottom = 16.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
            Box(modifier = Modifier.weight(1f).height(80.dp).padding(4.dp).background(Color.LightGray))
            Box(modifier = Modifier.weight(1f).height(80.dp).padding(4.dp).background(Color.LightGray))
        }
        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
            Box(modifier = Modifier.weight(1f).height(80.dp).padding(4.dp).background(Color.LightGray))
            Box(modifier = Modifier.weight(1f).height(80.dp).padding(4.dp).background(Color.LightGray))
        }
        Text("Progress", fontSize = 16.sp, modifier = Modifier.padding(bottom = 8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("CSS - 101")
            Box(modifier = Modifier.fillMaxWidth().height(8.dp).background(Color.LightGray))
            Text("CSS - 105")
            Box(modifier = Modifier.fillMaxWidth().height(8.dp).background(Color.LightGray))
            Text("PHY - 101")
            Box(modifier = Modifier.fillMaxWidth().height(8.dp).background(Color.LightGray))
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Text("Home"); Text("Calendar"); Text("Classes"); Text("Notifs")
        }
    }
}

//Notifications

@Preview(showBackground = true)
@Composable
fun NotificationsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Notifications", fontSize = 22.sp, modifier = Modifier.padding(bottom = 4.dp))
        Text("< Back to Home", fontSize = 14.sp, modifier = Modifier.padding(bottom = 16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFFFCDD2)).padding(12.dp)) {
                Column { Text("CSS - 101 Module 4", fontSize = 14.sp); Text("Due on Monday", fontSize = 12.sp) }
            }
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFC8E6C9)).padding(12.dp)) {
                Column { Text("CSS - 101 Quiz 4", fontSize = 14.sp); Text("Quiz Graded", fontSize = 12.sp) }
            }
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFFFCDD2)).padding(12.dp)) {
                Column { Text("CSS - 102 Module 4", fontSize = 14.sp); Text("Due on Monday", fontSize = 12.sp) }
            }
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFC8E6C9)).padding(12.dp)) {
                Column { Text("CSS - 105 Quiz 4", fontSize = 14.sp); Text("Quiz Graded", fontSize = 12.sp) }
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Text("Home"); Text("Calendar"); Text("Classes"); Text("Notifs")
        }
    }
}

// Class details

@Preview(showBackground = true)
@Composable
fun ClassDetailsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Materials", fontSize = 22.sp, modifier = Modifier.padding(bottom = 4.dp))
        Text("< Back to Classes", fontSize = 14.sp, modifier = Modifier.padding(bottom = 16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(12.dp)) {
                Text("CSS - 101 Week 1", fontSize = 14.sp)
            }
            Box(modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(12.dp)) {
                Text("CSS - 101 Week 2", fontSize = 14.sp)
            }
            Box(modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(12.dp)) {
                Text("CSS - 101 Week 3", fontSize = 14.sp)
            }
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFBBDEFB)).padding(12.dp)) {
                Text("Module 5: Write simple code in Python", fontSize = 14.sp)
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Text("Home"); Text("Calendar"); Text("Classes"); Text("Notifs")
        }
    }
}
