package com.example.recyclerview_autocompletetextview_cardview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageSwitcher
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ImageAdapter(private val imageList: List<Int>) :
    RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val laImagen: ImageView = view.findViewById(R.id.imageViewItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)
        return ImageViewHolder(view)
    }

    override fun getItemCount(): Int = imageList.size

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        // Obtiene la ID de la imagen actual
        val imageResource = imageList[position]

        // Establece la imagen en el ImageView
        holder.laImagen.setImageResource(imageResource)

        // OnClickListener para realizar acciones cuando se hace clic en una imagen
        holder.itemView.setOnClickListener { v ->
            // Opción 1: acceder al ImageSwitcher desde la vista raíz
            val imageSwitcher: ImageSwitcher = v.rootView.findViewById(R.id.imageSwitcher)

            // Opción 2 (alternativa): acceder desde la actividad
            // val imageSwitcher = (v.context as Activity).findViewById<ImageSwitcher>(R.id.imageSwitcher)

            // Cambia la imagen mostrada en el ImageSwitcher
            imageSwitcher.setImageResource(imageResource)
        }
    }
}