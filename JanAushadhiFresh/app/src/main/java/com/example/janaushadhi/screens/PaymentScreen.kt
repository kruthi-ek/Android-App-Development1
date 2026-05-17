package com.example.janaushadhi.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(

    totalAmount: String,

    onPaymentSuccess: () -> Unit,

    onBackClick: () -> Unit

) {

    var selectedPayment by remember {
        mutableStateOf("UPI")
    }

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Payment",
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
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(20.dp)

        ) {

            Card(

                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),

                shape = RoundedCornerShape(24.dp),

                modifier = Modifier.fillMaxWidth()

            ) {

                Column(
                    modifier = Modifier.padding(24.dp)
                ) {

                    Text(

                        text = "Total Amount",

                        fontSize = 20.sp,

                        color = MaterialTheme.colorScheme.onSurface

                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(

                        text = totalAmount,

                        fontSize = 34.sp,

                        fontWeight = FontWeight.Bold,

                        color = Color(0xFF2E7D32)

                    )

                }

            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(

                text = "Select Payment Method",

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                color = MaterialTheme.colorScheme.onBackground

            )

            Spacer(modifier = Modifier.height(20.dp))

            PaymentOption(
                title = "UPI Payment",
                selected = selectedPayment == "UPI"
            ) {
                selectedPayment = "UPI"
            }

            PaymentOption(
                title = "Credit / Debit Card",
                selected = selectedPayment == "CARD"
            ) {
                selectedPayment = "CARD"
            }

            PaymentOption(
                title = "Cash On Delivery",
                selected = selectedPayment == "COD"
            ) {
                selectedPayment = "COD"
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                onClick = {
                    onPaymentSuccess()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),

                shape = RoundedCornerShape(18.dp)

            ) {

                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Pay Now",
                    fontSize = 20.sp
                )

            }

        }

    }

}

@Composable
fun PaymentOption(

    title: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
            .clickable {
                onClick()
            },

        colors = CardDefaults.cardColors(

            containerColor =
                if (selected)
                    Color(0xFF2E7D32)
                else
                    MaterialTheme.colorScheme.surface

        ),

        shape = RoundedCornerShape(20.dp)

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            RadioButton(
                selected = selected,
                onClick = {
                    onClick()
                }
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(

                text = title,

                fontSize = 18.sp,

                color =
                    if (selected)
                        Color.White
                    else
                        MaterialTheme.colorScheme.onSurface

            )

        }

    }

}