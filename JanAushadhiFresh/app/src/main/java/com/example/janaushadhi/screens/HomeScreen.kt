package com.example.janaushadhi.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.janaushadhi.Medicine
import com.example.janaushadhi.R
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch
import com.example.janaushadhi.ThemeViewModel
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    themeViewModel: ThemeViewModel,

    onHomeClick: () -> Unit,

    onCartClick: () -> Unit,

    onProfileClick: () -> Unit,

    onChatClick: () -> Unit,

    onOrdersClick: () -> Unit,

    onStoreLocatorClick: () -> Unit,

    onMedicineClick: (
        String,
        String,
        Int
    ) -> Unit

) {

    var medicineList by remember {
        mutableStateOf(listOf<Medicine>())
    }

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedCategory by remember {
        mutableStateOf("")
    }
    var isLoading by remember {

        mutableStateOf(true)

    }

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        Firebase.firestore
            .collection("medicines")
            .get()

            .addOnSuccessListener { result ->

                medicineList =
                    result.documents.mapNotNull {

                        it.toObject(Medicine::class.java)

                    }

                isLoading = false

            }

    }

    val filteredMedicines = medicineList.filter {

        val matchesSearch =
            it.name.contains(
                searchText,
                ignoreCase = true
            )

        val matchesCategory =
            selectedCategory.isEmpty()
                    ||
                    it.category.equals(
                        selectedCategory,
                        ignoreCase = true
                    )

        matchesSearch && matchesCategory

    }

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet(

                drawerContainerColor =
                    MaterialTheme.colorScheme.surface

            ) {

                Spacer(modifier = Modifier.height(20.dp))

                Text(

                    text = "Jan Aushadhi",

                    modifier = Modifier.padding(16.dp),

                    style = MaterialTheme.typography.headlineSmall,

                    color = MaterialTheme.colorScheme.onSurface

                )

                NavigationDrawerItem(

                    label = {
                        Text("Profile 👤")
                    },

                    selected = false,

                    onClick = {

                        scope.launch {
                            drawerState.close()
                        }

                        onProfileClick()

                    }

                )

                NavigationDrawerItem(

                    label = {
                        Text("Orders 📦")
                    },

                    selected = false,

                    onClick = {

                        scope.launch {
                            drawerState.close()
                        }

                        onOrdersClick()

                    }

                )

                NavigationDrawerItem(

                    label = {
                        Text("Nearby Stores 🏥")
                    },

                    selected = false,

                    onClick = {

                        scope.launch {
                            drawerState.close()
                        }

                        onStoreLocatorClick()

                    }

                )
                NavigationDrawerItem(

                    label = {

                        Text(
                            if (themeViewModel.isDarkMode.value)
                                "Light Mode ☀️"
                            else
                                "Dark Mode 🌙"
                        )

                    },

                    selected = false,

                    onClick = {

                        themeViewModel.toggleTheme()

                    }

                )

                NavigationDrawerItem(

                    label = {
                        Text("AI Assistant 🤖")
                    },

                    selected = false,

                    onClick = {

                        scope.launch {
                            drawerState.close()
                        }

                        onChatClick()

                    }

                )

            }

        }

    ) {

        Scaffold(

            containerColor = MaterialTheme.colorScheme.background,

            topBar = {

                TopAppBar(

                    title = {

                        Text(
                            "Jan Aushadhi",
                            color = MaterialTheme.colorScheme.onBackground
                        )

                    },

                    navigationIcon = {

                        IconButton(

                            onClick = {

                                scope.launch {

                                    drawerState.open()

                                }

                            }

                        ) {

                            Text(
                                "☰",
                                fontSize = 28.sp
                            )

                        }

                    },

                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor =
                            MaterialTheme.colorScheme.background
                    )

                )

            },

            floatingActionButton = {

                FloatingActionButton(

                    onClick = {
                        onChatClick()
                    },

                    containerColor = Color(0xFF2E7D32)

                ) {

                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        tint = Color.White
                    )

                }

            },

            bottomBar = {

                NavigationBar(

                    containerColor =
                        MaterialTheme.colorScheme.surface

                ) {

                    NavigationBarItem(

                        selected = true,

                        onClick = {
                            onHomeClick()
                        },

                        icon = {
                            Icon(Icons.Default.Home, null)
                        },

                        label = {
                            Text("Home")
                        }

                    )

                    NavigationBarItem(

                        selected = false,

                        onClick = {
                            onCartClick()
                        },

                        icon = {
                            Icon(Icons.Default.ShoppingCart, null)
                        },

                        label = {
                            Text("Cart")
                        }

                    )

                    NavigationBarItem(

                        selected = false,

                        onClick = {
                            onProfileClick()
                        },

                        icon = {
                            Icon(Icons.Default.Person, null)
                        },

                        label = {
                            Text("Profile")
                        }

                    )

                }

            }

        ) { paddingValues ->

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(paddingValues)
                    .padding(16.dp)

            ) {

                Text(

                    text = "Affordable Medicines",

                    fontSize = 18.sp,

                    fontWeight = FontWeight.Bold,

                    color = MaterialTheme.colorScheme.onBackground

                )

                Text(

                    text = "Search medicines available near you",

                    fontSize = 12.sp,

                    color = Color.Gray

                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(

                    value = searchText,

                    onValueChange = {

                        searchText = it

                    },

                    placeholder = {

                        Text("Search medicines...")

                    },

                    leadingIcon = {

                        Icon(Icons.Default.Search, null)

                    },

                    trailingIcon = {

                        if (searchText.isNotEmpty()) {

                            Text(

                                text = "✕",

                                modifier = Modifier
                                    .clickable {

                                        searchText = ""

                                    },

                                fontSize = 20.sp

                            )

                        }

                    },

                    singleLine = true,

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(20.dp),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor = Color(0xFF2E7D32),

                        unfocusedBorderColor = Color.Gray

                    )

                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    CategoryChip(
                        text = "Pain",
                        selected = selectedCategory == "Pain"
                    ) {
                        selectedCategory =
                            if (selectedCategory == "Pain") ""
                            else "Pain"
                    }

                    CategoryChip(
                        text = "Fever",
                        selected = selectedCategory == "Fever"
                    ) {
                        selectedCategory =
                            if (selectedCategory == "Fever") ""
                            else "Fever"
                    }

                    CategoryChip(
                        text = "Diabetes",
                        selected = selectedCategory == "Diabetes"
                    ) {
                        selectedCategory =
                            if (selectedCategory == "Diabetes") ""
                            else "Diabetes"
                    }

                    CategoryChip(
                        text = "Heart",
                        selected = selectedCategory == "Heart"
                    ) {
                        selectedCategory =
                            if (selectedCategory == "Heart") ""
                            else "Heart"
                    }

                    CategoryChip(
                        text = "Skin",
                        selected = selectedCategory == "Skin"
                    ) {
                        selectedCategory =
                            if (selectedCategory == "Skin") ""
                            else "Skin"
                    }

                }

                Spacer(modifier = Modifier.height(18.dp))

                AnimatedVisibility(

                    visible = true,

                    enter = fadeIn() +
                            slideInVertically(
                                initialOffsetY = { it / 2 }
                            )

                ) {
                    Card(

                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF2E7D32)
                        ),

                        shape = RoundedCornerShape(22.dp),

                        modifier = Modifier.fillMaxWidth()

                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = "AI Health Assistant 🤖",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Describe symptoms and get medicine suggestions instantly.",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 13.sp
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(

                                onClick = {
                                    onChatClick()
                                },

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.White
                                )

                            ) {

                                Text(
                                    text = "Open Assistant",
                                    color = Color(0xFF2E7D32)
                                )

                            }

                        }

                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                if (isLoading) {

                    Box(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 80.dp),

                        contentAlignment = Alignment.Center

                    ) {

                        CircularProgressIndicator(

                            color = Color(0xFF2E7D32)

                        )

                    }

                } else if (filteredMedicines.isEmpty()) {
                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 50.dp),

                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {

                        Text(
                            text = "😔",
                            fontSize = 70.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(

                            text = "No medicines found",

                            fontSize = 22.sp,

                            fontWeight = FontWeight.Bold,

                            color = MaterialTheme.colorScheme.onBackground

                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(

                            text = "Try another medicine name",

                            color = Color.Gray

                        )

                    }

                } else {

                    LazyColumn {

                        items(filteredMedicines) { medicine ->

                            val imageRes = when (medicine.image.lowercase()) {

                                "paracetamol" -> R.drawable.paracetamol

                                "dolo" -> R.drawable.dolo

                                "crocin" -> R.drawable.crocin

                                "aspirin" -> R.drawable.aspirin

                                "cetirizine" -> R.drawable.cetirizine

                                else -> R.drawable.paracetamol

                            }

                            Card(

                                colors = CardDefaults.cardColors(
                                    containerColor =
                                        MaterialTheme.colorScheme.surface
                                ),

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 14.dp)
                                    .clickable {

                                        onMedicineClick(

                                            medicine.name,

                                            medicine.price,

                                            imageRes

                                        )

                                    },

                                shape = RoundedCornerShape(24.dp)

                            ) {

                                Row(

                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),

                                    verticalAlignment =
                                        Alignment.CenterVertically

                                ) {

                                    Image(

                                        painter =
                                            painterResource(id = imageRes),

                                        contentDescription = null,

                                        modifier = Modifier
                                            .size(90.dp)
                                            .clip(RoundedCornerShape(18.dp)),

                                        contentScale = ContentScale.Crop

                                    )

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Column {

                                        Text(

                                            text = medicine.name,

                                            fontSize = 22.sp,

                                            fontWeight = FontWeight.Bold,

                                            color =
                                                MaterialTheme.colorScheme.onSurface

                                        )

                                        Spacer(modifier = Modifier.height(6.dp))

                                        Text(

                                            text = medicine.price,

                                            fontSize = 18.sp,

                                            color = Color.Gray

                                        )

                                        Spacer(modifier = Modifier.height(6.dp))

                                        Text(

                                            text = "Available",

                                            color = Color(0xFF2E7D32),

                                            fontWeight = FontWeight.Bold

                                        )

                                    }

                                }

                            }

                        }

                    }

                }

            }

        }

    }

}

@Composable
fun CategoryChip(

    text: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Surface(

        color =
            if (selected)
                Color(0xFF2E7D32)
            else
                Color(0xFFDDEEDB),

        shape = RoundedCornerShape(50),

        modifier = Modifier.clickable {

            onClick()

        }

    ) {

        Text(

            text = text,

            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 8.dp
            ),

            color =
                if (selected)
                    Color.White
                else
                    Color(0xFF1B5E20),

            fontWeight = FontWeight.Medium,

            fontSize = 12.sp

        )

    }

}