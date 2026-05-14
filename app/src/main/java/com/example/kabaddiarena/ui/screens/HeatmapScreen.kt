package com.example.kabaddiarena.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kabaddiarena.ui.viewmodel.MatchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeatmapScreen(navController: NavController, viewModel: MatchViewModel) {
    var isSuccessMode by remember { mutableStateOf(true) }
    // Temporary list to draw on canvas before observing from DB
    val points = remember { mutableStateListOf<Pair<Offset, Boolean>>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Court Heatmap", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFD84315)),
                actions = {
                    TextButton(onClick = { navController.navigate("home") { popUpTo("home") { inclusive = true } } }) {
                        Text("Save", color = Color.White, fontWeight = FontWeight.Bold)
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
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = { isSuccessMode = true },
                    colors = ButtonDefaults.buttonColors(containerColor = if (isSuccessMode) Color(0xFF4CAF50) else Color.Gray)
                ) {
                    Text("Success (Green)")
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    onClick = { isSuccessMode = false },
                    colors = ButtonDefaults.buttonColors(containerColor = if (!isSuccessMode) Color(0xFFF44336) else Color.Gray)
                ) {
                    Text("Failure (Red)")
                }
            }

            Text(
                "Tap on the court to log action position",
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp)
                    .background(Color(0xFFEFEBE9))
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                points.add(offset to isSuccessMode)
                                viewModel.logHeatmapTap(offset.x, offset.y, isSuccessMode)
                            }
                        }
                ) {
                    // Draw Kabaddi Court Lines
                    val width = size.width
                    val height = size.height

                    // Outer Boundary
                    drawRect(color = Color(0xFF8D6E63), size = size)

                    // Midline
                    drawLine(color = Color.White, start = Offset(0f, height / 2), end = Offset(width, height / 2), strokeWidth = 4f)

                    // Baulk Lines
                    drawLine(color = Color.White, start = Offset(0f, height * 0.3f), end = Offset(width, height * 0.3f), strokeWidth = 2f)
                    drawLine(color = Color.White, start = Offset(0f, height * 0.7f), end = Offset(width, height * 0.7f), strokeWidth = 2f)

                    // Bonus Lines
                    drawLine(color = Color.White, start = Offset(0f, height * 0.2f), end = Offset(width, height * 0.2f), strokeWidth = 2f)
                    drawLine(color = Color.White, start = Offset(0f, height * 0.8f), end = Offset(width, height * 0.8f), strokeWidth = 2f)

                    // Draw Tapped Points
                    points.forEach { (offset, success) ->
                        drawCircle(
                            color = if (success) Color.Green else Color.Red,
                            radius = 15f,
                            center = offset,
                            alpha = 0.7f
                        )
                    }
                }
            }
        }
    }
}
