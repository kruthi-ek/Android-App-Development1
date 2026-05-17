package com.example.janaushadhi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.example.janaushadhi.ThemeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(

    themeViewModel: ThemeViewModel,

    onBackClick: () -> Unit,

    onOrdersClick: () -> Unit,

    onLogoutClick: () -> Unit,

    onStoresClick: () -> Unit

) {

    var showLogoutDialog by remember {

        mutableStateOf(false)

    }

    val user = FirebaseAuth
        .getInstance()
        .currentUser

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Profile",
                        color = MaterialTheme.colorScheme.onBackground
                    )

                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            onBackClick()
                        }
                    ) {

                        Text(
                            text = "←",
                            fontSize = 28.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                    }

                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )

            )

        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {

            Card(

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(30.dp),

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Text(
                        text = "👤",
                        fontSize = 80.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(

                        text = user?.displayName ?: "Customer",

                        fontSize = 24.sp,

                        fontWeight = FontWeight.Bold,

                        color = MaterialTheme.colorScheme.onSurface

                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(

                        text = user?.email ?: "No Email",

                        fontSize = 16.sp,

                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)

                    )

                    Spacer(modifier = Modifier.height(35.dp))

                    Button(

                        onClick = {

                            showLogoutDialog = true

                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),

                        shape = RoundedCornerShape(16.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        )

                    ) {

                        Text(
                            text = "Logout",
                            fontSize = 18.sp
                        )

                    }

                }

            }

        }

    }

    if (showLogoutDialog) {

        AlertDialog(

            onDismissRequest = {

                showLogoutDialog = false

            },

            title = {

                Text("Logout")

            },

            text = {

                Text(
                    "Are you sure you want to logout?"
                )

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        FirebaseAuth
                            .getInstance()
                            .signOut()

                        showLogoutDialog = false

                        onLogoutClick()

                    }

                ) {

                    Text("Yes")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showLogoutDialog = false

                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }

}