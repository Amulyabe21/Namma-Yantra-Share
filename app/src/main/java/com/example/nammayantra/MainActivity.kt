package com.example.nammayantra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nammayantra.data.Machine
import com.example.nammayantra.data.RentalRequest
import com.example.nammayantra.data.mockMachines
import com.example.nammayantra.ui.screens.AddMachineScreen
import com.example.nammayantra.ui.screens.EquipmentListScreen
import com.example.nammayantra.ui.screens.MachineDetailScreen
import com.example.nammayantra.ui.screens.RequestsScreen
import com.example.nammayantra.ui.theme.NammaYantraTheme
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaYantraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    NammaYantraApp()
                }
            }
        }
    }
}

@Composable
fun NammaYantraApp() {
    val navController = rememberNavController()
    // Simulated state for requests and machines
    val myRequests = remember { mutableStateListOf<RentalRequest>() }
    val allMachines = remember { mutableStateListOf<Machine>().apply { addAll(mockMachines) } }

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            EquipmentListScreen(
                machines = allMachines,
                onMachineClick = { machine ->
                    navController.navigate("detail/${machine.id}")
                },
                onViewRequestsClick = {
                    navController.navigate("requests")
                },
                onAddYantraClick = {
                    navController.navigate("add_yantra")
                }
            )
        }
        
        composable("add_yantra") {
            AddMachineScreen(
                onBackClick = { navController.popBackStack() },
                onMachineAdded = { newMachine ->
                    allMachines.add(0, newMachine)
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = "detail/{machineId}",
            arguments = listOf(navArgument("machineId") { type = NavType.StringType })
        ) { backStackEntry ->
            val machineId = backStackEntry.arguments?.getString("machineId")
            val machine = allMachines.find { it.id == machineId }
            
            machine?.let {
                MachineDetailScreen(
                    machine = it,
                    onBackClick = { navController.popBackStack() },
                    onRequestSubmit = { hours, cost, date ->
                        val newRequest = RentalRequest(
                            id = UUID.randomUUID().toString(),
                            machineId = it.id,
                            machineName = it.name,
                            date = date,
                            durationHours = hours,
                            totalCost = cost,
                            status = "Pending" // Simulating pending state
                        )
                        myRequests.add(newRequest)
                        navController.navigate("requests") {
                            popUpTo("list") // Go back to list when navigating back from requests
                        }
                    }
                )
            }
        }
        
        composable("requests") {
            RequestsScreen(
                requests = myRequests,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
