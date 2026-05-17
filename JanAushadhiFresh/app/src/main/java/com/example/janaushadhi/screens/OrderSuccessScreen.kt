package com.example.janaushadhi.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OrderSuccessScreen(
    onContinueClick: () -> Unit
) {

    var visible by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {

        visible = true

    }

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

                    colors = listOf(

                        Color(0xFF1B5E20),

                        Color(0xFF43A047)

                    )

                )

            ),

        contentAlignment = Alignment.Center

    ) {

        Column(

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            AnimatedVisibility(

                visible = visible,

                enter = fadeIn() + scaleIn()

            ) {

                Text(

                    text = "✅",

                    fontSize = 110.sp

                )

            }

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedVisibility(

                visible = visible,

                enter = fadeIn()

            ) {

                Text(

                    text = "Order Placed Successfully!",

                    color = Color.White,

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold

                )

            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = "Your medicines will arrive soon 🚚",

                color = Color.White.copy(alpha = 0.85f),

                fontSize = 16.sp

            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                onClick = {
                    onContinueClick()
                },

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),

                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(55.dp)

            ) {

                Text(

                    text = "Continue Shopping",

                    color = Color(0xFF1B5E20),

                    fontSize = 18.sp

                )

            }

        }

    }

}