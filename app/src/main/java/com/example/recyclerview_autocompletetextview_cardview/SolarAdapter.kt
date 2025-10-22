package com.example.recyclerview_autocompletetextview_cardview

import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView

class SolarAdapter(private val solarList: MutableList<SolarItem>) :
    RecyclerView.Adapter<SolarAdapter.SolarViewHolder>() {

    inner class SolarViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageViewSolar: ImageView = view.findViewById(R.id.imageViewSolar)
        val toolbar: Toolbar = view.findViewById(R.id.toolbarSolar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SolarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_solar, parent, false)
        return SolarViewHolder(view)
    }

    override fun getItemCount(): Int = solarList.size

    override fun onBindViewHolder(holder: SolarViewHolder, position: Int) {
        val solarItem = solarList[position]

        // Configurar imagen y nombre
        holder.imageViewSolar.setImageResource(solarItem.imageResId)
        holder.toolbar.title = solarItem.name

        // Configurar menú Overflow
        holder.toolbar.inflateMenu(R.menu.menu_solar_item)

        holder.toolbar.setOnMenuItemClickListener { item: MenuItem ->
            when (item.itemId) {
                R.id.action_copy -> {
                    val newItem = solarItem.copy(name = "${solarItem.name} (copia)")
                    solarList.add(position + 1, newItem)
                    notifyItemInserted(position + 1)
                    true
                }

                R.id.action_delete -> {
                    solarList.removeAt(position)
                    notifyItemRemoved(position)
                    true
                }

                else -> false
            }
        }
    }
}