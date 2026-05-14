package com.example.kabaddiarena.ui.screens

import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.example.kabaddiarena.ui.viewmodel.MatchViewModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(navController: NavController, viewModel: MatchViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Performance Analytics", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFD84315))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Overall Action Distribution", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            
            // Render MPAndroidChart PieChart in Compose
            AndroidView(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                factory = { context ->
                    PieChart(context).apply {
                        layoutParams = LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        description.isEnabled = false
                        isDrawHoleEnabled = true
                        setUsePercentValues(true)
                    }
                },
                update = { chart ->
                    // Sample Data (In a real app, calculate from viewModel.allMatches/events)
                    val entries = listOf(
                        PieEntry(40f, "Touch Points"),
                        PieEntry(20f, "Bonus Points"),
                        PieEntry(30f, "Successful Tackles"),
                        PieEntry(10f, "Empty Raids")
                    )

                    val dataSet = PieDataSet(entries, "Actions").apply {
                        colors = listOf(
                            android.graphics.Color.parseColor("#4CAF50"), // Green
                            android.graphics.Color.parseColor("#FFC107"), // Yellow
                            android.graphics.Color.parseColor("#F44336"), // Red
                            android.graphics.Color.parseColor("#9E9E9E")  // Gray
                        )
                        valueTextSize = 14f
                        valueTextColor = android.graphics.Color.WHITE
                    }

                    chart.data = PieData(dataSet)
                    chart.invalidate()
                }
            )
        }
    }
}
