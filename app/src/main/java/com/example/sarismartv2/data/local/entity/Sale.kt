package com.example.sarismartv2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class Sale(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val productId: Long,  // connects to Product

    val quantity: Int,

    val totalPriceCents: Long,

    val timestamp: Long = System.currentTimeMillis()
) {
    init {
        require(quantity > 0) { "Quantity must be greater than 0" }
        require(totalPriceCents >= 0) { "Total price cannot be negative" }
    }
}