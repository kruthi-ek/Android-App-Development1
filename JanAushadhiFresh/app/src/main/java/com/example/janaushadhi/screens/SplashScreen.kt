package com.example.janaushadhi.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: (Boolean) -> Unit
) {

    val scale = remember {

        Animatable(0.6f)

    }

    LaunchedEffect(Unit) {

        scale.animateTo(

            targetValue = 1f,

            animationSpec = tween(

                durationMillis = 1200,

                easing = FastOutSlowInEasing

            )

        )

        delay(2000)

        val user = FirebaseAuth
            .getInstance()
            .currentUser

        if (user != null) {

            onSplashFinished(true)

        } else {

            onSplashFinished(false)

        }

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

            modifier = Modifier.scale(scale.value),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(

                text = "Jan Aushadhi",

                color = Color.White,

                fontSize = 42.sp,

                fontWeight = FontWeight.Bold

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = "Affordable Medicines For All",

                color = Color.White.copy(alpha = 0.85f),

                fontSize = 17.sp

            )

            Spacer(modifier = Modifier.height(35.dp))

            CircularProgressIndicator(

                color = Color.White,

                strokeWidth = 4.dp

            )

        }

    }

}