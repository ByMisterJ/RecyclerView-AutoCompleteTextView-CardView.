package com.example.recyclerview_autocompletetextview_cardview

data class Planeta(
    val nombre: String,
    val diametro: Double,     // en km
    val densidad: Double,     // g/cm³
    val distanciaSol: Double  // millones de km
) {
    override fun toString(): String {
        return nombre
    }
}
