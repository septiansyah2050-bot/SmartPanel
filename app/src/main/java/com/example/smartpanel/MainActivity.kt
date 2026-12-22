package com.example.smartpanel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var lampOn by remember { mutableStateOf(false) }
                var fanOn by remember { mutableStateOf(false) }
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("SmartPanel", style = MaterialTheme.typography.headlineLarge)
                    Text("Panel Pintar Rumah")
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Lampu")
                            Switch(checked = lampOn, onCheckedChange = { lampOn = it })
                        }
                    }
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Kipas")
                            Switch(checked = fanOn, onCheckedChange = { fanOn = it })
                        }
                    }
                    Text(if (lampOn) "Lampu: ON" else "Lampu: OFF")
                    Text(if (fanOn) "Kipas: ON" else "Kipas: OFF")
                }
            }
        }
    }
}
