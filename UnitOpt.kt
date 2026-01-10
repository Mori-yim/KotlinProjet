package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur



val lengthUnits = listOf(
    UnitOption("Meter (m)", 1.0),
    UnitOption("Kilometer (km)", 1000.0),
    UnitOption("hectometer (km)", 100.0),
    UnitOption("decameter (km)", 10.0),
    UnitOption("decimeter (km)", 0.01),
    UnitOption("Centimeter (cm)", 0.01),
    UnitOption("Millimeter (mm)", 0.001)
);

val weightUnits = listOf(
    UnitOption("Kilogram (kg)", 1.0),
    UnitOption("hectogram (kg)", 0.1),
    UnitOption("decagram (kg)", 0.01),
    UnitOption("Gram (g)", 0.001),
    UnitOption("Ton (t)", 1000.0)
);

data class UnitOption(
    val name: String,
    val factor: Double // facteur par rapport à l’unité de base
)