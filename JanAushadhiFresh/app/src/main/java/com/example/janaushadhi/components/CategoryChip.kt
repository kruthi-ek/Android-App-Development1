package com.example.janaushadhi.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CategoryChip(
    text: String,
    onClick: () -> Unit
) {

    Text(
        text = text,

        modifier = Modifier
            .background(
                Color(0xFFC8E6C9),
                RoundedCornerShape(50.dp)
            )
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 18.dp,
                vertical = 10.dp
            ),

        color = Color(0xFF1B5E20),
        fontWeight = FontWeight.Bold
    )

}