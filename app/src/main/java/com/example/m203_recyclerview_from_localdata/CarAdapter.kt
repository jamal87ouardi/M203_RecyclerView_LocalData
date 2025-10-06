package com.example.m203_recyclerview_from_localdata

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CarAdapter(
    private val cars: List<Car>,
    private val listener: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgCar: ImageView = itemView.findViewById(R.id.imgCar)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    listener(cars[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        CarViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.car_item, parent, false))

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]
        holder.tvName.text = car.name
        holder.tvPrice.text = "${car.price} dh"

        // Glide pour charger l'image
        Glide.with(holder.itemView.context)
            .load(car.imageURL)
            .into(holder.imgCar)
    }

    override fun getItemCount() = cars.size
}
