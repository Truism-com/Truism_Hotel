package com.example.truism.Adapter

import com.example.truism.R
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.Truism.models.Hotel



class HotelAdapter(private val hotels: List<Hotel>) :
    RecyclerView.Adapter<HotelAdapter.HotelViewHolder>() {

    // ViewHolder class
    class HotelViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgHotel)
        val name: TextView = view.findViewById(R.id.tvHotelName)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val rating: RatingBar = view.findViewById(R.id.ratingBar)
    }

    // Create ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.hotel_item, parent, false)
        return HotelViewHolder(view)
    }

    // Bind data to each ViewHolder
    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        val hotel = hotels[position]
        val imageRes = 0
        holder.img.setImageResource(imageRes)
        holder.name.text = hotel.name
        holder.price.text = hotel.price
        holder.rating.rating = Hotel.Companion.rating

    }

    override fun getItemCount(): Int {
        return hotels.size

    }
}