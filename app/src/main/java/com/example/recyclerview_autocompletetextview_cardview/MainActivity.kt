package com.example.recyclerview_autocompletetextview_cardview

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val solarList = mutableListOf(
            SolarItem("Sol 1", R.drawable.corona_solar),
            SolarItem("Sol 2", R.drawable.erupcionsolar),
            SolarItem("Sol 3", R.drawable.espiculas),
            SolarItem("Sol 4", R.drawable.filamentos),
            SolarItem("Sol 5", R.drawable.manchasolar),
            SolarItem("Sol 6", R.drawable.magnetosfera)
        )

        // Vincular la Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    // Inflar el menú
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    // Manejar las acciones del menú
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_comparar -> {
                val intent = Intent(this, CompararPlanetasActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}