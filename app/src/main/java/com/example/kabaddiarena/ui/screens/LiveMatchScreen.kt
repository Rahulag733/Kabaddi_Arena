package com.example.kabaddiarena.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kabaddiarena.ui.viewmodel.MatchViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveMatchScreen(navController: NavController, viewModel: MatchViewModel) {
    var timerSeconds by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(true) }

    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(1000L)
            timerSeconds++
        }
    }

    val formatTime = { time: Int ->
        val minutes = time / 60
        val seconds = time % 60
        String.format("%02d:%02d", minutes, seconds)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Match", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFD84315)),
                actions = {
                    TextButton(onClick = { navController.navigate("heatmap") }) {
                        Text("Finish", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFFFF3E0))
                .verticalScroll(rememberScrollState())
        ) {
            // Top Stats Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF4E342E))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("TIMER", color = Color.Gray, fontSize = 12.sp)
                    Text(formatTime(timerSeconds), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
                // TODO: Wire up actual score from ViewModel
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("TEAM SCORE", color = Color.Gray, fontSize = 12.sp)
                    Text("0", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("YOUR PTS", color = Color.Gray, fontSize = 12.sp)
                    Text("0", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Buttons Grid
            val raidActions = listOf("Empty Raid", "Touch Point", "Bonus Point", "Super Raid")
            val tackleActions = listOf("Successful Tackle", "Super Tackle", "All Out")

            Text(
                text = "RAID ACTIONS",
                modifier = Modifier.padding(horizontal = 16.dp),
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD84315)
            )
            ActionGrid(raidActions) { action -> viewModel.logRaidEvent(action) }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "TACKLE ACTIONS",
                modifier = Modifier.padding(horizontal = 16.dp),
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD84315)
            )
            ActionGrid(tackleActions) { action -> viewModel.logTackleEvent(action) }
        }
    }
}

@Composable
fun ActionGrid(actions: List<String>, onClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val chunkedActions = actions.chunked(2)
        chunkedActions.forEach { rowActions ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowActions.forEach { action ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp)
                            .clickable { onClick(action) },
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Text(
                                text = action,
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF4E342E)
                            )
                        }
                    }
                }
                if (rowActions.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
