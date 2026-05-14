package com.example.kabaddiarena.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kabaddiarena.ui.viewmodel.MatchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartMatchScreen(navController: NavController, viewModel: MatchViewModel) {
    var opponentName by remember { mutableStateOf("") }
    var playerName by remember { mutableStateOf("") }
    var matchType by remember { mutableStateOf("Friendly") }
    
    val matchTypes = listOf("Friendly", "Tournament")
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Start Match", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFD84315))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Match Details",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4E342E)
            )

            OutlinedTextField(
                value = opponentName,
                onValueChange = { opponentName = it },
                label = { Text("Opponent Team Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = playerName,
                onValueChange = { playerName = it },
                label = { Text("Your Player Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = matchType,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Match Type") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors()
                )
                // Transparent surface to catch clicks for the dropdown
                Surface(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable { expanded = true },
                    color = Color.Transparent
                ) {}
                
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.fillMaxWidth(0.9f)
                ) {
                    matchTypes.forEach { selectionOption ->
                        DropdownMenuItem(
                            text = { Text(selectionOption) },
                            onClick = {
                                matchType = selectionOption
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    viewModel.startNewMatch(
                        opponentName = opponentName.takeIf { it.isNotBlank() } ?: "Unknown",
                        date = System.currentTimeMillis(),
                        playerName = playerName.takeIf { it.isNotBlank() } ?: "Unknown",
                        type = matchType
                    )
                    navController.navigate("live_match")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD84315))
            ) {
                Text("Start Live Match", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
