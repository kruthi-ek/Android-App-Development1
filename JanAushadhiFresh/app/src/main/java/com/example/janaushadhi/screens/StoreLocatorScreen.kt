package com.example.janaushadhi.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreLocatorScreen(
    onBackClick: () -> Unit
) {

    val uriHandler = LocalUriHandler.current

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Nearby Stores 📍",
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

                }

            )

        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            StoreCard(
                storeName = "Jan Aushadhi Store - Bangalore",
                address = "MG Road, Bangalore"
            ) {

                uriHandler.openUri(
                    "https://maps.google.com/?q=MG+Road+Bangalore"
                )

            }

            StoreCard(
                storeName = "Jan Aushadhi Store - Mysore",
                address = "Kuvempunagar, Mysore"
            ) {

                uriHandler.openUri(
                    "https://maps.google.com/?q=Kuvempunagar+Mysore"
                )

            }

        }

    }

}

@Composable
fun StoreCard(

    storeName: String,

    address: String,

    onDirectionsClick: () -> Unit

) {

    Card(

        shape = RoundedCornerShape(22.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )

    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = storeName,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = address,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onDirectionsClick()
                }
            ) {

                Text("Open Directions")

            }

        }

    }

}