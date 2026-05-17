package com.example.janaushadhi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    onBackClick: () -> Unit
) {

    var userMessage by remember {
        mutableStateOf("")
    }

    var messages by remember {

        mutableStateOf(

            listOf(

                ChatMessage(
                    "Hello 👋\nHow can I help you today?",
                    false
                )

            )

        )

    }

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "AI Health Assistant 🤖",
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

        ) {

            LazyColumn(

                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp),

                verticalArrangement = Arrangement.spacedBy(10.dp)

            ) {

                items(messages) { message ->

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            if (message.isUser)
                                Arrangement.End
                            else
                                Arrangement.Start

                    ) {

                        Card(

                            colors = CardDefaults.cardColors(

                                containerColor =
                                    if (message.isUser)
                                        Color(0xFF2E7D32)
                                    else
                                        MaterialTheme.colorScheme.surface

                            ),

                            shape = RoundedCornerShape(18.dp)

                        ) {

                            Text(

                                text = message.text,

                                modifier = Modifier.padding(14.dp),

                                color =
                                    if (message.isUser)
                                        Color.White
                                    else
                                        MaterialTheme.colorScheme.onSurface,

                                fontSize = 16.sp

                            )

                        }

                    }

                }

            }

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),

                verticalAlignment = Alignment.CenterVertically

            ) {

                OutlinedTextField(

                    value = userMessage,

                    onValueChange = {

                        userMessage = it

                    },

                    placeholder = {

                        Text("Ask about medicines...")

                    },

                    modifier = Modifier.weight(1f),

                    shape = RoundedCornerShape(20.dp)

                )

                Spacer(modifier = Modifier.width(10.dp))

                Button(

                    onClick = {

                        if (userMessage.isNotBlank()) {

                            val userText = userMessage

                            messages =
                                messages + ChatMessage(
                                    userText,
                                    true
                                )

                            val botReply = when {

                                userText.contains(
                                    "fever",
                                    ignoreCase = true
                                ) ->

                                    "You can use Paracetamol for fever 🌡️"

                                userText.contains(
                                    "cold",
                                    ignoreCase = true
                                ) ->

                                    "Cetirizine may help for cold 🤧"

                                userText.contains(
                                    "pain",
                                    ignoreCase = true
                                ) ->

                                    "Crocin can help reduce pain 💊"

                                userText.contains(
                                    "headache",
                                    ignoreCase = true
                                ) ->

                                    "Paracetamol may help reduce headache 🤕"

                                userText.contains(
                                    "cough",
                                    ignoreCase = true
                                ) ->

                                    "Cough syrup and warm water may help 🤧"

                                else ->

                                    "Please consult a doctor for proper guidance 👨‍⚕️"

                            }

                            messages =
                                messages + ChatMessage(
                                    botReply,
                                    false
                                )

                            userMessage = ""

                        }

                    },

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Text("Send")

                }

            }

        }

    }

}