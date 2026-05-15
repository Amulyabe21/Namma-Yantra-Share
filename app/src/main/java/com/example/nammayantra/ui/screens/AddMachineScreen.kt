package com.example.nammayantra.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.nammayantra.data.Machine
import com.example.nammayantra.ui.theme.GradientEnd
import com.example.nammayantra.ui.theme.GradientStart
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMachineScreen(
    onBackClick: () -> Unit,
    onMachineAdded: (Machine) -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("Tractor") }
    var hourlyRate by remember { mutableStateOf("") }
    var dailyRate by remember { mutableStateOf("") }
    var distanceKm by remember { mutableStateOf("") }
    
    val categories = listOf("Tractor", "Harvester", "Plow", "Irrigation", "Sprayer")
    var expanded by remember { mutableStateOf(value = false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Register Yantra", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(GradientStart, GradientEnd)
                    )
                )
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Yantra Name (e.g., Mahindra 575)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = type,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category) },
                            onClick = {
                                type = category
                                expanded = false
                            }
                        )
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = hourlyRate,
                    onValueChange = { if (it.all { char -> (char.isDigit() || (char == '.')) }) hourlyRate = it },
                    label = { Text("Hourly Rate (₹)") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = dailyRate,
                    onValueChange = { if (it.all { char -> (char.isDigit() || (char == '.')) }) dailyRate = it },
                    label = { Text("Daily Rate (₹)") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            OutlinedTextField(
                value = distanceKm,
                onValueChange = { if (it.all { char -> (char.isDigit() || (char == '.')) }) distanceKm = it },
                label = { Text("Distance from City (km)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (name.isNotBlank() && hourlyRate.isNotBlank() && dailyRate.isNotBlank()) {
                        val newMachine = Machine(
                            id = UUID.randomUUID().toString(),
                            name = name,
                            type = type,
                            hourlyRate = hourlyRate.toDoubleOrNull() ?: 0.0,
                            dailyRate = dailyRate.toDoubleOrNull() ?: 0.0,
                            distanceKm = distanceKm.toDoubleOrNull() ?: 0.0,
                            isAvailable = true,
                            lastServiceDate = "Just Now",
                            conditionRating = "New"
                        )
                        onMachineAdded(newMachine)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                enabled = name.isNotBlank() && hourlyRate.isNotBlank() && dailyRate.isNotBlank()
            ) {
                Text("Add Yantra to List", fontWeight = FontWeight.Bold)
            }
        }
    }
}
