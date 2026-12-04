package com.jesus.examen1ertrimestre.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.jesus.examen1ertrimestre.databinding.ItemViewBinding
import com.jesus.examen1ertrimestre.model.Planta

class PlantaAdapter(
    private val onClickListener: (Planta) -> Unit,
) : ListAdapter<Planta, PlantaViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val binding = ItemViewBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PlantaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, position: Int) {
        holder.render(getItem(position), onClickListener)
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Planta>() {
            override fun areItemsTheSame(oldItem: Planta, newItem: Planta): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Planta, newItem: Planta): Boolean =
                oldItem == newItem
        }
    }
}
