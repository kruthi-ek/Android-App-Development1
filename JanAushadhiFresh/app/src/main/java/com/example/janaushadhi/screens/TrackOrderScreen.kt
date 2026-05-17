package com.example.janaushadhi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.compose.animation.core.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackOrderScreen(
    onBackClick: () -> Unit
) {

    var currentStep by remember {
        mutableStateOf(0)
    }

    LaunchedEffect(Unit) {

        while (currentStep < 4) {

            delay(2500)

            currentStep++

        }

    }

    val infiniteTransition =
        rememberInfiniteTransition()

    val scale by infiniteTransition.animateFloat(

        initialValue = 1f,

        targetValue = 1.1f,

        animationSpec = infiniteRepeatable(

            animation = tween(700),

            repeatMode = RepeatMode.Reverse

        )

    )

    val trackingSteps = listOf(

        "Order Confirmed",

        "Packed",

        "Shipped",

        "Out For Delivery",

        "Delivered"

    )

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Track Order 🚚",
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
                .padding(20.dp)

        ) {

            Card(

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(26.dp),

                elevation = CardDefaults.cardElevation(
                    defaultElevation = 10.dp
                ),

                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )

            ) {

                Column(

                    modifier = Modifier.padding(24.dp)

                ) {

                    Text(

                        text = "Estimated Delivery",

                        fontSize = 18.sp,

                        color = Color.Gray

                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(

                        text = "Today, 10:30 PM",

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold,

                        color = MaterialTheme.colorScheme.onSurface

                    )

                }

            }

            Spacer(modifier = Modifier.height(30.dp))

            trackingSteps.forEachIndexed { index, step ->

                Row(

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Box(

                        modifier = Modifier
                            .size(42.dp)
                            .scale(
                                if (index == currentStep)
                                    scale
                                else
                                    1f
                            )
                            .background(

                                color =
                                    if (index <= currentStep)
                                        Color(0xFF2E7D32)
                                    else
                                        Color.LightGray,

                                shape = CircleShape

                            ),

                        contentAlignment = Alignment.Center

                    ) {

                        if (index <= currentStep) {

                            Icon(

                                Icons.Default.Check,

                                contentDescription = null,

                                tint = Color.White

                            )

                        }

                    }

                    Spacer(modifier = Modifier.width(18.dp))

                    Column {

                        Text(

                            text = step,

                            fontSize = 20.sp,

                            fontWeight = FontWeight.Bold,

                            color = MaterialTheme.colorScheme.onBackground

                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(

                            text =
                                if (index <= currentStep)
                                    "Completed"
                                else
                                    "Pending",

                            color =
                                if (index <= currentStep)
                                    Color(0xFF2E7D32)
                                else
                                    Color.Gray

                        )

                    }

                }

                Spacer(modifier = Modifier.height(28.dp))

            }

        }

    }

}