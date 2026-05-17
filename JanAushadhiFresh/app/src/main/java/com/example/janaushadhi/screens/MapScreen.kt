package com.example.janaushadhi.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    onBackClick: () -> Unit
) {

    val context = LocalContext.current

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Nearby Stores 🏥",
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

            verticalArrangement = Arrangement.spacedBy(18.dp)

        ) {

            StoreCard(

                storeName = "Jan Aushadhi Store",

                address = "MG Road, Bangalore",

                distance = "1.2 km",

                onOpenMap = {

                    val intent = Intent(

                        Intent.ACTION_VIEW,

                        Uri.parse(
                            "geo:0,0?q=Jan+Aushadhi+Store+MG+Road+Bangalore"
                        )

                    )

                    intent.setPackage("com.google.android.apps.maps")

                    context.startActivity(intent)

                }

            )

            StoreCard(

                storeName = "HealthCare Pharmacy",

                address = "Indiranagar, Bangalore",

                distance = "2.5 km",

                onOpenMap = {

                    val intent = Intent(

                        Intent.ACTION_VIEW,

                        Uri.parse(
                            "geo:0,0?q=HealthCare+Pharmacy+Indiranagar+Bangalore"
                        )

                    )

                    intent.setPackage("com.google.android.apps.maps")

                    context.startActivity(intent)

                }

            )

            StoreCard(

                storeName = "City Medical Store",

                address = "BTM Layout, Bangalore",

                distance = "3.1 km",

                onOpenMap = {

                    val intent = Intent(

                        Intent.ACTION_VIEW,

                        Uri.parse(
                            "geo:0,0?q=City+Medical+Store+BTM+Layout+Bangalore"
                        )

                    )

                    intent.setPackage("com.google.android.apps.maps")

                    context.startActivity(intent)

                }

            )

        }

    }

}

@Composable
fun StoreCard(

    storeName: String,

    address: String,

    distance: String,

    onOpenMap: () -> Unit

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(22.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)

        ) {

            Text(

                text = storeName,

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                color = MaterialTheme.colorScheme.onSurface

            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = address,

                fontSize = 16.sp,

                color = Color.Gray

            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(

                text = "Distance: $distance",

                fontWeight = FontWeight.Bold,

                color = Color(0xFF2E7D32)

            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(

                onClick = {

                    onOpenMap()

                },

                shape = RoundedCornerShape(16.dp),

                modifier = Modifier.fillMaxWidth()

            ) {

                Text(
                    text = "Open In Maps 🗺️"
                )

            }

        }

    }

}