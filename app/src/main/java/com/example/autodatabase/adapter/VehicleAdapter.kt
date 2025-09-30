package com.example.autodatabase.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.autodatabase.R
import com.example.autodatabase.model.Vehicle

class VehicleAdapter(
    private var vehicles: List<Vehicle>,
    private val onItemClick: (Vehicle) -> Unit
) : RecyclerView.Adapter<VehicleAdapter.VehicleViewHolder>() {

    inner class VehicleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val brandTextView: TextView = itemView.findViewById(R.id.tvBrand)
        private val manufacturerTextView: TextView = itemView.findViewById(R.id.tvManufacturer)
        private val typeTextView: TextView = itemView.findViewById(R.id.tvType)
        private val yearTextView: TextView = itemView.findViewById(R.id.tvYear)
        private val registrationDateTextView: TextView = itemView.findViewById(R.id.tvRegistrationDate)

        fun bind(vehicle: Vehicle) {
            brandTextView.text = vehicle.brand
            manufacturerTextView.text = vehicle.manufacturer
            typeTextView.text = vehicle.type
            yearTextView.text = vehicle.year.toString()
            registrationDateTextView.text = vehicle.registrationDate

            itemView.setOnClickListener {
                onItemClick(vehicle)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VehicleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vehicle, parent, false)
        return VehicleViewHolder(view)
    }

    override fun onBindViewHolder(holder: VehicleViewHolder, position: Int) {
        holder.bind(vehicles[position])
    }

    override fun getItemCount(): Int = vehicles.size

    fun updateData(newVehicles: List<Vehicle>) {
        vehicles = newVehicles
        notifyDataSetChanged()
    }
}