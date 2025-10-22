package com.example.recyclerview_autocompletetextview_cardview

data class Planeta(
    val nombre: String,
    val diametro: Double,
    val distanciaAlSol: Double,
    val densidad: Int
) {
    // Sobrescribimos toString() para que el nombre se muestre en el AutoCompleteTextView
    override fun toString(): String {
        return nombre
    }
}
