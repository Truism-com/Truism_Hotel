package com.example.truism   // 👈 make sure this matches your app's package name!

import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.Truism.models.Hotel
import com.example.truism.Adapter.HotelAdapter


class ResultActivity : AppCompatActivity() {

    private lateinit var recyclerHotels: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        recyclerHotels = findViewById(R.id.recyclerHotels)

        recyclerHotels.layoutManager = LinearLayoutManager(this)

        val hotels = listOf(
            Hotel("The Grand Palace", "₹4200 / night", 4.5f, R.drawable.hotel1),
            Hotel("City View Hotel", "₹3800 / night", 4.2f, R.drawable.hotel2),
            Hotel("Ocean Breeze Resort", "₹5600 / night", 4.8f, R.drawable.hotel3),
            Hotel("Green Leaf Stay", "₹3500 / night", 4.3f, R.drawable.hotel4)
        )

        recyclerHotels.adapter = HotelAdapter(hotels)

        val animation = AnimationUtils.loadLayoutAnimation(this, R.anim.layout_animation_fall_down)
        recyclerHotels.layoutAnimation = animation
    }
}