package com.example.recyclerview_autocompletetextview_cardview

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CompararPlanetasActivity : AppCompatActivity() {

    private lateinit var autoPlaneta1: AutoCompleteTextView
    private lateinit var autoPlaneta2: AutoCompleteTextView
    private lateinit var textComparacion: TextView

    private lateinit var listaPlanetas: List<Planeta>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.comparar_planetas)

        autoPlaneta1 = findViewById(R.id.autoPlaneta1)
        autoPlaneta2 = findViewById(R.id.autoPlaneta2)
        textComparacion = findViewById(R.id.textComparacion)

        // Cargar planetas (ejemplo con datos reales aproximados)
        listaPlanetas = listOf(
            Planeta("Mercurio", 4879.0, 5.43, 57.9),
            Planeta("Venus", 12104.0, 5.24, 108.2),
            Planeta("Tierra", 12742.0, 5.51, 149.6),
            Planeta("Marte", 6779.0, 3.93, 227.9),
            Planeta("Júpiter", 139820.0, 1.33, 778.5),
            Planeta("Saturno", 116460.0, 0.69, 1434.0),
            Planeta("Urano", 50724.0, 1.27, 2871.0),
            Planeta("Neptuno", 49244.0, 1.64, 4495.0)
        )

        // Crear ArrayAdapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, listaPlanetas)

        // Asignar adaptadores
        autoPlaneta1.setAdapter(adapter)
        autoPlaneta2.setAdapter(adapter)

        // Listeners para cuando se selecciona un planeta
        val updateComparacion: () -> Unit = {
            val p1 = listaPlanetas.find { it.nombre == autoPlaneta1.text.toString() }
            val p2 = listaPlanetas.find { it.nombre == autoPlaneta2.text.toString() }

            if (p1 != null && p2 != null) {
                val texto = """
                    🌍 Comparando:
                    ${p1.nombre} vs ${p2.nombre}
                    
                    Diámetro: ${p1.diametro} km vs ${p2.diametro} km
                    Densidad: ${p1.densidad} g/cm³ vs ${p2.densidad} g/cm³
                    Distancia al Sol: ${p1.distanciaSol} M km vs ${p2.distanciaSol} M km
                """.trimIndent()
                textComparacion.text = texto
            }
        }

        autoPlaneta1.setOnItemClickListener { _, _, _, _ -> updateComparacion() }
        autoPlaneta2.setOnItemClickListener { _, _, _, _ -> updateComparacion() }
    }
}