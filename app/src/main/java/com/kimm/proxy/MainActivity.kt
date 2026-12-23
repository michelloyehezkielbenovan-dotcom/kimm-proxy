
package com.kimm.proxy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF0B1120)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(Modifier.height(40.dp))
                        Text(
                            "KIMM PROXY",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(40.dp))
                        Text(
                            "DISCONNECTED",
                            color = Color(0xFFFFB65C),
                            fontSize = 22.sp
                        )
                        Spacer(Modifier.height(20.dp))
                        Button(
                            onClick = {},
                            enabled = false
                        ) {
                            Text("CONNECT")
                        }
                        Spacer(Modifier.height(30.dp))
                        Text("SERVER: NOT CONFIGURED", color = Color.White)
                        Text("OWNER: KIMM DEVELOPER", color = Color.White)
                        Spacer(Modifier.weight(1f))
                        Text("KIMM PROXY VERSION 1.0", color = Color.Gray)
                    }
                }
            }
        }
    }
}
