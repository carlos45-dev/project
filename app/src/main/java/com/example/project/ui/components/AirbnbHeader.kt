package com.example.project.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.model.AirbnbCategory
import com.example.project.model.AirbnbSampleData
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText
import com.example.project.ui.theme.ProjectTheme

@Composable
fun AirbnbSearchBar(
    searchQuery: String,
    onSearchBarClick: () -> Unit,
    onFilterClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .shadow(
                elevation = 3.dp,
                shape = RoundedCornerShape(30.dp)
            )
            .clickable { onSearchBarClick() },
        shape = RoundedCornerShape(30.dp),
        color = Color.White,
        border = BorderStroke(
            1.dp,
            Color(0xFFEEEEEE)
        )
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 20.dp,
                vertical = 16.dp
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = AlendoDarkText,
                modifier = Modifier.size(22.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = if (searchQuery.isBlank()) "Start your search" else searchQuery,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = AlendoDarkText
            )
        }
    }
}

@Composable
fun CategoryRow(
    selectedCategoryId: String,
    onCategorySelected: (String) -> Unit,
    categories: List<AirbnbCategory> = AirbnbSampleData.categories,
    modifier: Modifier = Modifier,
) {
    val filters = listOf(
        "all" to "All",
        "district" to "District"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        filters.forEach { (id, name) ->
            val isSelected = selectedCategoryId == id || (id == "all" && (selectedCategoryId == "1" || selectedCategoryId == "all"))

            Column(
                modifier = Modifier
                    .clickable {
                        onCategorySelected(id)
                    }
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = name,
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) {
                        FontWeight.SemiBold
                    } else {
                        FontWeight.Normal
                    },
                    color = if (isSelected) {
                        AlendoDarkText
                    } else {
                        AlendoGrayText
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .width(36.dp)
                        .height(2.dp)
                        .background(
                            color = if (isSelected) {
                                AlendoDarkText
                            } else {
                                Color.Transparent
                            },
                            shape = RoundedCornerShape(2.dp)
                        )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AirbnbHeaderPreview() {
    ProjectTheme {
        Column {
            AirbnbSearchBar(
                searchQuery = "",
                onSearchBarClick = {},
                onFilterClick = {}
            )
            CategoryRow(
                selectedCategoryId = "all",
                onCategorySelected = {}
            )
        }
    }
}
