package com.stormgamesstudios.multiai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stormgamesstudios.multiai.data.Assistant

@Composable
fun AssistantCard(
    assistant: Assistant,
    isEnglish: Boolean,
    onClick: () -> Unit
) {

    val yellow = Color(0xFFFFD54F)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                yellow.copy(alpha = 0.12f),
                RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onClick)
            .alpha(if (assistant.blocked) 0.65f else 1f),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF242426)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(22.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    Color(0xFFFFD54F),
                                    Color(0xFFFFC107)
                                )
                            ),
                            RoundedCornerShape(14.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = assistant.icon,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = assistant.name,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )

                    if (assistant.blocked) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = Color(0xFFFFB4AB),
                                modifier = Modifier.size(13.dp)
                            )

                            Spacer(modifier = Modifier.width(4.dp))

                            Text(
                                text = if (isEnglish) "BLOCKED" else "BLOQUEADO",
                                fontSize = 11.sp,
                                color = Color(0xFFFFB4AB),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                if (!assistant.blocked) {

                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = yellow
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = if (isEnglish) {
                    assistant.descriptionEN
                } else {
                    assistant.descriptionES
                },
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = Color(0xFFCAC4D0)
            )
        }
    }
}