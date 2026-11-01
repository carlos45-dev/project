package com.example.project.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.project.R
import com.example.project.model.Listing
import com.example.project.ui.theme.AlendoBlue
import com.example.project.ui.theme.AlendoBorderGray
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListYourSpaceScreen(
    userEmail: String,
    userName: String,
    onBackClick: () -> Unit,
    onListingSubmitted: (Listing) -> Unit,
    modifier: Modifier = Modifier,
) {
    var title by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("Lilongwe") }
    var pricePerNight by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var bedrooms by remember { mutableStateOf("1") }
    var beds by remember { mutableStateOf("1") }
    var baths by remember { mutableStateOf("1") }
    var maxGuests by remember { mutableStateOf("2") }
    var category by remember { mutableStateOf("Trending") }
    
    // Photo selection state
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var selectedPresetRes by remember { mutableIntStateOf(R.drawable.bedroom) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isUploading by remember { mutableStateOf(false) }
    var uploadStatusText by remember { mutableStateOf("Saving listing to Firestore...") }

    // Device Gallery Photo Picker Launcher
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
        }
    }

    val presetImages = listOf(
        R.drawable.bedroom to "Cozy Bedroom",
        R.drawable.mansion to "Mansion",
        R.drawable.backyard to "Garden Villa",
        R.drawable.bed to "Suite",
        R.drawable.bedroom2 to "Lakeview"
    )

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFFF8F9FA)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Glassmorphism Top Bar
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White.copy(alpha = 0.85f),
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = AlendoDarkText
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "List your space on alendoHome",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = AlendoDarkText
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Glassmorphic Form Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White.copy(alpha = 0.9f),
                shadowElevation = 6.dp,
                border = BorderStroke(1.dp, Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Tell us about your place",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = AlendoDarkText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Share your property with travelers visiting Malawi and save securely to Firestore.",
                        fontSize = 13.sp,
                        color = AlendoGrayText
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it; errorMessage = null },
                        label = { Text("Listing Title (e.g. Cozy Chalet in Area 10)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AlendoBlue,
                            unfocusedBorderColor = AlendoBorderGray,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it; errorMessage = null },
                        label = { Text("Specific Location (e.g. Area 10, Lilongwe)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AlendoBlue,
                            unfocusedBorderColor = AlendoBorderGray,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 28 Districts of Malawi Dropdown Menu
                    MalawiDistrictDropdown(
                        selectedDistrict = district,
                        onDistrictSelected = { district = it }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = pricePerNight,
                        onValueChange = { pricePerNight = it; errorMessage = null },
                        label = { Text("Price per night in MWK (e.g. 75000)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AlendoBlue,
                            unfocusedBorderColor = AlendoBorderGray,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it; errorMessage = null },
                        label = { Text("Description & amenities (e.g. Wifi, solar backup...)") },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AlendoBlue,
                            unfocusedBorderColor = AlendoBorderGray,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Room details row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = bedrooms,
                            onValueChange = { bedrooms = it },
                            label = { Text("Bedrooms") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = beds,
                            onValueChange = { beds = it },
                            label = { Text("Beds") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = baths,
                            onValueChange = { baths = it },
                            label = { Text("Baths") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // ----------------------------------------------------
                    // PROPERTY PHOTO UPLOAD SECTION
                    // ----------------------------------------------------
                    Text(
                        text = "Property Photo",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = AlendoDarkText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Upload a photo from your device gallery and save to Firestore.",
                        fontSize = 12.sp,
                        color = AlendoGrayText
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Main Selected Photo Box Preview
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFFF2F4F7))
                            .clickable { photoPickerLauncher.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        val activeModel: Any = selectedImageUri ?: selectedPresetRes

                        AsyncImage(
                            model = activeModel,
                            contentDescription = "Property Photo Preview",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        if (selectedImageUri != null) {
                            IconButton(
                                onClick = { selectedImageUri = null },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Remove uploaded photo",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .padding(12.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.9f),
                            shadowElevation = 4.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .clickable { photoPickerLauncher.launch("image/*") }
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = if (selectedImageUri != null) "✓ Photo Selected · Tap to Change" else "📷 Upload Photo from Device Gallery",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = AlendoBlue
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Or choose sample property photo:",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = AlendoDarkText
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Visual Photo Thumbnails Row
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(presetImages) { (resId, label) ->
                            val isSelected = (selectedImageUri == null) && (selectedPresetRes == resId)

                            Surface(
                                onClick = {
                                    selectedImageUri = null
                                    selectedPresetRes = resId
                                },
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(2.dp, if (isSelected) AlendoBlue else Color.Transparent),
                                shadowElevation = if (isSelected) 4.dp else 1.dp,
                                modifier = Modifier.size(80.dp)
                            ) {
                                Box(modifier = Modifier.fillMaxSize()) {
                                    AsyncImage(
                                        model = resId,
                                        contentDescription = label,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )

                                    if (isSelected) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(4.dp)
                                                .size(22.dp)
                                                .background(AlendoBlue, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = Color.White,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFC62828),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    Button(
                        onClick = {
                            if (title.isBlank() || location.isBlank() || pricePerNight.isBlank() || description.isBlank()) {
                                errorMessage = "Please fill in all required fields."
                            } else {
                                isUploading = true
                                uploadStatusText = "Saving listing to Firestore..."
                                errorMessage = null
                                val priceInt = pricePerNight.toIntOrNull() ?: 50000

                                val imageUrl = selectedImageUri?.toString()
                                val activeHostName = if (userName.isBlank()) "Host" else userName
                                val activeHostEmail = if (userEmail.isBlank()) "host@alendohome.com" else userEmail
                                val currentUserId = FirebaseAuth.getInstance().currentUser?.uid ?: "user_${System.currentTimeMillis()}"

                                val newListing = Listing(
                                    id = "user_${System.currentTimeMillis()}",
                                    title = title,
                                    location = location,
                                    distance = "Verified Host Listing",
                                    dates = "Available Now",
                                    pricePerNight = priceInt,
                                    rating = 5.0,
                                    reviewsCount = 1,
                                    isGuestFavorite = true,
                                    category = category,
                                    description = description,
                                    hostName = activeHostName,
                                    hostRating = 5.0,
                                    bedrooms = bedrooms.toIntOrNull() ?: 1,
                                    beds = beds.toIntOrNull() ?: 1,
                                    baths = baths.toIntOrNull() ?: 1,
                                    maxGuests = maxGuests.toIntOrNull() ?: 2,
                                    amenities = listOf("Wifi", "Solar Power", "Secure Parking"),
                                    imageRes = selectedPresetRes,
                                    imageUriString = imageUrl,
                                    imageSubtitle = "Host Verified Property",
                                    district = district,
                                    hostEmail = activeHostEmail,
                                    hostUserId = currentUserId
                                )

                                // Save to Firestore with hostUserId tagging
                                try {
                                    val db = FirebaseFirestore.getInstance()
                                    val listingMap = hashMapOf(
                                        "id" to newListing.id,
                                        "title" to newListing.title,
                                        "location" to newListing.location,
                                        "pricePerNight" to newListing.pricePerNight,
                                        "district" to newListing.district,
                                        "description" to newListing.description,
                                        "imageUriString" to (newListing.imageUriString ?: ""),
                                        "hostName" to newListing.hostName,
                                        "hostEmail" to newListing.hostEmail,
                                        "hostUserId" to newListing.hostUserId,
                                        "imageRes" to newListing.imageRes
                                    )
                                    db.collection("listings").document(newListing.id)
                                        .set(listingMap)
                                        .addOnSuccessListener {
                                            isUploading = false
                                            onListingSubmitted(newListing)
                                        }
                                        .addOnFailureListener { e: Exception ->
                                            isUploading = false
                                            errorMessage = "Firestore upload failed: ${e.localizedMessage}"
                                        }
                                } catch (e: Exception) {
                                    isUploading = false
                                    errorMessage = "Firestore error: ${e.localizedMessage}"
                                }
                            }
                        },
                        enabled = !isUploading,
                        colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        if (isUploading) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(22.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(text = uploadStatusText, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Text(
                                text = "Publish Listing",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MalawiDistrictDropdown(
    selectedDistrict: String,
    onDistrictSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val districts = listOf(
        "Balaka", "Blantyre", "Chikwawa", "Chiradzulu", "Chitipa",
        "Dedza", "Dowa", "Karonga", "Kasungu", "Likoma",
        "Lilongwe", "Machinga", "Mangochi", "Mchinji", "Mulanje",
        "Mwanza", "Mzimba", "Neno", "Nkhata Bay", "Nkhotakota",
        "Nsanje", "Ntcheu", "Ntchisi", "Phalombe", "Rumphi",
        "Salima", "Thyolo", "Zomba",
    )

    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selectedDistrict,
            onValueChange = {},
            readOnly = true,
            label = { Text("District of Malawi") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AlendoBlue,
                unfocusedBorderColor = AlendoBorderGray,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(Color.White)
                .heightIn(max = 240.dp)
        ) {
            districts.forEach { district ->
                DropdownMenuItem(
                    text = { Text(text = district, fontWeight = FontWeight.Medium, color = AlendoDarkText) },
                    onClick = {
                        onDistrictSelected(district)
                        expanded = false
                    }
                )
            }
        }
    }
}
