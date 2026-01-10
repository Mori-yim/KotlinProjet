package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import kotlin.text.toDoubleOrNull

fun convertMetersToKm(v: String) =
    v.toDoubleOrNull()?.div(1000)?.toString() ?: "Invalid"

fun convertKgToG(v: String) =
    v.toDoubleOrNull()?.times(1000)?.toString() ?: "Invalid"


fun convertHoursToMinutes(v: String) =
    v.toDoubleOrNull()?.times(60)?.toString() ?: "Invalid"

fun convertMbToGb(v: String) =
    v.toDoubleOrNull()?.div(1024)?.toString() ?: "Invalid"

fun convertM2ToKm2(v: String) =
    v.toDoubleOrNull()?.div(1_000_000)?.toString() ?: "Invalid"

fun convertKmhToMs(v: String) =
    v.toDoubleOrNull()?.div(3.6)?.toString() ?: "Invalid"


fun convertLength(value: String): String {
    return try {
        val meters = value.toDouble()
        (meters / 1000).toString()
    } catch (e: Exception) {
        "Invalid input"
    }
}
