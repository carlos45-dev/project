package com.example.project.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText
import com.example.project.ui.theme.AlendoBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchFilterSheet(
    sheetState: SheetState,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onApply: () -> Unit,
) {
    var guestCount by remember { mutableIntStateOf(1) }

    val quickDestinations = listOf("Anywhere", "Lilongwe", "Blantyre", "Cape Maclear", "Mangochi", "Zomba", "Nkhata Bay")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = AlendoDarkText
                    )
                }
                Text(
                    text = "Stays & Filters",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = AlendoDarkText
                )
                TextButton(onClick = {
                    onSearchQueryChange("")
                    guestCount = 1
                }) {
                    Text(
                        text = "Clear all",
                        color = AlendoDarkText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Search Bar Input
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = { Text("Search Malawi destination (e.g., Lilongwe, Mangochi)", color = AlendoGrayText) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = AlendoBlue
                    )
                },
                trailingIcon = if (searchQuery.isNotEmpty()) {
                    {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Clear", tint = AlendoGrayText)
                        }
                    }
                } else null,
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = AlendoDarkText,
                    unfocusedTextColor = AlendoDarkText,
                    focusedBorderColor = AlendoBlue,
                    unfocusedBorderColor = Color(0xFFDDDDDD)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Destination Quick Chips
            Text(
                text = "Popular destinations",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = AlendoDarkText
            )
            Spacer(modifier = Modifier.height(10.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(quickDestinations) { dest ->
                    val isSelected = if (dest == "Anywhere") searchQuery.isEmpty() else searchQuery.equals(dest, ignoreCase = true)
                    Surface(
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = if (isSelected) AlendoBlue else Color(0xFFDDDDDD),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                if (dest == "Anywhere") onSearchQueryChange("") else onSearchQueryChange(dest)
                            },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) AlendoBlue.copy(alpha = 0.1f) else Color.White
                    ) {
                        Text(
                            text = dest,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) AlendoBlue else AlendoDarkText,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Guest Count Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Guests",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = AlendoDarkText
                    )
                    Text(
                        text = "Ages 13 or above",
                        fontSize = 12.sp,
                        color = AlendoGrayText
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .border(1.dp, Color(0xFFDDDDDD), CircleShape)
                            .clickable { if (guestCount > 1) guestCount-- },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Remove,
                            contentDescription = "Decrease",
                            tint = if (guestCount > 1) AlendoDarkText else Color.LightGray,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Text(
                        text = "$guestCount",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = AlendoDarkText
                    )

                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .border(1.dp, Color(0xFFDDDDDD), CircleShape)
                            .clickable { guestCount++ },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Increase",
                            tint = AlendoDarkText,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Apply Button
            Button(
                onClick = onApply,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Search Stays",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = Color.White
                )
            }
        }
    }
}
