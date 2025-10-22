package com.example.recyclerview_autocompletetextview_cardview

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CompararPlanetasActivity : AppCompatActivity() {

    private lateinit var listaPlanetas: List<Planeta>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.comparar_planetas)

        // Referencias a las vistas
        val auto1 = findViewById<AutoCompleteTextView>(R.id.autoCompleteTextView1)
        val auto2 = findViewById<AutoCompleteTextView>(R.id.autoCompleteTextView2)

        val diametro1 = findViewById<TextView>(R.id.diametro1)
        val distancia1 = findViewById<TextView>(R.id.distancia1)
        val densidad1 = findViewById<TextView>(R.id.densidad1)

        val diametro2 = findViewById<TextView>(R.id.diametro2)
        val distancia2 = findViewById<TextView>(R.id.distancia2)
        val densidad2 = findViewById<TextView>(R.id.densidad2)

        // Cargar datos
        listaPlanetas = listOf(
            Planeta("Mercurio", 0.382, 0.387, 5400),
            Planeta("Venus", 0.949, 0.723, 5250),
            Planeta("Tierra", 1.0, 1.0, 5520),
            Planeta("Marte", 0.53, 1.542, 3960),
            Planeta("Júpiter", 11.2, 5.203, 1350),
            Planeta("Saturno", 9.41, 9.539, 700),
            Planeta("Urano", 3.38, 19.81, 1200),
            Planeta("Neptuno", 3.81, 30.07, 1500),
            Planeta("Plutón", 0.0, 39.44, 5)
        )

        // Configurar el ArrayAdapter
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            listaPlanetas
        )

        auto1.setAdapter(adapter)
        auto2.setAdapter(adapter)

        // Listener para planeta 1
        auto1.setOnItemClickListener { parent, _, position, _ ->
            val planetaSeleccionado = parent.getItemAtPosition(position) as Planeta
            diametro1.text = planetaSeleccionado.diametro.toString()
            distancia1.text = planetaSeleccionado.distanciaAlSol.toString()
            densidad1.text = planetaSeleccionado.densidad.toString()
        }

        // Listener para planeta 2
        auto2.setOnItemClickListener { parent, _, position, _ ->
            val planetaSeleccionado = parent.getItemAtPosition(position) as Planeta
            diametro2.text = planetaSeleccionado.diametro.toString()
            distancia2.text = planetaSeleccionado.distanciaAlSol.toString()
            densidad2.text = planetaSeleccionado.densidad.toString()
        }
    }
}
