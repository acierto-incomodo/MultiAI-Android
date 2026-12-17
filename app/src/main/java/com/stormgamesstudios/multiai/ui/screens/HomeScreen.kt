package com.stormgamesstudios.multiai.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stormgamesstudios.multiai.data.Assistants
import com.stormgamesstudios.multiai.ui.components.AssistantCard

@Composable
fun HomeScreen() {

    val context = LocalContext.current

    var isEnglish by remember {
        mutableStateOf(false)
    }

    var showBlockedDialog by remember {
        mutableStateOf(false)
    }

    val yellow = Color(0xFFFFD54F)
    val background = Color(0xFF121212)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .verticalScroll(rememberScrollState())
    ) {

        // HEADER

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1C1C1E))
                .padding(
                    horizontal = 24.dp,
                    vertical = 22.dp
                )
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.SmartToy,
                    contentDescription = null,
                    tint = yellow,
                    modifier = Modifier.size(34.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "MultiAI",
                    color = yellow,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.weight(1f))

                TextButton(
                    onClick = {
                        isEnglish = false
                    }
                ) {
                    Text(
                        "ES",
                        color = if (!isEnglish) yellow else Color.Gray
                    )
                }

                Text(
                    "/",
                    color = Color.Gray
                )

                TextButton(
                    onClick = {
                        isEnglish = true
                    }
                ) {
                    Text(
                        "EN",
                        color = if (isEnglish) yellow else Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isEnglish) {
                    "Your hub for artificial intelligence assistants"
                } else {
                    "Tu centro de asistentes de inteligencia artificial"
                },
                color = Color(0xFFCAC4D0),
                fontSize = 13.sp
            )
        }

        // WELCOME SECTION

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 24.dp,
                    vertical = 35.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = if (isEnglish) {
                    "Welcome to MultiAI"
                } else {
                    "Bienvenido a MultiAI"
                },
                color = yellow,
                fontSize = 27.sp,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = if (isEnglish) {
                    "Access the best AI assistants from a single application. Select any assistant to get started."
                } else {
                    "Accede a los mejores asistentes de IA desde una sola aplicación. Selecciona cualquier asistente para comenzar."
                },
                color = Color(0xFFCAC4D0),
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
        }

        // ASSISTANTS GRID

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 280.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp, max = 5000.dp),
            contentPadding = PaddingValues(
                horizontal = 20.dp,
                vertical = 10.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            userScrollEnabled = false
        ) {

            items(Assistants.list) { assistant ->

                AssistantCard(
                    assistant = assistant,
                    isEnglish = isEnglish,
                    onClick = {

                        if (assistant.blocked) {

                            showBlockedDialog = true

                        } else {

                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(assistant.url)
                            )

                            context.startActivity(intent)
                        }
                    }
                )
            }
        }

        // FOOTER

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 30.dp
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "MultiAI v1.2.11 - By StormGamesStudios",
                color = Color(0xFFCAC4D0),
                fontSize = 12.sp
            )
        }
    }

    // CARDINALAI DIALOG

    if (showBlockedDialog) {

        AlertDialog(
            onDismissRequest = {
                showBlockedDialog = false
            },
            containerColor = Color(0xFF242426),
            title = {
                Text(
                    text = if (isEnglish) {
                        "Restricted Access"
                    } else {
                        "Acceso Restringido"
                    },
                    color = yellow
                )
            },
            text = {
                Text(
                    text = if (isEnglish) {
                        "This assistant is currently unavailable or under maintenance."
                    } else {
                        "Este asistente no está disponible en este momento o se encuentra en mantenimiento."
                    },
                    color = Color(0xFFCAC4D0)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showBlockedDialog = false
                    }
                ) {
                    Text(
                        text = if (isEnglish) "UNDERSTOOD" else "ENTENDIDO",
                        color = yellow
                    )
                }
            }
        )
    }
}