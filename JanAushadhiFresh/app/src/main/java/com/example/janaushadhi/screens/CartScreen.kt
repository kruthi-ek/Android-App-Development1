package com.example.janaushadhi.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.janaushadhi.CartManager
import com.example.janaushadhi.Order
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBackClick: () -> Unit,
    onCheckoutClick: (String) -> Unit
) {

    val context = LocalContext.current

    var refresh by remember {
        mutableStateOf(0)
    }

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "My Cart 🛒",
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
                .padding(16.dp)
        ) {

            Text(
                text = "Added Medicines",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (CartManager.cartItems.isEmpty()) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(top = 100.dp),

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Text(
                        text = "🛒",
                        fontSize = 90.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(

                        text = "Your Cart is Empty",

                        fontSize = 26.sp,

                        fontWeight = FontWeight.Bold,

                        color = MaterialTheme.colorScheme.onBackground

                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(

                        text = "Add medicines to continue",

                        color = Color.Gray,

                        fontSize = 16.sp

                    )

                }

            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {

                    items(CartManager.cartItems) { item ->

                        Card(

                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),

                            shape = RoundedCornerShape(20.dp)

                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),

                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Image(

                                    painter = painterResource(id = item.image),

                                    contentDescription = null,

                                    modifier = Modifier
                                        .size(80.dp)
                                        .clip(RoundedCornerShape(16.dp)),

                                    contentScale = ContentScale.Crop

                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = item.name,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = item.price,
                                        fontSize = 18.sp,
                                        color = Color.Gray
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {

                                        IconButton(

                                            onClick = {

                                                if (item.quantity > 1) {

                                                    item.quantity--
                                                    refresh++

                                                }

                                            }

                                        ) {

                                            Icon(
                                                Icons.Default.Remove,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onSurface
                                            )

                                        }

                                        Text(
                                            text = item.quantity.toString(),
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )

                                        IconButton(

                                            onClick = {

                                                item.quantity++
                                                refresh++

                                            }

                                        ) {

                                            Icon(
                                                Icons.Default.Add,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onSurface
                                            )

                                        }

                                    }

                                }

                                IconButton(

                                    onClick = {

                                        CartManager.cartItems.remove(item)
                                        refresh++

                                    }

                                ) {

                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = null,
                                        tint = Color.Red
                                    )

                                }

                            }

                        }

                    }

                }

            }

            val totalPrice = CartManager.cartItems.sumOf {

                val price =
                    it.price.replace("₹", "").toInt()

                price * it.quantity

            }

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),

                shape = RoundedCornerShape(20.dp),

                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )

            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Grand Total",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "₹$totalPrice",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )

                }

            }

            Button(

                onClick = {

                    if (CartManager.cartItems.isEmpty()) {

                        Toast.makeText(

                            context,

                            "Cart is empty",

                            Toast.LENGTH_SHORT

                        ).show()

                    } else {

                        CartManager.cartItems.forEach { item ->

                            val order = Order(

                                medicineName = item.name,

                                medicinePrice = item.price,

                                quantity = item.quantity,

                                totalPrice =
                                    "₹${item.quantity * item.price.replace("₹", "").toInt()}"

                            )

                            Firebase.firestore
                                .collection("orders")
                                .add(order)

                        }

                        onCheckoutClick("₹$totalPrice")

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(18.dp)

            ) {

                Text(
                    text = "Proceed To Checkout",
                    fontSize = 18.sp
                )

            }

        }

    }

}