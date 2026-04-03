package com.example.kotlin_project.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.* // ตัวนี้จะคลุม NavigationBarItemDefaults ให้ด้วย
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun BottomNavBar() {
    NavigationBar(
        containerColor = Color(0xFF38BDF8),
        contentColor = Color.White
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("home") },

            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White.copy(alpha = 0.6f),
                selectedTextColor = Color.White,
                unselectedTextColor = Color.White.copy(alpha = 0.6f),
                indicatorColor = Color.White.copy(alpha = 0.2f) // สีพื้นหลังตอนกดเลือก
            )
        )
        // รายการอื่นๆ...
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Refresh, contentDescription = "History") },
            label = { Text("history") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Star, contentDescription = "Favourite") },
            label = { Text("favourite") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { Text("profile") }
        )
    }
}