package com.example.recyclerview_autocompletetextview_cardview

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerViewSolar: RecyclerView
    private lateinit var solarAdapter: SolarAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerViewSolar = findViewById(R.id.recyclerViewSolar)

        val solarList = mutableListOf(
            SolarItem("Sol 1", R.drawable.corona_solar),
            SolarItem("Sol 2", R.drawable.erupcionsolar),
            SolarItem("Sol 3", R.drawable.espiculas),
            SolarItem("Sol 4", R.drawable.filamentos),
            SolarItem("Sol 5", R.drawable.manchasolar),
            SolarItem("Sol 6", R.drawable.magnetosfera)
        )

        solarAdapter = SolarAdapter(solarList)

        // RecyclerView con forma de tabla (2 columnas)
        recyclerViewSolar.layoutManager = GridLayoutManager(this, 2)
        recyclerViewSolar.adapter = solarAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_comparar -> {
                startActivity(Intent(this, CompararPlanetasActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}