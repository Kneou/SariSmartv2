package com.example.sarismartv2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class Sale(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val productId: Long,

    val productName: String,

    val quantity: Int,

    val totalPriceCents: Long,

    val timestamp: Long = System.currentTimeMillis()
) {
    init {
        require(productName.isNotBlank()) { "Product name cannot be empty" }
        require(quantity > 0) { "Quantity must be greater than 0" }
        require(totalPriceCents >= 0) { "Total price cannot be negative" }
    }
}