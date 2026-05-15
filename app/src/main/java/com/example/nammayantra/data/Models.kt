package com.example.nammayantra.data

data class Machine(
    val id: String,
    val name: String,
    val type: String, // e.g., "Tractor", "Harvester"
    val hourlyRate: Double,
    val dailyRate: Double,
    val distanceKm: Double,
    val isAvailable: Boolean,
    val lastServiceDate: String,
    val conditionRating: String, // e.g., "Excellent", "Good"
    val imageUrl: String = "" // Optional, for future use
)

data class RentalRequest(
    val id: String,
    val machineId: String,
    val machineName: String,
    val date: String,
    val durationHours: Int,
    val totalCost: Double,
    val status: String // "Pending", "Accepted", "Declined"
)

// Mock Data for the MVP
val mockMachines = listOf(
    Machine(
        id = "m1",
        name = "Mahindra Yuvo 575 DI",
        type = "Tractor",
        hourlyRate = 500.0,
        dailyRate = 3500.0,
        distanceKm = 2.5,
        isAvailable = true,
        lastServiceDate = "10 May 2026",
        conditionRating = "Excellent"
    ),
    Machine(
        id = "m2",
        name = "Swaraj 744 FE",
        type = "Tractor",
        hourlyRate = 450.0,
        dailyRate = 3200.0,
        distanceKm = 4.0,
        isAvailable = false,
        lastServiceDate = "01 Apr 2026",
        conditionRating = "Good"
    ),
    Machine(
        id = "m3",
        name = "John Deere 5310",
        type = "Harvester",
        hourlyRate = 800.0,
        dailyRate = 6000.0,
        distanceKm = 7.2,
        isAvailable = true,
        lastServiceDate = "20 Mar 2026",
        conditionRating = "Excellent"
    ),
    Machine(
        id = "m4",
        name = "Power Sprayer 20L",
        type = "Sprayer",
        hourlyRate = 100.0,
        dailyRate = 600.0,
        distanceKm = 1.2,
        isAvailable = true,
        lastServiceDate = "15 Jan 2026",
        conditionRating = "Good"
    ),
    Machine(
        id = "m5",
        name = "Reversible MB Plow",
        type = "Plow",
        hourlyRate = 300.0,
        dailyRate = 2000.0,
        distanceKm = 3.5,
        isAvailable = true,
        lastServiceDate = "12 Feb 2026",
        conditionRating = "Excellent"
    ),
    Machine(
        id = "m6",
        name = "Drip Irrigation Kit",
        type = "Irrigation",
        hourlyRate = 150.0,
        dailyRate = 1000.0,
        distanceKm = 5.0,
        isAvailable = true,
        lastServiceDate = "05 Mar 2026",
        conditionRating = "Good"
    )
)
