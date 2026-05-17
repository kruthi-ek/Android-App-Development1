package com.example.janaushadhi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.janaushadhi.Order
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderHistoryScreen(
    onBackClick: () -> Unit,
    onTrackOrderClick: () -> Unit

) {

    var orders by remember {
        mutableStateOf(listOf<Order>())
    }

    LaunchedEffect(Unit) {

        Firebase.firestore
            .collection("orders")
            .get()

            .addOnSuccessListener { result ->

                orders = result.documents.mapNotNull {

                    it.toObject(Order::class.java)

                }

            }

    }

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Order History 📦",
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

        if (orders.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(paddingValues)
            ) {

                Text(
                    text = "No Orders Yet",
                    modifier = Modifier.padding(24.dp),
                    fontSize = 22.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )

            }

        } else {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(paddingValues)
                    .padding(16.dp),

                verticalArrangement = Arrangement.spacedBy(14.dp)

            ) {

                items(orders) { order ->

                    Card(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(22.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )

                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = order.medicineName,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Price: ${order.medicinePrice}",
                                fontSize = 17.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Quantity: ${order.quantity}",
                                fontSize = 17.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Total: ${order.totalPrice}",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )

                        }
                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                onTrackOrderClick()
                            }
                        ) {

                            Text("Track Order")

                        }

                    }

                }

            }

        }

    }

}