
package com.kimm.proxy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF38D99B),
                    background = Color(0xFF0B1120),
                    surface = Color(0xFF172238)
                )
            ) {
                KimmDashboard()
            }
        }
    }
}

@Composable
fun KimmDashboard() {
    var connected by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF0B1120)
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(25.dp))

            Text(
                "KIMM PROXY",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )

            Text(
                "SECURE PROXY DASHBOARD",
                color = Color.Gray,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(45.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF172238)
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "CONNECTION STATUS",
                        color = Color.Gray
                    )

                    Spacer(Modifier.height(20.dp))

                    Text(
                        if (connected) "CONNECTED" else "DISCONNECTED",
                        color = if (connected)
                            Color(0xFF38D99B)
                        else Color(0xFFFFB65C),
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(25.dp))

                    Button(
                        onClick = { },
                        enabled = false,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("CONNECT")
                    }

                    Text(
                        "Proxy server belum dikonfigurasi",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            InfoBox("SERVER", "Not configured")
            InfoBox("PROTOCOL", "SOCKS5 / HTTP")
            InfoBox("OWNER", "KIMM Developer")

            Spacer(Modifier.weight(1f))

            Text(
                "KIMM PROXY • VERSION 1.0",
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun InfoBox(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF172238)
        )
    ) {
        Column(Modifier.padding(15.dp)) {
            Text(title, color = Color(0xFF38D99B), fontSize = 11.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
