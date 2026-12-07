
package com.fastscalperpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val bg = Color(0xFF07111F)
            val card = Color(0xFF142338)
            val green = Color(0xFF00D68F)

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = bg
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Text(
                            "FAST SCALPER PRO",
                            color = green,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "AI TRADING SYSTEM",
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = card
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {
                                Text(
                                    "BROKER CONNECTION",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    "NOT CONNECTED",
                                    color = Color(0xFFFFB547),
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Live market data pending",
                                    color = Color.LightGray
                                )
                            }
                        }

                        Text(
                            "AI MARKET ANALYSIS",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = card
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {
                                Text("SIGNAL: WAITING",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    "BUY / SELL / NO TRADE",
                                    color = green
                                )
                                Text(
                                    "Real broker data required before signals.",
                                    color = Color.LightGray,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Text(
                            "TIMEFRAMES",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            horizontalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            listOf("1M", "5M", "15M", "1H").forEach {
                                Surface(
                                    color = card,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        it,
                                        modifier = Modifier.padding(12.dp),
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.weight(1f))

                        Text(
                            "DEMO FIRST • RISK CONTROL • AI ANALYSIS",
                            color = green,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}
