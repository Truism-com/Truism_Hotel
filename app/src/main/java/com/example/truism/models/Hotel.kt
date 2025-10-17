package com.example.Truism.models

data class Hotel(
    val name: String,       // Hotel name
    val price: String,      // Price per night
    val rating: Float,      // Rating (e.g. 4.5)
    val imageRes: Int       // Local image resource (like R.drawable.hotel1)
) {
    class Companion {
        companion object {
            val rating: Float
                get() {
                    TODO()
                }
        }


    }
}