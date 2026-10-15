package com.example.project.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.AirbnbDarkText
import com.example.project.ui.theme.AirbnbGrayText
import com.example.project.ui.theme.AirbnbRed

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(top = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Text(
            text = "Profile",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AirbnbDarkText,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )

        // User Avatar & Name
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(AirbnbRed, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "C",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = "Carlos Muleke",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = AirbnbDarkText
                )
                Text(
                    text = "Show profile",
                    fontSize = 13.sp,
                    color = AirbnbGrayText
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Host Promo Banner Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Airbnb your home",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = AirbnbDarkText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "It's easy to start hosting and earn extra income.",
                        fontSize = 12.sp,
                        color = AirbnbGrayText
                    )
                }
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    tint = AirbnbRed,
                    modifier = Modifier.size(36.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Settings Sections
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(
                text = "Account settings",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AirbnbDarkText
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProfileMenuItem(icon = Icons.Default.Person, title = "Personal information")
            ProfileMenuItem(icon = Icons.Default.Lock, title = "Payments and payouts")
            ProfileMenuItem(icon = Icons.Default.Settings, title = "Accessibility & Preferences")

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = Color(0xFFF0F0F0))
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Hosting",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AirbnbDarkText
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProfileMenuItem(icon = Icons.Default.Home, title = "List your space")
            ProfileMenuItem(icon = Icons.Default.Star, title = "Find a co-host")

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = Color(0xFFF0F0F0))
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Support",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AirbnbDarkText
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProfileMenuItem(icon = Icons.Default.Info, title = "How Airbnb works")
            ProfileMenuItem(icon = Icons.Default.Settings, title = "Get Help & Contact Us")

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AirbnbDarkText,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = AirbnbDarkText
        )
    }
}
