package com.example.project.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText
import com.example.project.ui.theme.AlendoBlue

@Composable
fun ProfileScreen(
    isLoggedIn: Boolean,
    userName: String,
    userEmail: String,
    userRole: String = "Guest",
    onLoginClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    onBecomeHostClick: () -> Unit = {},
    onListYourSpaceClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    if (isLoggedIn && userRole.equals("Host", ignoreCase = true)) {
        HostProfileContent(
            userName = userName,
            userEmail = userEmail,
            onLogoutClick = onLogoutClick,
            modifier = modifier
        )
    } else {
        GuestProfileContent(
            isLoggedIn = isLoggedIn,
            userName = userName,
            userEmail = userEmail,
            onLoginClick = onLoginClick,
            onLogoutClick = onLogoutClick,
            onBecomeHostClick = onBecomeHostClick,
            modifier = modifier
        )
    }
}

// ----------------------------------------------------
// GUEST PROFILE UI (Clean UL list, no arrows, avatar + name header)
// ----------------------------------------------------
@Composable
fun GuestProfileContent(
    isLoggedIn: Boolean,
    userName: String,
    userEmail: String,
    onLoginClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onBecomeHostClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(top = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header Title
        Text(
            text = "Profile",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AlendoDarkText,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )

        if (!isLoggedIn) {
            // Guest Log In Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Log in to plan your trips, message hosts, and search stays across Malawi.",
                        fontSize = 15.sp,
                        color = AlendoDarkText,
                        lineHeight = 22.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onLoginClick,
                        colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text(
                            text = "Log in or sign up",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        } else {
            // User Avatar & Name Header (Matching UI style)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .background(AlendoBlue, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userName.take(1).uppercase(),
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = userName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = AlendoDarkText
                    )
                    Text(
                        text = userEmail,
                        fontSize = 13.sp,
                        color = AlendoGrayText
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Clean UL Menu List (No arrows at the end)
        Column(modifier = Modifier.fillMaxWidth()) {
            ProfileMenuItem(icon = Icons.Default.Person, title = "Edit Profile", onClick = onBecomeHostClick)
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Settings, title = "Personal Information")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Lock, title = "Payments and Payouts")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Star, title = "Accessibility & Preferences")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Info, title = "Terms and Conditions")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Home, title = "How alendoHome Works")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Settings, title = "Get Help & Contact Support")

            if (isLoggedIn) {
                HorizontalDivider(color = Color(0xFFF2F2F2))
                ProfileMenuItem(
                    icon = Icons.AutoMirrored.Filled.ExitToApp,
                    title = "Logout",
                    textColor = Color(0xFFD32F2F),
                    onClick = onLogoutClick
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

// ----------------------------------------------------
// HOST PROFILE UI (Clean UL list, no arrows, no promo card)
// ----------------------------------------------------
@Composable
fun HostProfileContent(
    userName: String,
    userEmail: String,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(top = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header Title
        Text(
            text = "Profile",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AlendoDarkText,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )

        // Host Avatar & Name Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .background(AlendoBlue, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userName.take(1).uppercase(),
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = userName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = AlendoDarkText
                )
                Text(
                    text = "$userEmail · Verified Host",
                    fontSize = 13.sp,
                    color = AlendoGrayText
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Clean UL Menu List for Host (No arrows, no listing card)
        Column(modifier = Modifier.fillMaxWidth()) {
            ProfileMenuItem(icon = Icons.Default.Person, title = "Edit Profile")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Star, title = "Host Earnings & Guest Reviews")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Lock, title = "Payout Methods & Banking")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Settings, title = "Reservation Preferences")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(icon = Icons.Default.Info, title = "Host Guarantee & Support")
            HorizontalDivider(color = Color(0xFFF2F2F2))
            ProfileMenuItem(
                icon = Icons.AutoMirrored.Filled.ExitToApp,
                title = "Logout",
                textColor = Color(0xFFD32F2F),
                onClick = onLogoutClick
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun ProfileMenuItem(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    title: String,
    textColor: Color = AlendoDarkText,
    onClick: () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = textColor,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = textColor
        )
    }
}
